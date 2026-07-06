import java.util.ArrayList;
import java.util.List;

import controller.TicketController;
import models.TicketSoporte;

public class App {
    public static void main(String[] args) throws Exception {
        runTickets();
    }

    private static void runTickets() {
        List<TicketSoporte> tickets = new ArrayList<>();
        tickets.add(new TicketSoporte("TK-104", "Ana Torres", 5));
        tickets.add(new TicketSoporte("TK-101", "Luis Mora", 2));
        tickets.add(new TicketSoporte("TK-108", "Carlos Vega", 4));
        tickets.add(new TicketSoporte("TK-104", "Ana Torre", 5));
        tickets.add(new TicketSoporte("TK-103", "Luis Andrade", 3));
        tickets.add(new TicketSoporte("TK-107", "Mateo Rojas", 1));
        tickets.add(new TicketSoporte("TK-102", "Sofia Cordero", 4));
        tickets.add(new TicketSoporte("TK-106", "Carlos Mendez", 5));
        tickets.add(new TicketSoporte("TK-105", "Ana Molina", 2));

        System.out.println("===== FILTRAR Y ORDENAR TICKETS ======");
        TicketController controller = new TicketController();
        controller.filtrarYOrdenarTickets(tickets, 3);
        System.out.println("===== AGRUPAR CODIGOS POR PRIORIDAD ======");

        controller.agruparCodigosPorPrioriadad(tickets);
    }

}
