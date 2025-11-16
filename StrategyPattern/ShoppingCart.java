import java.util.ArrayList;
import java.util.List;
public class ShoppingCart {
    private List<Integer> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;
    public void addItem(int price) { items.add(price); System.out.println("Added item worth " + price); }
    public int calculateTotal() { return items.stream().mapToInt(Integer::intValue).sum(); }
    public void setPaymentStrategy(PaymentStrategy strategy) { this.paymentStrategy = strategy; }
    public void pay() { int total = calculateTotal(); System.out.println("Total: " + total); paymentStrategy.pay(total); }
}