
package dao;

import entity.Plant;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantDAO implements IPlantDAO {

    private Plant mapPlant(ResultSet rs) throws SQLException {

        return new Plant(
                rs.getInt("PlantID"),
                rs.getString("PlantName"),
                rs.getString("City")
        );
    }

    @Override
    public Plant getPlantById(int plantId) {

        String sql = "SELECT * FROM Plant WHERE PlantID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, plantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapPlant(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving plant", e);
        }

        throw new RuntimeException("Plant not found: " + plantId);
    }

    @Override
    public List<Plant> getAllPlants() {

        List<Plant> plants = new ArrayList<>();

        String sql = "SELECT * FROM Plant";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                plants.add(mapPlant(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving plants", e);
        }

        return plants;
    }

    @Override
    public void addPlant(Plant plantData) {

        if (plantData == null) {
            throw new IllegalArgumentException("Plant cannot be null");
        }

        String sql = "INSERT INTO Plant (PlantName, City) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, plantData.getPlantName());
            ps.setString(2, plantData.getCity());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding plant", e);
        }
    }

    @Override
    public void updatePlant(Plant plantData) {

        if (plantData == null) {
            throw new IllegalArgumentException("Plant cannot be null");
        }

        String sql = "UPDATE Plant SET PlantName=?, City=? " +
                "WHERE PlantID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, plantData.getPlantName());
            ps.setString(2, plantData.getCity());
            ps.setInt(3, plantData.getPlantID());

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Plant not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating plant", e);
        }
    }

    @Override
    public void deletePlant(int plantId) {

        String sql = "DELETE FROM Plant WHERE PlantID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, plantId);

            if (ps.executeUpdate() == 0) {
                throw new RuntimeException("Plant not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting plant", e);
        }
    }
}
