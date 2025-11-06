package entity;

public class Hour {
    private int hour;
    private int numberOfBuyers;
    private String comment;

    public Hour(int hour, int numberOfBuyers, String comment) {
        if (hour < 0 || hour > 23) throw new IllegalArgumentException("Година має бути від 0 до 23");
        this.hour = hour;
        this.numberOfBuyers = numberOfBuyers;
        this.comment = comment != null ? comment : "";
    }


    public int getNumberOfBuyers() {
        return numberOfBuyers;
    }

    public String getComment() {
        return comment;
    }

    @Override
    public String toString() {
        return String.format("Година %02d: %d покупців, коментар: \"%s\"", hour, numberOfBuyers, comment);
    }
}
