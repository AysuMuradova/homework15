import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class OrderManager {

    private List<Order>orders= new ArrayList<>();
    private Scanner sc= new Scanner(System.in);

    private void addOrder(){
        System.out.println("Sifaris id -i daxil edin !");
        Integer id=sc.nextInt();
        sc.nextLine();

        System.out.println("Meblegi daxil edin !");
        String amount = sc.nextLine();
        Double totalAmount =Double.parseDouble(amount);

        System.out.println("Prioriteti daxil edin ! (LOW, MEDIUM, HIGH):");
        PriorityLevel priorityLevel = PriorityLevel.valueOf(sc.nextLine().toUpperCase());

        Order order = new Order(id,totalAmount,priorityLevel);
        orders.add(order);
        System.out.println("Sifaris elave edildi !");

    }

    private Order findOrderById (Integer id){
        for (Order order:orders){
            if (order.getId().equals(id)){
                return order;
            }
        }return null;
    }

    private void updateOrderStatus(){

        System.out.print("Statusunu yeniləmək istədiyiniz sifarişin ID-sini daxil edin: ");
        Integer id = sc.nextInt();
        sc.nextLine();

        Order order = findOrderById(id);
        if (order == null) {
            System.out.println("Belə ID ilə sifariş tapılmadı!");
            return;
        }
        System.out.println("Yeni statusu seçin: " + Arrays.toString(OrderStatus.values()));
        String statusInput = sc.nextLine().toUpperCase();

        try {
            OrderStatus newOrderstatus = OrderStatus.valueOf(statusInput);
            order.updateStatus(newOrderstatus);
            System.out.println("Status yenilendi: "+order);


            switch (newOrderstatus) {
                case SHIPPED -> System.out.println("Sifariş göndərilib. Müştəriyə bildiriş göndərilir...");
                case DELIVERED -> System.out.println("Sifariş çatdırılıb. Müştəri razılığı gözlənilir.");
                case CANCELLED -> System.out.println("Sifariş ləğv edildi. Pul geri qaytarılacaq.");
                default -> System.out.println("Status yeniləndi.");
            }
            System.out.println("Statusun sıra nömrəsi (ordinal): " + newOrderstatus.ordinal());



        }catch (IllegalArgumentException e) {
            System.out.println("Yanlış status dəyəri!");
        }

    }


    private void markOrderAsPaid() {
        System.out.print("Ödənilmiş kimi qeyd etmək istədiyiniz sifarişin ID-sini daxil edin: ");
        Integer id = sc.nextInt();
        sc.nextLine();

        Order order = findOrderById(id);
        if (order != null) {
            order.markAsPaid();
            System.out.println("Sifariş ödənildi: " + order);
        } else {
            System.out.println("Belə ID ilə sifariş tapılmadı!");
        }
    }

    private void listOrders() {
        System.out.println("Filtrləmə növünü seçin:");
        System.out.println("1. Bütün sifarişlər");
        System.out.println("2. Yalnız ödənilmiş sifarişlər");
        System.out.println("3. Yalnız yüksək prioritetli sifarişlər");
        System.out.print("Seçim: ");
        int secim = sc.nextInt();
        sc.nextLine();

        List<Order> filtered = switch (secim) {
            case 2 -> orders.stream().filter(Order::getIsPaid).toList();
            case 3 -> orders.stream().filter(o -> o.getPriority() == PriorityLevel.HIGH).toList();
            default -> orders;
        };

        if (filtered.isEmpty()) {
            System.out.println("Heç bir sifariş tapılmadı.");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private void printTotalPaidAmount() {
        Double total = orders.stream()
                .filter(Order::getIsPaid)
                .map(Order::getTotalAmount)
                .reduce(0.0, Double::sum);
        System.out.println("Ödənilmiş sifarişlərin ümumi cəmi: " + total);
    }




    public void run() {
        System.out.println("OrderManager-ə xoş gəlmisiniz!");

        while (true) {
            System.out.println("\n1. Yeni sifariş əlavə et");
            System.out.println("2. Sifariş statusunu yenilə");
            System.out.println("3. Sifarişi ödənilmiş kimi qeyd et");
            System.out.println("4. Sifarişləri göstər");
            System.out.println("5. Ödənilmiş sifarişlərin ümumi cəmini göstər");
            System.out.println("6. Çıxış");
            System.out.print("Seçiminizi daxil edin: ");

            int secim = sc.nextInt();
            sc.nextLine();

            switch (secim) {
                case 1 -> addOrder();
                case 2 -> updateOrderStatus();
                case 3 -> markOrderAsPaid();
                case 4 -> listOrders();
                case 5 -> printTotalPaidAmount();
                case 6 -> {
                    System.out.println("Proqram bitdi. Sağ olun!");
                    return;
                }
                default -> System.out.println("Yanlış seçim! Yenidən cəhd edin.");
            }
        }
    }

    public static void main(String[] args) {
        new OrderManager().run();
    }

}
