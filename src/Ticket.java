public class Ticket {
    private int tickteId;
    private Benutzer benutzer;
    private Event event;
    private double preis;

    public Ticket(int tickteId, Benutzer benutzer,Event event, double preis){
        this.tickteId = tickteId;
        this.benutzer = benutzer;
        this.event = event;
        this.preis = preis;

        benutzer.ticketHinzufuegen(this);
        event.ticketHinzufuegen(this);
    }

    public int getTickteId() {
        return tickteId;
    }
    public Benutzer getBenutzer() {
        return benutzer;
    }
    public Event getEvent() {
        return event;
    }

    public double getPreis() {
        return preis;
    }
    @Override
    public String toString() {
        return "Ticket #: " + tickteId + " für " + benutzer.getName() + " in " + event.getOrt()+ " - Event: " +event.getName()+" (Preis: "+ preis +" EURO)";
    }
}
