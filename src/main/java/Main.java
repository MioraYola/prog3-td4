import java.time.Instant;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(); 

        String referenceToTest = "ORD0001";

        try {
            Order test = order.findOrderByReference(referenceToTest);

            System.out.println("Order trouvé !");
            System.out.println("ID : " + order.getId());
            System.out.println("Reference : " + order.getReference());
            System.out.println("Création : " + order.getCreationDatetime());
            System.out.println("Type : " + order.getOrderType());
            System.out.println("Statut : " + order.getOrderStatut());
            System.out.println("Nombre de plats : " + order.getDishOrderList().size());

        } catch (RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}


