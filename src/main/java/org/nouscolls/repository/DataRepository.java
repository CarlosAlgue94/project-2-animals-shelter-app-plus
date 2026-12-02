package org.nouscolls.repository;

import org.nouscolls.model.GameRecord;
import org.nouscolls.model.Question;

import java.util.List;

public interface DataRepository {
    List<Question> findQuestionsByCategoryAndLanguage(String category, String language);
    long countQuestionsByCategoryAndLanguage(String category, String language);
    long countAllQuestions();
    void insertQuestions(List<Question> questions);
    void saveGameRecord(GameRecord record);
    List<GameRecord> findAllGameRecords();
}