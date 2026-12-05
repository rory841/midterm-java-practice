public class Client {

    enum ClientType{
        LOYALTY_MEMBER(0.12, "Loyalty"),
        STANDARD_MEMBER(0.0, "Standard");

        private double discountPercent;
        private String label;

        ClientType(double discountPercent, String label) {
            this.discountPercent = discountPercent;
            this.label = label;
        }

        public double getDiscountPercent() {
            return discountPercent;
        }

        public String getLabel() {
            return label;
        }

        static ClientType fromAge(int age){
            return (age>= 55) ? LOYALTY_MEMBER : STANDARD_MEMBER;
        }
    }

    private String name;
    private int age;
    private String contactNumber;
    private int bookingId;
    private static int nextBookingId = 700;

    private ClientType clientType;

    public Client(String name, int age, String contactNumber) {
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;

        this.clientType = ClientType.fromAge(age);

        this.bookingId = nextBookingId ++; //post-increment operator, this.booking id will
                                            // get 700
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public int getBookingId() {
        return bookingId;
    }

    public ClientType getClientType() {
        return clientType;
    }
}
