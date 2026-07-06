package controller;

import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import models.TicketSoporte;

public class TicketController {

  public void filtrarYOrdenarTickets(List<TicketSoporte> tickets, int prioridadMinima) {
    Set<TicketSoporte> ticketSoportes = new TreeSet<>(
        (t1, t2) -> {
          if (t1.getCodigo().equalsIgnoreCase(t2.getCodigo()) && t1.getPrioridad() == t2.getPrioridad()) {
            return 0;
          }
          if (Integer.compare(t2.getPrioridad(), t1.getPrioridad()) != 0) {
            return Integer.compare(t2.getPrioridad(), t1.getPrioridad());
          }
          return t2.getTecnico().compareToIgnoreCase(t1.getTecnico());
        });
    for (TicketSoporte ticket : tickets) {
      if (prioridadMinima < ticket.getPrioridad()) {
        ticketSoportes.add(ticket);
      }
    }
    print(ticketSoportes);
  }

  public void agruparCodigosPorPrioriadad(List<TicketSoporte> tickets) {
    Map<String, Set<String>> mapaTickets = new HashMap<>();
    Set<String> alta = new TreeSet<>();
    Set<String> media = new TreeSet<>();
    Set<String> baja = new TreeSet<>();
    for (TicketSoporte ticket : tickets) {
      if (ticket.getPrioridad() == 1) {
        baja.add(ticket.getCodigo().split("-")[1]);
      } else if (ticket.getPrioridad() <= 3) {
        media.add(ticket.getCodigo().split("-")[1]);
      } else {
        alta.add(ticket.getCodigo().split("-")[1]);
      }
    }
    mapaTickets.put("ALTA", alta);
    System.out.println("ALTA");
    for (String numeroTicket : mapaTickets.get("ALTA")) {
      System.out.println(numeroTicket);

    }
    mapaTickets.put("MEDIA", media);
    System.out.println("MEDIA");
    for (String numeroTicket : mapaTickets.get("MEDIA")) {
      System.out.println(numeroTicket);
    }

    mapaTickets.put("BAJA", baja);
    System.out.println("Baja");
    for (String numeroTicket : mapaTickets.get("BAJA")) {
      System.out.println(numeroTicket);
    }

  }

  public void print(Set<TicketSoporte> ticketSoportes) {
    for (TicketSoporte ticketSoporte : ticketSoportes) {
      System.out.println(ticketSoporte);
    }
  }

}
