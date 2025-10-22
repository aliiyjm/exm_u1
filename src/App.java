import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {

        Ticket t1 = new Ticket(1, "HIGH", "Falla crítica");
        Ticket t2 = new Ticket(2, "NORMAL", "Consulta general");
        Ticket t3 = new Ticket(3, "HIGH", "Corte del servicio");
        Ticket t4 = new Ticket(4, "NORMAL", "Solicitud de info");
        Ticket t5 = new Ticket(5, "NORMAL", "Duda de facturación");
        Ticket t6 = new Ticket(6, "HIGH", "Urgente de cliente VIP");

        List<Ticket> tickets = new ArrayList<>();
        tickets.add(t1);
        tickets.add(t2);
        tickets.add(t3);
        tickets.add(t4);
        tickets.add(t5);
        tickets.add(t6);

        System.out.println("Lista original:");
        for (Ticket t : tickets) {
            System.out.println(t);
        }

        Utils utils = new Utils(tickets, null, null, null);

        utils.classifyRec(tickets, 0, utils.getHighQ(), utils.getNormalQ());

        System.out.println("\nAtendiendo HIGH");
        utils.attendQueueRec(utils.getHighQ(), utils.getServed());

        System.out.println("\nAtendiendo NORMAL");
        utils.attendQueueRec(utils.getNormalQ(), utils.getServed());

        System.out.println("\nHistorial:");
        System.out.println(utils.getServed());
        Stack<Ticket> servedStack = utils.getServed();
        int j = servedStack.size() - 1;
        while (j >= 0) {
            System.out.println(servedStack.get(j));
            j--;
        }
    }
}