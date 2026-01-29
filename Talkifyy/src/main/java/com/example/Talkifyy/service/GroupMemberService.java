package com.example.Talkifyy.service;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.GroupMember;
import com.example.Talkifyy.Model.User;
import com.example.Talkifyy.repository.GroupMemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class GroupMemberService {

    private final GroupMemberRepository groupMemberRepository;

    public GroupMemberService(GroupMemberRepository groupMemberRepository) {
        this.groupMemberRepository = groupMemberRepository;
    }


    public GroupMember addMember(User user, ChatGroup group) {

        GroupMember member = new GroupMember();
        member.setUser(user);
        member.setGroup(group);
        member.setRole("MEMBER");
        member.setJoinedAt(LocalDateTime.now());

        return groupMemberRepository.save(member);
    }


}
