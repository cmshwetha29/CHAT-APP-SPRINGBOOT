package com.shwethadev.chatapi.service;


import com.shwethadev.chatapi.model.Message;
import com.shwethadev.chatapi.persistence.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
    @Autowired
    MessageRepository messageRepository;

    public Message saveMessage(String roomId , Message message) {
        message.setRoomId(roomId);
        message.setTimeStamp(LocalDateTime.now());
        return messageRepository.save(message);
    }

    public List<Message> getMessage(String roomId) {
        return messageRepository.findMessageByRoomId(roomId);
    }
}
