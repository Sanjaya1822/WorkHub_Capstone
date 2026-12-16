package entity;

public class Plant {

    private int plantID;
    private String plantName;
    private String city;

    // Default constructor
    public Plant() {
        plantID = 0;
        plantName = "Unknown Plant";
        city = "Unknown City";
    }

    // Parameterized constructor
    public Plant(int plantID, String plantName, String city) {
        setPlantID(plantID);
        setPlantName(plantName);
        setCity(city);
    }

    public int getPlantID() {
        return plantID;
    }

    public void setPlantID(int plantID) {
        if (plantID < 0) {
            throw new IllegalArgumentException("Plant ID cannot be negative");
        }
        this.plantID = plantID;
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        if (plantName == null || plantName.isBlank()) {
            throw new IllegalArgumentException("Plant name is required");
        }
        this.plantName = plantName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City is required");
        }
        this.city = city;
    }

    @Override
    public String toString() {
        return plantName + " - " + city;
    }
}
