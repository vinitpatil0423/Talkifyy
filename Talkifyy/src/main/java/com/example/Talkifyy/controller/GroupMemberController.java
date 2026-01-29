package com.example.Talkifyy.controller;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.GroupMember;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.service.ChatGroupService;
import com.example.Talkifyy.service.GroupMemberService;
import com.example.Talkifyy.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/group-members")
public class GroupMemberController {

    private final GroupMemberService groupMemberService;
    private final UserService userService;
    private final ChatGroupService chatGroupService;

    public GroupMemberController(GroupMemberService groupMemberService,
                                 UserService userService,
                                 ChatGroupService chatGroupService) {
        this.groupMemberService = groupMemberService;
        this.userService = userService;
        this.chatGroupService = chatGroupService;
    }

    // ✅ Add user to group
    @PostMapping("/add")
    public ResponseEntity<GroupMember> addMember(
            @RequestParam Long userId,
            @RequestParam Long groupId) {

        // ✅ Correct Optional handling
        User user = userService.getUserOrThrow(userId);
        ChatGroup group = chatGroupService.getGroupOrThrow(groupId);

        GroupMember member = groupMemberService.addMember(user, group);

        return ResponseEntity.ok(member);
    }
}
