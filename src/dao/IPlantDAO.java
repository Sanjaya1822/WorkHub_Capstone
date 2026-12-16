package dao;

import entity.Plant;
import java.util.List;

public interface IPlantDAO {
    Plant getPlantById(int id);
    List<Plant> getAllPlants();
    void addPlant(Plant data);
    void updatePlant(Plant data);
    void deletePlant(int id);
}
