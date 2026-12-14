package kostpintar.pattern;

import kostpintar.model.DeluxeRoom;
import kostpintar.model.Room;
import kostpintar.model.StandardRoom;
import kostpintar.model.VIPRoom;

/**
 * Factory Pattern untuk membuat objek kamar sesuai tipe yang diminta.
 */
public final class RoomFactory {
    private RoomFactory() {
    }

    public static Room createRoom(String type, String roomNumber, int floor, double basePrice) {
        if (type == null) {
            throw new IllegalArgumentException("Tipe kamar tidak boleh null.");
        }
        switch (type.trim().toUpperCase()) {
            case "STANDARD":
                return new StandardRoom(roomNumber, floor, basePrice, true);
            case "DELUXE":
                return new DeluxeRoom(roomNumber, floor, basePrice, 100000);
            case "VIP":
                return new VIPRoom(roomNumber, floor, basePrice, true, 200000);
            default:
                throw new IllegalArgumentException("Tipe kamar tidak dikenal: " + type);
        }
    }
}
