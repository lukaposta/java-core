package gradetracker;

public record Address(String city, String street) {

    @Override
    public String toString() {
        return street + ", " + city;
    }
}
