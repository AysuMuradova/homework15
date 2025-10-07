public enum PriorityLevel {
    LOW("Normal sürət"),
    MEDIUM("Sürətli"),
    HIGH("Təcili");

    private final String description;

    PriorityLevel(String description) {
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

}
