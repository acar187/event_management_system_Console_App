import java.util.ArrayList;
import java.util.List;

public class EventManager {
    private List<Benutzer> benutzerListe = new ArrayList<>();
    private List<Event> eventListe = new ArrayList<>();
    private List<Kategorie> kategorieListe = new ArrayList<>();

    public void benutzerHinzufuegen(int id, String name){
        Benutzer b = new Benutzer(id, name);
        benutzerListe.add(b);
        System.out.println("Benutzer angelegt: " + b);
    }

    public void eventHinzufuegen(String name, String datum, String ort, Kategorie kategorie){
        Event e = new Event(name, datum, ort, kategorie);
        eventListe.add(e);
        System.out.println("Event angelegt: " + e + " [Kategorie: " + kategorie +"]");
    }

    public void addEventHinzufuegen(Event event){
        eventListe.add(event);
        System.out.println("Event angelegt: " + event.getName() + " [Kategorie: " + event.getKategorie().getName() +"]");
    }

    public void kategorieHinzufuegen(String name){
        Kategorie k = new Kategorie(name);
        kategorieListe.add(k);
        System.out.println("Kategorie angelegt: " + name);
    }

    public void ticketBuchen(int tickteId, Benutzer benutzer,Event event, double preis){
        Ticket t = new Ticket(tickteId, benutzer, event, preis);
        System.out.println("Ticket gebucht: " + t);
    }

    public void alleEventsAnzeigen(){
        System.out.println("Alle Events:");
        for (Event e : eventListe) {
            System.out.println(e);
        }
    }

    public void alleBenutzerAnzeigen(){
        System.out.println("Alle Benutzer:");
        for (Benutzer benutzer : benutzerListe) {
            System.out.println(benutzer);
        }
    }

    public Benutzer findeBenutzer(int id){
        for (Benutzer benutzer : benutzerListe) {
            if (benutzer.getId() == id) {   
                return benutzer;
            }
        }
        return null;
    }

    public Event findeEvent(String name){
        for (Event  event : eventListe) {
            if (event.getName().equalsIgnoreCase(name)) {
                return event;
            }
        }
        return null;
    }

    public Kategorie findeKategorie(String name){
        for (Kategorie kategorie : kategorieListe) {
            if (kategorie.getName().equalsIgnoreCase(name)) {
                return kategorie;                
            }
        }
        return null;
    }
}
