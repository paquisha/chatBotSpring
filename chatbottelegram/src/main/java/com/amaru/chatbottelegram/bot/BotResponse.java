package com.amaru.chatbottelegram.bot;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

@Data
@AllArgsConstructor
public class BotResponse {
    private String text;
    private InlineKeyboardMarkup keyboard;
    
    public BotResponse(String text) {
        this.text = text;
        this.keyboard = null;
    }
}