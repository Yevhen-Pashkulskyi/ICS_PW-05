 package entity;

import java.util.List;

public abstract class Kiosk24Hour {
    private String name;
    private String address;

    public Kiosk24Hour(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }

    public abstract void addHour(Hour hour);
    public abstract int getTotalBuyers();
    public abstract Hour getHourWithMinBuyers();
    public abstract List<Hour> getCommentsContaining(String keyword);

    @Override
    public String toString() {
        return "Kiosk24Hour{name='" + name + "', address='" + address + "'}";
    }
}