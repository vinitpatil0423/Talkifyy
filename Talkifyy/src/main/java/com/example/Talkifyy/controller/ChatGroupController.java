package com.example.Talkifyy.controller;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.service.ChatGroupService;
import com.example.Talkifyy.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/groups")
public class ChatGroupController {

    private final ChatGroupService chatGroupService;
    private final UserService userService;

    public ChatGroupController(ChatGroupService chatGroupService,
                               UserService userService) {
        this.chatGroupService = chatGroupService;
        this.userService = userService;
    }

    // ✅ Create group
    @PostMapping("/create")
    public ResponseEntity<ChatGroup> createGroup(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam Long createdByUserId) {

        Optional<User> creator = userService.getUserById(createdByUserId);
        ChatGroup group = chatGroupService.createGroup(name, description, creator.orElse(null));

        return ResponseEntity.ok(group);
    }
}
