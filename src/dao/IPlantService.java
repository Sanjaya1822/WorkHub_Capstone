
package dao;

import entity.Plant;
import java.util.List;

public interface IPlantService {

    Plant getPlantById(int plantId);

    List<Plant> getAllPlants();

    void addPlant(Plant plantData);

    void updatePlant(Plant plantData);

    void deletePlant(int plantId);
}
