public class Package {
    private String packageId;
    private String packageName;
    private String therapyCategory;
    private int capacity;
    private String timeSlot;
    private int availableSlots;
    private double pricePerPerson;


    public Package(String packageId, String packageName, String therapyCategory,
                   int capacity, String timeSlot, int availableSlots, double pricePerPerson) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.therapyCategory = therapyCategory;
        this.capacity = capacity;
        this.timeSlot = timeSlot;
        this.availableSlots = availableSlots;
        this.pricePerPerson = pricePerPerson;
    }

    public String getPackageId() {
        return packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public String getTherapyCategory() {
        return therapyCategory;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public double getPricePerPerson() {
        return pricePerPerson;
    }

    public boolean hasEnoughSlots(int requestedSlots){
        return requestedSlots > availableSlots || requestedSlots <= 0;
    }
    public void bookPackage(int requestedSlots){
        if(hasEnoughSlots(requestedSlots)){
            System.err.println("Cannot complete booking!");
            throw new IllegalArgumentException("Not enough slots");
        }
        this.availableSlots -= requestedSlots;
    }
    public String formatDisplayLine(){
        return String.format("%s - %s (%s, capacity %d) - %s - Rs.%.2f per person - slots left: %d",
                packageId, packageName, therapyCategory, capacity, timeSlot, pricePerPerson, availableSlots);
    }
}
