package com.gransoar.biblequiz;

import java.util.List;

public class QuestionBankTest {
    public static void main(String[] args) {
        // Test loading questions from different categories
        System.out.println("Testing QuestionBank...\n");
        
        String[] categories = {
            "📖 Genesis", "🔥 Exodus", "🎵 Psalms", "💡 Proverbs",
            "👑 1 Kings", "❤️ Matthew", "✝️ John", "⚡ Acts",
            "📜 Romans", "💝 1 Corinthians", "🌟 Revelation", "🔮 Prophecy"
        };
        
        for (String category : categories) {
            List<Question> questions = QuestionBank.getQuestions(category, 5);
            System.out.println("Category: " + category);
            System.out.println("Questions loaded: " + questions.size());
            
            if (!questions.isEmpty()) {
                Question firstQuestion = questions.get(0);
                System.out.println("Sample question: " + firstQuestion.getQuestion());
                System.out.println("Correct answer: " + firstQuestion.getCorrectAnswer());
            }
            System.out.println();
        }
        
        // Test default questions
        List<Question> defaultQuestions = QuestionBank.getQuestions("Unknown Category", 5);
        System.out.println("Default category test:");
        System.out.println("Questions loaded: " + defaultQuestions.size());
        if (!defaultQuestions.isEmpty()) {
            System.out.println("Sample question: " + defaultQuestions.get(0).getQuestion());
        }
    }
}