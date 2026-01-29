package com.example.Talkifyy.service;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.Message;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    // ✅ Send message
    public Message sendMessage(User sender, ChatGroup group, String content) {

        Message message = new Message();
        message.setSender(sender);
        message.setGroup(group);
        message.setContent(content);
        message.setTimestamp(LocalDateTime.now());

        return messageRepository.save(message);
    }
}
