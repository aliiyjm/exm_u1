import java.util.*;

public class Utils {

    List<Ticket> tickets;
    Queue<Ticket> highQ;
    Queue<Ticket> normalQ;
    Stack<Ticket> served;

    public Utils(List<Ticket> tickets, Queue<Ticket> highQ, Queue<Ticket> normalQ, Stack<Ticket> served) {
        this.tickets = new ArrayList<>();
        this.highQ = new ArrayDeque<>();
        this.normalQ = new ArrayDeque<>();
        this.served = new Stack<>();
    }

    public void classifyRec(List<Ticket> list, int idx, Queue<Ticket> highQ, Queue<Ticket> normalQ) {
        if (idx == list.size()) {
            return; // caso base
        }

        Ticket current = list.get(idx);
        if (current.getLevel().equalsIgnoreCase("HIGH")) {
            highQ.offer(current);
        } else if (current.getLevel().equalsIgnoreCase("NORMAL")) {
            normalQ.offer(current);
        }

        classifyRec(list, idx + 1, highQ, normalQ); // llamada recursiva
    }

    public void attendQueueRec(Queue<Ticket> q, Stack<Ticket> served) {
        if (q.isEmpty()) {
            return; // caso base
        }

        Ticket t = q.poll();
        System.out.println("Atendiendo: " + t);
        served.push(t);

        attendQueueRec(q, served); // llamada recursiva
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public Queue<Ticket> getHighQ() {
        return highQ;
    }

    public void setHighQ(Queue<Ticket> highQ) {
        this.highQ = highQ;
    }

    public Queue<Ticket> getNormalQ() {
        return normalQ;
    }

    public void setNormalQ(Queue<Ticket> normalQ) {
        this.normalQ = normalQ;
    }

    public Stack<Ticket> getServed() {
        return served;
    }

    public void setServed(Stack<Ticket> served) {
        this.served = served;
    }
}
