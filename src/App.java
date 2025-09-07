public class App {
    public static void main(String[] args) throws Exception {
       EventManager em = new EventManager();

       em.benutzerHinzufuegen(1, "Erkan");
       em.benutzerHinzufuegen(2, "Emel");

       em.kategorieHinzufuegen("Music");
       em.kategorieHinzufuegen("Theater");

       Kategorie music = new Kategorie("Music");
       em.eventHinzufuegen("Techno", "13.09.2025", "Hamburg", music);

       Kategorie theater = new Kategorie("Theater");
       em.eventHinzufuegen("3 Groschen Oper", "2026", "Istanbul", theater);

       Benutzer erkan = em.findeBenutzer(1);
       Event musicEvent = em.findeEvent("Techno");

       em.ticketBuchen(200, erkan, musicEvent, 59.99);

       em.alleBenutzerAnzeigen();
       em.alleEventsAnzeigen();

       musicEvent.alleTeilnehmerListeAnzeigen();
       erkan.alleTicketListeAnzeigen();

       Event e1 = new Event("TechnoEvent", "2025", "Hamburg",music);
       em.addEventHinzufuegen(e1);

       em.alleEventsAnzeigen();
    }
}
