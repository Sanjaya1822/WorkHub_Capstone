package service;

import dao.IPlantDAO;
import dao.PlantDAO;
import dao.IPlantService;
import entity.Plant;
import java.util.List;

public class PlantService implements IPlantService {
    private final IPlantDAO dao;

    public PlantService() { this(new PlantDAO()); }
    public PlantService(IPlantDAO dao) {
        if (dao == null) throw new IllegalArgumentException("DAO cannot be null");
        this.dao = dao;
    }

    @Override public Plant getPlantById(int id) { return dao.getPlantById(id); }
    @Override public List<Plant> getAllPlants() { return dao.getAllPlants(); }
    @Override public void addPlant(Plant data) {
        if (data == null) throw new IllegalArgumentException("Plant cannot be null");
        dao.addPlant(data);
    }
    @Override public void updatePlant(Plant data) {
        if (data == null) throw new IllegalArgumentException("Plant cannot be null");
        dao.updatePlant(data);
    }
    @Override public void deletePlant(int id) { dao.deletePlant(id); }
}
