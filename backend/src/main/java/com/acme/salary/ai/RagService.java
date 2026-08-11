package com.acme.salary.ai;

import com.acme.salary.dto.AskRequest;
import com.acme.salary.dto.AskResponse;
import com.acme.salary.dto.SourceResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RagService {
    private final JdbcTemplate db;
    private final Chunker chunker;
    private final OpenAiClient ai;

    public RagService(JdbcTemplate db, Chunker chunker, OpenAiClient ai) {
        this.db = db;
        this.chunker = chunker;
        this.ai = ai;
    }

    @Transactional
    public Map<String, Object> add(String title, String content) {
        Long id = db.queryForObject("insert into ai_documents(title,content) values (?,?) returning id", Long.class, title, content);
        List<String> cs = chunker.chunk(content, 1200, 150);
        for (int i = 0; i < cs.size(); i++) {
            db.update("insert into document_chunks(document_id,chunk_index,content,embedding) values (?,?,?,?::vector)", id, i, cs.get(i), vec(ai.embedding(cs.get(i))));
        }
        return Map.of("documentId", id, "chunks", cs.size());
    }

    public AskResponse ask(AskRequest q) {
        String v = vec(ai.embedding(q.question()));
        List<SourceResponse> s = db.query(
                "select c.document_id,d.title,c.content,1-(c.embedding<=>?::vector) score from document_chunks c join ai_documents d on d.id=c.document_id where c.embedding is not null order by c.embedding<=>?::vector limit ?",
                (r, n) -> new SourceResponse(r.getLong("document_id"), r.getString("title"), r.getString("content"), r.getDouble("score")),
                v, v, q.topK());
        String ctx = s.stream().map(x -> "SOURCE: " + x.title() + "\n" + x.content()).collect(Collectors.joining("\n---\n"));
        String ans = ai.chat("You are ACME's internal salary-policy assistant. Answer only from supplied context. If insufficient, say so. Never invent salary rules or employee facts.", "Question: " + q.question() + "\nContext:\n" + ctx);
        return new AskResponse(ans, s);
    }

    String vec(float[] v) {
        StringBuilder b = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            if (i > 0) {
                b.append(',');
            }
            b.append(String.format(Locale.ROOT, "%.8f", v[i]));
        }
        return b.append(']').toString();
    }
}
