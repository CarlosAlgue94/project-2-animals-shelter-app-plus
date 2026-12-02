package org.nouscolls.model;

import java.util.List;

public class Question {
    private String id;
    private String category;
    private String language;
    private String statement;
    private List<String> options;
    private int correctIndex;
    private String educationalTip;

    public Question(String category, String language, String statement,
                    List<String> options, int correctIndex, String educationalTip) {
        this.category = category;
        this.language = language;
        this.statement = statement;
        this.options = options;
        this.correctIndex = correctIndex;
        this.educationalTip = educationalTip;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCategory() { return category; }
    public String getLanguage() { return language; }
    public String getStatement() { return statement; }
    public List<String> getOptions() { return options; }
    public int getCorrectIndex() { return correctIndex; }
    public String getEducationalTip() { return educationalTip; }

    public String getCorrectAnswerText() {
        return options.get(correctIndex);
    }
}