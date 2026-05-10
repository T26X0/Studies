package ru.victory.control;

import org.telegram.telegrambots.meta.api.methods.ParseMode;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

public class MessageConstructor {

    public static SendMessage constructMessage(String chatId, String messageText) {
        SendMessage sendMessage = SendMessage.builder()
                .chatId(chatId)
                .text(messageText)
                .build();
        sendMessage.setParseMode(ParseMode.HTML);
        return sendMessage;
    }
}
