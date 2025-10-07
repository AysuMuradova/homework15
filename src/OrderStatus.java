public enum OrderStatus {
    NEW("Yeni sifariş"),
    PROCESSING("Emalda"),
    SHIPPED("Göndərilib"),
    DELIVERED("Çatdırılıb"),
    CANCELLED("Ləğv edilib");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription(){
        return description;
    }


}
