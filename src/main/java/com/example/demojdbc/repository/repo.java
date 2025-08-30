package com.example.demojdbc.repository;

import com.example.demojdbc.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class repo {

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Alien alien) {
        String sql="insert into alien(id ,name,tech) values (?,?,?)";
       jdbcTemplate.update(sql,alien.getId(),alien.getName(),alien.getTech());
    }

    public List<Alien> findAll() {
        String sql="select * from alien";


        //its a functional interface
        RowMapper<Alien> rowMapper = new RowMapper<Alien>() {

            public Alien mapRow(ResultSet rs, int rowNum) throws SQLException {
                Alien alien = new Alien();

                alien.setId(rs.getInt("id"));
                alien.setName(rs.getString("name"));
                alien.setTech(rs.getString("tech"));

                return alien;
            }
        };
       List<Alien>aliens= jdbcTemplate.query(sql,rowMapper);
        return new ArrayList<Alien>(aliens);
    }
}
