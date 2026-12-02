package club.model;

public abstract class Membership {
    private static int counter = 0;

    private final String id;
    private final String name;
    private final int months;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
        this.name = name;
        this.months = months;
        this.id = String.format("FC%03d", ++counter);
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months
                + " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return counter;
    }
}
