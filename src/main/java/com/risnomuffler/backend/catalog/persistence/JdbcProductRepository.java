package com.risnomuffler.backend.catalog.persistence;

import com.risnomuffler.backend.catalog.domain.Product;
import com.risnomuffler.backend.catalog.domain.ProductRepository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
class JdbcProductRepository implements ProductRepository {
    private static final String SELECT = "SELECT id, name, type, price, stock FROM products";
    private static final RowMapper<Product> MAPPER = (rs, row) -> new Product(
            rs.getInt("id"), rs.getString("name"), rs.getString("type"),
            rs.getBigDecimal("price"), rs.getInt("stock"));

    private final JdbcTemplate jdbc;

    JdbcProductRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Product> search(String keyword, String type) {
        StringBuilder sql = new StringBuilder(SELECT).append(" WHERE 1=1");
        List<Object> args = new ArrayList<>();
        if (keyword != null && !keyword.isBlank()) {
            sql.append(" AND name LIKE ?");
            args.add("%" + keyword.trim() + "%");
        }
        if (type != null && !type.isBlank()) {
            sql.append(" AND type = ?");
            args.add(type.trim());
        }
        sql.append(" ORDER BY id");
        return jdbc.query(sql.toString(), MAPPER, args.toArray());
    }

    @Override
    public Optional<Product> findById(int id) {
        return jdbc.query(SELECT + " WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public Product insert(Product p) {
        GeneratedKeyHolder key = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO products (name, type, price, stock) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.name());
            ps.setString(2, p.type());
            ps.setBigDecimal(3, p.price());
            ps.setInt(4, p.stock());
            return ps;
        }, key);
        return new Product(key.getKey().intValue(), p.name(), p.type(), p.price(), p.stock());
    }

    @Override
    public void update(Product p) {
        jdbc.update("UPDATE products SET name = ?, type = ?, price = ?, stock = ? WHERE id = ?",
                p.name(), p.type(), p.price(), p.stock(), p.id());
    }

    @Override
    public boolean delete(int id) {
        return jdbc.update("DELETE FROM products WHERE id = ?", id) > 0;
    }
}
