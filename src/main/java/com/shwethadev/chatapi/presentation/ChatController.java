package com.shwethadev.chatapi.presentation;


import com.shwethadev.chatapi.model.Message;
import com.shwethadev.chatapi.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;


@Controller
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    MessageService messageService;

    @MessageMapping("/chat/{roomId}")
    @SendTo("/topic/{roomId}")
    public Message sendMessage(
            @DestinationVariable
            String roomId ,
            Message message
    ) {
        System.out.println("Message recived");
        return messageService.saveMessage(roomId , message);
    }
}
