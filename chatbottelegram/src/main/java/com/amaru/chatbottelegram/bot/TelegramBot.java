package com.amaru.chatbottelegram.bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.bot.username}")
    private String botUsername;

    private final BotCommandHandler commandHandler;

    public TelegramBot(BotCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            // Manejar callbacks de botones
            if (update.hasCallbackQuery()) {
                String callbackData = update.getCallbackQuery().getData();
                Long chatId = update.getCallbackQuery().getMessage().getChatId();
                Integer messageId = update.getCallbackQuery().getMessage().getMessageId();
                String userName = update.getCallbackQuery().getFrom().getFirstName();

                // Responder al callback
                AnswerCallbackQuery answerCallbackQuery = new AnswerCallbackQuery();
                answerCallbackQuery.setCallbackQueryId(update.getCallbackQuery().getId());
                execute(answerCallbackQuery);

                // Procesar el callback
                BotResponse response = commandHandler.handleCallback(callbackData, chatId, userName);
                
                if (response != null) {
                    if (response.getKeyboard() != null) {
                        editMessage(chatId, messageId, response.getText(), response.getKeyboard());
                    } else {
                        sendMessage(chatId, response.getText());
                    }
                }
                return;
            }

            // Manejar mensajes de texto
            if (update.hasMessage() && update.getMessage().hasText()) {
                String messageText = update.getMessage().getText();
                Long chatId = update.getMessage().getChatId();
                String userName = update.getMessage().getFrom().getFirstName();

                BotResponse response = commandHandler.handleCommand(messageText, chatId, userName);
                
                if (response != null) {
                    if (response.getKeyboard() != null) {
                        sendMessageWithKeyboard(chatId, response.getText(), response.getKeyboard());
                    } else {
                        sendMessage(chatId, response.getText());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (update.hasMessage()) {
                sendMessage(update.getMessage().getChatId(), 
                    "❌ Ocurrió un error al procesar tu solicitud. Por favor, intenta más tarde.");
            } else if (update.hasCallbackQuery()) {
                sendMessage(update.getCallbackQuery().getMessage().getChatId(), 
                    "❌ Ocurrió un error al procesar tu solicitud. Por favor, intenta más tarde.");
            }
        }
    }

    private void sendMessage(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        message.setParseMode("HTML");

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void sendMessageWithKeyboard(Long chatId, String text, InlineKeyboardMarkup keyboard) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        message.setParseMode("HTML");
        message.setReplyMarkup(keyboard);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void editMessage(Long chatId, Integer messageId, String text, InlineKeyboardMarkup keyboard) {
        org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText editMessage = 
            new org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText();
        editMessage.setChatId(chatId.toString());
        editMessage.setMessageId(messageId);
        editMessage.setText(text);
        editMessage.setParseMode("HTML");
        editMessage.setReplyMarkup(keyboard);

        try {
            execute(editMessage);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}