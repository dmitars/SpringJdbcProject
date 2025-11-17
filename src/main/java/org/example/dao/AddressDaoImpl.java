package org.example.dao;

import org.example.mapper.AddressRowMapper;
import org.example.model.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class AddressDaoImpl implements AddressDao{

    @Autowired
    private AddressRowMapper addressRowMapper;

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AddressDaoImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public void create(Address address) {
        jdbcTemplate.update("insert into addresses(user_id, street, city, postal_code) values(?,?,?,?)",
                address.getUserId(), address.getStreet(), address.getCity(), address.getPostalCode());

    }

    @Override
    public List<Address> findAll() {
        return jdbcTemplate.query("select a.id as a_id, a.user_id as a_user_id, a.city as a_city," +
                " a.street as a_street, a.postal_code as a_postal_code from addresses a", addressRowMapper);
    }

    @Override
    public List<Address> findAllByUserId(int id) {
        return jdbcTemplate.query("select a.id as a_id, a.user_id as a_user_id, a.city as a_city," +
                " a.street as a_street, a.postal_code as a_postal_code from addresses a where user_id = ?", addressRowMapper, id);
    }
}
