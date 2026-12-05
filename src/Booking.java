import java.util.Locale;

public class Booking {
    private Client client;
    private Package aPackage; // package is a reserved java keyword,
                                // therefore use something else, e.g aPackage
    private PaymentMethod paymentMethod;

    private int noOfPeople;

    private double subtotal;
    private double discountAmount;
    private double wellnessTax;
    private double cardFeeAmount;
    private double finalAmount;

    public Booking(Client client, Package aPackage, PaymentMethod paymentMethod, int noOfPeople) {
        this.client = client;
        this.aPackage = aPackage;
        this.paymentMethod = paymentMethod;
        this.noOfPeople = noOfPeople;

        this.subtotal = noOfPeople * aPackage.getPricePerPerson();
        this.discountAmount = subtotal * client.getClientType().getDiscountPercent();
        double afterDiscount = subtotal - discountAmount;

        this.wellnessTax = afterDiscount * 0.08;
        double afterWellnessTax = afterDiscount + wellnessTax;

        this.cardFeeAmount = afterWellnessTax * paymentMethod.getFeeRate();
        this.finalAmount = afterWellnessTax + cardFeeAmount;

        aPackage.bookPackage(noOfPeople);
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public String toReceiptString() {
        return String.join(System.lineSeparator(),
                "GreenLeaf Wellness & Spa - BOOKING RECEIPT",
                "Booking ID     : " + client.getBookingId(),
                "Client Name    : " + client.getName(),
                "Package        : " + aPackage.getPackageName(),
                "Time Slot      : " + aPackage.getTimeSlot(),
                "Client Type    : " + client.getClientType().getLabel(),
                "No. of People  : " + noOfPeople,
                String.format("Price/Person   : Rs.%.2f", aPackage.getPricePerPerson()),
                String.format( "Discount       : Rs.%.2f", discountAmount),
                String.format("Wellness Tax   : Rs.%.2f", wellnessTax),
                "Payment Method : " + paymentMethod.name(),
                String.format("Final Amount   : Rs.%.2f", finalAmount)
        ) + System.lineSeparator();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "client=" + client +
                ", aPackage=" + aPackage +
                ", paymentMethod=" + paymentMethod +
                ", noOfPeople=" + noOfPeople +
                ", subtotal=" + subtotal +
                ", discountAmount=" + discountAmount +
                ", wellnessTax=" + wellnessTax +
                ", cardFeeAmount=" + cardFeeAmount +
                ", finalAmount=" + finalAmount +
                '}';
    }
}
