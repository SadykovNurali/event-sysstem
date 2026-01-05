import java.util.Objects;

public class Event {
    private String name;
    private String date;
    private  Organizer organizer;

    public Event(String name, String date, Organizer organizer) {
        this.name = name;
        this.date = date;
        this.organizer = organizer;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public Organizer getOrganizer() {
        return organizer;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Event{name='" + name +
                "', date='" + date +
                "', organizer='" + organizer.getName() + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event)) return false;
        Event event = (Event) o;
        return name.equals(event.name) &&
                date.equals(event.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, date);
    }
}
