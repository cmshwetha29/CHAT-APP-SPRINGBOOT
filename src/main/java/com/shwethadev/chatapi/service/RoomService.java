package com.shwethadev.chatapi.service;

import com.shwethadev.chatapi.model.Room;
import com.shwethadev.chatapi.persistence.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RoomService {

    // getting the RoomRepo instance
    @Autowired
    RoomRepository roomRepository;

    // for creating the room
    public String createRoom(String name) {

        // creating the random room-code
        String code = UUID.randomUUID().toString().substring(0,6).toUpperCase();

        // creating room instance
        Room room = new Room();

        // putting value to that instance
        room.setRoomCode(code);
        room.setName(name);
        room.setCreatedAt(LocalDateTime.now());

        // save the room to the database
        roomRepository.save(room);

        // return the room code
        return code;
    }

    public Room joinRoom(String code) {
        return roomRepository
                .findRoomByRoomCode(code)
                .orElseThrow(()-> new RuntimeException("Room Not Found"));
    }


}
