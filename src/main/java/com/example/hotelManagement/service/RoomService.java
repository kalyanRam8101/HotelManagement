package com.example.hotelManagement.service;

import com.example.hotelManagement.entity.Room;
import com.example.hotelManagement.repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepo;

    public RoomService(RoomRepository roomRepo) {
        super();
        this.roomRepo = roomRepo;
    }

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public Room addRoom(Room room) {
        room.setStatus("AVAILABLE");
        return roomRepo.save(room);
    }
}
