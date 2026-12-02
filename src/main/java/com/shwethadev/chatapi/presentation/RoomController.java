package com.shwethadev.chatapi.presentation;


import com.shwethadev.chatapi.model.Room;
import com.shwethadev.chatapi.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/room")
@CrossOrigin(origins = "*")
public class RoomController {

    // getting the roomService instance
    @Autowired
    RoomService roomService;

    @PostMapping("/create")
    public ResponseEntity<String> createRoom(
            @RequestParam("name") String name
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roomService.createRoom(name));
    }

    @PostMapping("/join")
    public ResponseEntity<String> joinRoom(
            @RequestParam("code") String code
    ) {
        try {
            Room room = roomService.joinRoom(code);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("joined to the room " + room.getName());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }


}
