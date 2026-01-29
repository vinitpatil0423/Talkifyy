package com.example.Talkifyy.controller;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.Message;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.service.ChatGroupService;
import com.example.Talkifyy.service.MessageService;
import com.example.Talkifyy.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;
    private final UserService userService;
    private final ChatGroupService chatGroupService;

    public MessageController(MessageService messageService,
                             UserService userService,
                             ChatGroupService chatGroupService) {
        this.messageService = messageService;
        this.userService = userService;
        this.chatGroupService = chatGroupService;
    }

    // ✅ Send message
    @PostMapping("/send")
    public ResponseEntity<Message> sendMessage(
            @RequestParam Long senderId,
            @RequestParam Long groupId,
            @RequestParam String content) {

        // ✅ FIXED: no Optional here
        User sender = userService.getUserOrThrow(senderId);
        ChatGroup group = chatGroupService.getGroupOrThrow(groupId);

        Message message = messageService.sendMessage(sender, group, content);

        return ResponseEntity.ok(message);
    }
}
