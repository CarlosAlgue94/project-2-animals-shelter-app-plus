package org.nouscolls.repository;

import org.bson.Document;
import org.nouscolls.model.Question;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class DatabaseSeeder {

    private static final List<String> DATA_FILES = List.of(
            "/data/dogs_en.json",
            "/data/dogs_ca.json",
            "/data/dogs_es.json",
            "/data/cats_en.json",
            "/data/cats_ca.json",
            "/data/cats_es.json",
            "/data/birds_en.json",
            "/data/birds_ca.json",
            "/data/birds_es.json",
            "/data/small_mammals_en.json",
            "/data/small_mammals_ca.json",
            "/data/small_mammals_es.json",
            "/data/reptiles_amphibians_en.json",
            "/data/reptiles_amphibians_ca.json",
            "/data/reptiles_amphibians_es.json"
    );

    public static void seedIfEmpty(DataRepository repository) {
        if (repository.countAllQuestions() > 0) {
            return;
        }

        List<Question> allQuestions = new ArrayList<>();

        for (String resourcePath : DATA_FILES) {
            allQuestions.addAll(loadQuestionsFromJson(resourcePath));
        }

        if (!allQuestions.isEmpty()) {
            repository.insertQuestions(allQuestions);
        }
    }

    private static List<Question> loadQuestionsFromJson(String resourcePath) {
        List<Question> loaded = new ArrayList<>();

        try (InputStream is = DatabaseSeeder.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                System.err.println("Warning: Resource file not found -> " + resourcePath);
                return loaded;
            }

            String jsonText = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            Document root = Document.parse(jsonText);
            List<Document> docs = root.getList("questions", Document.class);

            if (docs != null) {
                for (Document doc : docs) {
                    String category = doc.getString("category");
                    String language = doc.getString("language");
                    String statement = doc.getString("statement");
                    List<String> options = doc.getList("options", String.class);
                    int correctIndex = doc.getInteger("correctIndex");
                    String educationalTip = doc.getString("educationalTip");

                    loaded.add(new Question(category, language, statement, options, correctIndex, educationalTip));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read question seed file: " + resourcePath, e);
        }

        return loaded;
    }
}