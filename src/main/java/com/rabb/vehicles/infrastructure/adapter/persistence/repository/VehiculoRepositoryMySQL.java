package com.rabb.vehicles.infrastructure.adapter.persistence.repository;

import com.rabb.vehicles.application.port.out.DeleteVehiculoPort;
import com.rabb.vehicles.application.port.out.FindAllVehiculosPort;
import com.rabb.vehicles.application.port.out.FindVehiculoByPlacaPort;
import com.rabb.vehicles.application.port.out.SaveVehiculoPort;
import com.rabb.vehicles.application.port.out.UpdateVehiculoPort;
import com.rabb.vehicles.domain.exception.VehiculoNotFoundException;
import com.rabb.vehicles.domain.model.VehiculoModel;
import com.rabb.vehicles.domain.valueobject.VehiculoPlaca;
import com.rabb.vehicles.infrastructure.adapter.persistence.dto.VehiculoPersistenceDto;
import com.rabb.vehicles.infrastructure.adapter.persistence.exception.PersistenceException;
import com.rabb.vehicles.infrastructure.adapter.persistence.mapper.VehiculoPersistenceMapper;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehiculoRepositoryMySQL implements
        SaveVehiculoPort,
        UpdateVehiculoPort,
        FindVehiculoByPlacaPort,
        FindAllVehiculosPort,
        DeleteVehiculoPort {

    private static final String SQL_INSERT =
            "INSERT INTO vehiculos " +
                    "(placa, marca, modelo, version, color, num_puestos, num_puertas, " +
                    "combustible, kilometros, cilindraje, categoria) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE vehiculos SET " +
                    "marca = ?, modelo = ?, version = ?, color = ?, num_puestos = ?, " +
                    "num_puertas = ?, combustible = ?, kilometros = ?, cilindraje = ?, " +
                    "categoria = ? WHERE placa = ?";

    private static final String SQL_SELECT_BY_PLACA =
            "SELECT placa, marca, modelo, version, color, num_puestos, num_puertas, " +
                    "combustible, kilometros, cilindraje, categoria " +
                    "FROM vehiculos WHERE placa = ? LIMIT 1";

    private static final String SQL_SELECT_ALL =
            "SELECT placa, marca, modelo, version, color, num_puestos, num_puertas, " +
                    "combustible, kilometros, cilindraje, categoria FROM vehiculos";

    private static final String SQL_DELETE =
            "DELETE FROM vehiculos WHERE placa = ?";

    private final DataSource dataSource;

    public VehiculoRepositoryMySQL(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public VehiculoModel save(VehiculoModel vehiculo) {
        VehiculoPersistenceDto dto =
                VehiculoPersistenceMapper.fromModelToDto(vehiculo);

        executeSave(dto);

        return findByPlacaOrFail(vehiculo.getPlaca());
    }

    @Override
    public VehiculoModel update(VehiculoModel vehiculo) {
        VehiculoPersistenceDto dto =
                VehiculoPersistenceMapper.fromModelToDto(vehiculo);

        executeUpdate(dto);

        return findByPlacaOrFail(vehiculo.getPlaca());
    }

    @Override
    public Optional<VehiculoModel> findByPlaca(VehiculoPlaca placa) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SQL_SELECT_BY_PLACA)) {

            statement.setString(1, placa.value());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }

                return Optional.of(
                        VehiculoPersistenceMapper.fromResultSetToModel(resultSet));
            }

        } catch (SQLException exception) {
            throw PersistenceException.becauseVehicleFindByPlacaFailed(
                    placa.value(), exception);
        }
    }

    @Override
    public List<VehiculoModel> findAll() {
        List<VehiculoModel> vehiculos = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SQL_SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                vehiculos.add(
                        VehiculoPersistenceMapper.fromResultSetToModel(resultSet));
            }

            return vehiculos;

        } catch (SQLException exception) {
            throw PersistenceException.becauseVehicleFindAllFailed(exception);
        }
    }

    @Override
    public void deleteByPlaca(VehiculoPlaca placa) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SQL_DELETE)) {

            statement.setString(1, placa.value());

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                throw VehiculoNotFoundException.becausePlateWasNotFound(
                        placa.value());
            }

        } catch (SQLException exception) {
            throw PersistenceException.becauseVehicleDeleteFailed(
                    placa.value(), exception);
        }
    }

    private void executeSave(VehiculoPersistenceDto dto) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SQL_INSERT)) {

            statement.setString(1, dto.placa());
            statement.setString(2, dto.marca());
            statement.setString(3, dto.modelo());
            statement.setString(4, dto.version());
            statement.setString(5, dto.color());
            statement.setInt(6, dto.numPuestos());
            statement.setInt(7, dto.numPuertas());
            statement.setString(8, dto.combustible());
            statement.setInt(9, dto.kilometros());
            statement.setInt(10, dto.cilindraje());
            statement.setString(11, dto.categoria());

            statement.executeUpdate();

        } catch (SQLException exception) {
            throw PersistenceException.becauseVehicleSaveFailed(
                    dto.placa(), exception);
        }
    }

    private void executeUpdate(VehiculoPersistenceDto dto) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(SQL_UPDATE)) {

            statement.setString(1, dto.marca());
            statement.setString(2, dto.modelo());
            statement.setString(3, dto.version());
            statement.setString(4, dto.color());
            statement.setInt(5, dto.numPuestos());
            statement.setInt(6, dto.numPuertas());
            statement.setString(7, dto.combustible());
            statement.setInt(8, dto.kilometros());
            statement.setInt(9, dto.cilindraje());
            statement.setString(10, dto.categoria());
            statement.setString(11, dto.placa());

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                throw VehiculoNotFoundException.becausePlateWasNotFound(
                        dto.placa());
            }

        } catch (SQLException exception) {
            throw PersistenceException.becauseVehicleUpdateFailed(
                    dto.placa(), exception);
        }
    }

    private VehiculoModel findByPlacaOrFail(VehiculoPlaca placa) {
        return findByPlaca(placa)
                .orElseThrow(() -> VehiculoNotFoundException
                        .becausePlateWasNotFound(placa.value()));
    }
}