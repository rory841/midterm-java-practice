public enum PaymentMethod {
    CASH(0.0),
    CARD(0.025);

    private final double feeRate;

    PaymentMethod(double feeRate) {
        this.feeRate = feeRate;
    }

    public double getFeeRate() {
        return feeRate;
    }

    public static PaymentMethod fromString(String input){
        if(input == null || input.isBlank()){
            throw new IllegalArgumentException("Payment method cannot be empty");
        }

        String cleaned = input.trim().toUpperCase();

        return switch (cleaned) {
            case "CASH" -> CASH;
            case  "CARD" -> CARD;
            default -> throw new IllegalArgumentException("Invalid payment method");
        };
    }
}
