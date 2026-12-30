import java.util.ArrayList;
import java.util.List;

public class Main {
    // The service depends on an interface, not a concrete class
    interface MessageSender { void send(String to, String text); }     // owned by the business layer

    static class OrderService {
        private final MessageSender sender;
        OrderService(MessageSender sender) { this.sender = sender; }   // injected, not constructed
        void place(String customer) { sender.send(customer, "order placed"); }
    }

    static class SmtpSender implements MessageSender {
        public void send(String to, String text) { System.out.println("SMTP -> " + to + ": " + text); }
    }

    public static void main(String[] args) {
        new OrderService(new SmtpSender()).place("asha@acme.com");

        List<String> sent = new ArrayList<>();                          // test double, no mail server
        new OrderService((to, text) -> sent.add(to + "|" + text)).place("test");
        System.out.println(sent);
    }
}
