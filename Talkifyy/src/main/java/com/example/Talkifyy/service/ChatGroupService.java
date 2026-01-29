package com.example.Talkifyy.service;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.repository.ChatGroupRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatGroupService {

    private final ChatGroupRepository chatGroupRepository;

    public ChatGroupService(ChatGroupRepository chatGroupRepository) {
        this.chatGroupRepository = chatGroupRepository;
    }


    public ChatGroup createGroup(String name, String description, User createdBy) {

        ChatGroup group = new ChatGroup();
        group.setName(name);
        group.setDescription(description);
        group.setCreatedBy(createdBy);
        group.setCreatedAt(LocalDateTime.now());

        return chatGroupRepository.save(group);
    }


    public ChatGroup getGroupById(Long id) {
        return chatGroupRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Group not found with id: " + id));
    }

    public ChatGroup getGroupOrThrow(Long id) {
        return chatGroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));
    }
}
