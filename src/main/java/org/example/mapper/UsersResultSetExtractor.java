package org.example.mapper;

import org.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class UsersResultSetExtractor implements ResultSetExtractor<List<User>> {

    @Autowired
    private UserRowMapper userRowMapper;
    @Autowired
    private AddressRowMapper addressRowMapper;

    @Override
    public List<User> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Integer, User> userMap = new HashMap<>();

        while(rs.next()) {
            var userId = rs.getInt("u_id");
            var user = userMap.get(userId);
            if(user == null) {
                user = userRowMapper.mapRow(rs, rs.getRow());
                if(user == null)
                    break;

                user.setAddresses(new ArrayList<>());
                userMap.put(userId, user);
            }

            if(rs.getObject("a_id") != null)
                user.getAddresses().add(addressRowMapper.mapRow(rs, rs.getRow()));
        }

        return userMap.values().stream().toList();
    }
}
