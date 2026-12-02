package com.shwethadev.chatapi.persistence;

import com.shwethadev.chatapi.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room,Long> {
    Optional<Room> findRoomByRoomCode(String roomCode);
}
