package kostpintar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Merepresentasikan properti rumah kos yang memiliki kumpulan kamar (Composition).
 */
public class BoardingHouse {
    private String name;
    private String address;
    private final List<Room> rooms;

    public BoardingHouse(String name, String address) {
        this.name = name;
        this.address = address;
        this.rooms = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void addRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Kamar tidak boleh null.");
        }
        if (findRoomByNumber(room.getRoomNumber()) != null) {
            throw new IllegalArgumentException("Nomor kamar " + room.getRoomNumber() + " sudah terdaftar.");
        }
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (!room.isOccupied()) {
                available.add(room);
            }
        }
        return available;
    }

    public Room findRoomByNumber(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                return room;
            }
        }
        return null;
    }
}
