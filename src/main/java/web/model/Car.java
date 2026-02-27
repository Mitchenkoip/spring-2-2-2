package web.model;

public class Car {
    private String model;
    private String seria;
    private int year;

    public Car(String model, String seria, int year) {
        this.model = model;
        this.seria = seria;
        this.year = year;
    }

    public String getModel() {
        return model;
    }

    public String getSeria() {
        return seria;
    }

    public int getYear() {
        return year;
    }
}
