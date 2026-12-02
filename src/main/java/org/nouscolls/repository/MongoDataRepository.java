package org.nouscolls.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import org.bson.Document;
import org.nouscolls.model.GameRecord;
import org.nouscolls.model.Question;

import java.util.ArrayList;
import java.util.List;

public class MongoDataRepository implements DataRepository {
    private final MongoCollection<Document> questionsCol;
    private final MongoCollection<Document> recordsCol;

    public MongoDataRepository() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.questionsCol = db.getCollection("questions");
        this.recordsCol = db.getCollection("game_records");
    }

    @Override
    public List<Question> findQuestionsByCategoryAndLanguage(String category, String language) {
        List<Question> result = new ArrayList<>();
        for (Document doc : questionsCol.find(Filters.and(
                Filters.eq("category", category.toUpperCase()),
                Filters.eq("language", language.toUpperCase())
        ))) {
            Question q = new Question(
                    doc.getString("category"),
                    doc.getString("language"),
                    doc.getString("statement"),
                    doc.getList("options", String.class),
                    doc.getInteger("correctIndex"),
                    doc.getString("educationalTip")
            );
            q.setId(doc.getObjectId("_id").toHexString());
            result.add(q);
        }
        return result;
    }

    @Override
    public long countQuestionsByCategoryAndLanguage(String category, String language) {
        return questionsCol.countDocuments(Filters.and(
                Filters.eq("category", category.toUpperCase()),
                Filters.eq("language", language.toUpperCase())
        ));
    }

    @Override
    public long countAllQuestions() {
        return questionsCol.countDocuments();
    }

    @Override
    public void insertQuestions(List<Question> questions) {
        if (questions == null || questions.isEmpty()) return;
        List<Document> docs = new ArrayList<>();
        for (Question q : questions) {
            docs.add(new Document("category", q.getCategory())
                    .append("language", q.getLanguage())
                    .append("statement", q.getStatement())
                    .append("options", q.getOptions())
                    .append("correctIndex", q.getCorrectIndex())
                    .append("educationalTip", q.getEducationalTip()));
        }
        questionsCol.insertMany(docs);
    }

    @Override
    public void saveGameRecord(GameRecord record) {
        Document doc = new Document("username", record.getUsername())
                .append("category", record.getCategory().toUpperCase())
                .append("correctCount", record.getCorrectCount())
                .append("incorrectCount", record.getIncorrectCount())
                .append("scorePercentage", record.getScorePercentage())
                .append("playedAt", record.getPlayedAt());
        recordsCol.insertOne(doc);
    }

    @Override
    public List<GameRecord> findAllGameRecords() {
        List<GameRecord> list = new ArrayList<>();
        for (Document doc : recordsCol.find().sort(Sorts.descending("_id"))) {
            list.add(new GameRecord(
                    doc.getObjectId("_id").toHexString(),
                    doc.getString("username"),
                    doc.getString("category"),
                    doc.getInteger("correctCount"),
                    doc.getInteger("incorrectCount"),
                    doc.getInteger("scorePercentage"),
                    doc.getString("playedAt")
            ));
        }
        return list;
    }
}