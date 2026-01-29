package com.example.Talkifyy.repository;


import com.example.Talkifyy.Model.ChatGroup;
import com.example.Talkifyy.Model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByGroupOrderByTimestampAsc(ChatGroup group);
}
