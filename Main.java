
public class Main {
    public static void main(String[] args) {

        // Organizer objects
        Organizer org1 = new Organizer("Ministry of Digital Development", "87007778899");
        Organizer org2 = new Organizer("NNEF", "87771112233");
        Organizer org3 = new Organizer("Gakku", "87051112121");

        Participant p1 = new Participant("Nurali", 18);
        Participant p2 = new Participant("Ilyas", 18);

        Person person1 = org1;
        Person person2 = p1;

        System.out.println(person1);
        System.out.println(person2);

        Event event1 = new Event("Digital Bridge", "2025-10-02", org1);
        Event event2 = new Event("IT FEST", "2025-12-05", org2);
        Event event3 = new Event("Music Fest", "2025-07-06", org3);


        EventManager manager = new EventManager();
        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        System.out.println("\nAll events:");
        manager.printAll();

        System.out.println("\nSearch event:");
        System.out.println(manager.searchByName("IT FEST"));

        System.out.println("\nFilter by organizer Mansur:");
        manager.filterByOrganizer("Mansur")
                .forEach(System.out::println);

        System.out.println("\nSorted by date:");
        manager.sortByDate();
        manager.printAll();

        // equals() test
        System.out.println("\nEquals test:");
        Event e4 = new Event("Conference", "2025-04-10", org2);
        System.out.println(event1.equals(e4));
    }
}


