package dev.petersarazin.pc_hardware_catalog_service.repository;

import dev.petersarazin.pc_hardware_catalog_service.model.Motherboard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MotherboardRepositoryImpl implements MotherboardRepository {

    private final JdbcClient jdbcClient;

    @Autowired
    MotherboardRepositoryImpl( JdbcClient jdbcClient ) { this.jdbcClient = jdbcClient; }

    @Override
    public List<Motherboard> selectAll() {
        String sql = "select * from motherboard";

        return jdbcClient.sql(sql)
                .query(Motherboard.class)
                .list();
    }

    @Override
    public Optional<Motherboard> findById(int motherboardId) {
        return jdbcClient.sql("select * from motherboard where motherboard_id = :motherboardId")
                .param( "motherboardId", motherboardId)
                .query(Motherboard.class)
                .optional();
    }

}
