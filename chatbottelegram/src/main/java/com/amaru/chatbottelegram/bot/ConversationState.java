package com.amaru.chatbottelegram.bot;

import java.util.HashMap;
import java.util.Map;

public class ConversationState {
    private static final Map<Long, TutoriaState> tutoriaStates = new HashMap<>();
    
    public static TutoriaState getTutoriaState(Long chatId) {
        return tutoriaStates.get(chatId);
    }
    
    public static void setTutoriaState(Long chatId, TutoriaState state) {
        tutoriaStates.put(chatId, state);
    }
    
    public static void clearTutoriaState(Long chatId) {
        tutoriaStates.remove(chatId);
    }
    
    public static boolean hasTutoriaState(Long chatId) {
        return tutoriaStates.containsKey(chatId);
    }
}