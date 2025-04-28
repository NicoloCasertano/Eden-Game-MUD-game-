package org.generation.italy.jdbc;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OurJdbcTemplate {
    private Connection con;

    public OurJdbcTemplate(Connection con) {
        this.con = con;
    }
    public <T> List<T> query(String sql,RowMapper<T> mapper, Object... params) throws DataException {
        List<T> result = new ArrayList<>();
        try(PreparedStatement ps = con.prepareStatement(sql)) {
            setParameters(ps, params);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    T entity = mapper.mapRow(rs);
                    result.add(entity);
                }
                return result;
            }
        } catch(SQLException e) {
            throw new DataException(e.getMessage(), e);
        }
    }

    public int update(String sql, Object... params) throws DataException {
        return 0;
    }

    private void setParamenters(PreparedStatement ps, Object[] params) {
    }

    private void setParameters(PreparedStatement ps, Object... params) throws SQLException {
        for(int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}
