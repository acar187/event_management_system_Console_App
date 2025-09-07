import java.util.ArrayList;
import java.util.List;

public class Event {
    private String name;
    private String datum;
    private String ort;
    private Kategorie kategorie;
    private List<Ticket>ticketListe = new ArrayList<>();


    public Event(String name, String datum, String ort, Kategorie kategorie){
        this.name = name;
        this.datum = datum;
        this.ort = ort;
        this.kategorie = kategorie;
    }
    
    public String getName() {
        return name;
    }
    public String getDatum() {
        return datum;
    }
    public String getOrt() {
        return ort;
    }

    public Kategorie getKategorie() {
        return kategorie;
    }

    public void ticketHinzufuegen(Ticket t){
        ticketListe.add(t);
    }

    public void alleTeilnehmerListeAnzeigen(){
        System.out.println("Teilnhmer für "+ name+ ":");
            for (Ticket ticket : ticketListe) {
                System.out.println("  - " + ticket.getBenutzer().getName());
            }
    }

    @Override
    public String toString() {
        return "Event: " + name + " am " + datum + " in " + ort + " | Kategorie:  " + kategorie;
    }

}
