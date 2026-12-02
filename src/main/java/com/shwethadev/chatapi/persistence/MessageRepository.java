package com.shwethadev.chatapi.persistence;

import com.shwethadev.chatapi.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message,Long> {
    List<Message> findMessageByRoomId(String roomId);
}
