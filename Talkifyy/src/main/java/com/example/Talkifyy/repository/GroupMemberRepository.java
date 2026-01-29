package com.example.Talkifyy.repository;

import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.GroupMember;
import com.example.Talkifyy.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {

    List<GroupMember> findByUser(User user);

    List<GroupMember> findByGroup(ChatGroup group);

    Optional<GroupMember> findByUserAndGroup(User user, ChatGroup group);
}
