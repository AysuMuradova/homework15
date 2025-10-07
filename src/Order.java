public class Order {
    private Integer id;
    private Double totalAmount;
    private OrderStatus status;
    private PriorityLevel priority;
    private Boolean isPaid;


    public Order(Integer id, Double totalAmount, PriorityLevel priority) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.priority = priority;
        this.status = OrderStatus.NEW;
        this.isPaid = false;
    }

    public Integer getId() { return id; }
    public Double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public PriorityLevel getPriority() { return priority; }
    public Boolean getIsPaid() { return isPaid; }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }
    public void markAsPaid(){
        this.isPaid=true;
    }

    @Override
    public String toString() {
        return String.format(
                "Order{id=%d, totalAmount=%.2f, status=%s, priority=%s, isPaid=%s}",
                id, totalAmount, status, priority, isPaid
        );
    }



}
