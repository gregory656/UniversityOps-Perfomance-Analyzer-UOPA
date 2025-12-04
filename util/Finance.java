package util;

/**
 * Handles financial information for a student.
 * Includes total fees, amount paid, and balance.
 */
public class Finance {
    private double totalFees;
    private double paid;

    /**
     * Constructor for Finance.
     */
    public Finance() {
        this.totalFees = 0.0;
        this.paid = 0.0;
    }

    // Getters and Setters
    public double getTotalFees() {
        return totalFees;
    }

    public void setTotalFees(double totalFees) {
        this.totalFees = totalFees;
    }

    public double getPaid() {
        return paid;
    }

    public void setPaid(double paid) {
        this.paid = paid;
    }

    /**
     * Calculates the balance (totalFees - paid).
     * @return The balance
     */
    public double getBalance() {
        return totalFees - paid;
    }

    /**
     * Records a payment.
     * @param amount The amount paid
     */
    public void recordPayment(double amount) {
        if (amount > 0) {
            this.paid += amount;
        }
    }

    @Override
    public String toString() {
        return "Finance{" +
                "totalFees=" + totalFees +
                ", paid=" + paid +
                ", balance=" + getBalance() +
                '}';
    }
}
