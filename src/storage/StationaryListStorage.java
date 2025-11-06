package storage;

import entity.Hour;
import entity.Kiosk24Hour;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StationaryListStorage extends Kiosk24Hour {
    private final List<Hour> hours;

    public StationaryListStorage(String name, String address) {
        super(name, address);
        this.hours = new ArrayList<>();
    }

    public void addHour(Hour hour) {
        hours.add(hour);
    }


    public int getTotalBuyers() {
        return hours.stream().mapToInt(Hour::getNumberOfBuyers).sum();
    }

    public Hour getHourWithMinBuyers() {
        return Collections.min(hours, (h1, h2) -> Integer.compare(h1.getNumberOfBuyers(), h2.getNumberOfBuyers()));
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
