package storage;

import entity.Hour;
import entity.Kiosk24Hour;

import java.util.*;
import java.util.stream.Collectors;

public class KioskSetStorage extends Kiosk24Hour {
    private final SortedSet<Hour> hours;

    public KioskSetStorage(String name, String address, Comparator<Hour> comparator) {
        super(name, address);
        this.hours = new TreeSet<>(comparator);
    }

    public void addHour(Hour hour) {
        hours.add(hour);
    }


    public int getTotalBuyers() {
        return hours.stream().mapToInt(Hour::getNumberOfBuyers).sum();
    }

    public Hour getHourWithMinBuyers() {
        return hours.first();
    }

    public List<Hour> getCommentsContaining(String keyword) {
        return hours.stream()
                .filter(h -> h.getComment().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return super.toString() + ", годин: " + hours.size();
    }
}