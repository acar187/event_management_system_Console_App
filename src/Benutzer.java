import java.util.ArrayList;
import java.util.List;

public class Benutzer {
    private int id;
    private String name;
    private List<Ticket>ticketListe = new ArrayList<>();
    

    public Benutzer(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void ticketHinzufuegen(Ticket t){
        ticketListe.add(t);
    }

    public void alleTicketListeAnzeigen(){
        System.out.println("Tickets von " + name +":");
        for (Ticket ticket : ticketListe) {
            System.out.println("  - " + ticket);
        }
    }
    

    @Override
    public String toString() {    
        return "ID: " + id +", Name: " + name;
    }
}