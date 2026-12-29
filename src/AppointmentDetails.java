public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValid(date) ? date.trim() : "TBD";
        this.time = isValid(time) ? time.trim() : "00:00";
        this.room = isValid(room) ? room.trim() : "Room 101";
    }

    private boolean isValid(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }

    public boolean setDate(String date) {
        if (!isValid(date)) return false;
        this.date = date.trim();
        return true;
    }

    public boolean setTime(String time) {
        if (!isValid(time)) return false;
        this.time = time.trim();
        return true;
    }

    public boolean setRoom(String room) {
        if (!isValid(room)) return false;
        this.room = room.trim();
        return true;
    }

    // package-private хелпер для форматирования внутри пакета
    String formatShort() {
        return date + " at " + time + " (Room " + room + ")";
    }

    @Override
    public String toString() {
        return "Details{" + formatShort() + "}";
    }
}