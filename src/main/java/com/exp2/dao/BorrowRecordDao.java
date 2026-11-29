package com.exp2.dao;

import com.exp2.entity.BorrowRecord;
import com.exp2.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class BorrowRecordDao {

    /**
     * 查询所有借阅记录（保留原方法，内部委托给分页查询，避免全表加载）。
     */
    public List<BorrowRecord> findAll() {
        return findPage(1, 100);
    }

    /**
     * 分页查询借阅记录，按 id 倒序。
     *
     * @param page     页码，从 1 开始
     * @param pageSize 每页条数
     */
    public List<BorrowRecord> findPage(int page, int pageSize) {
        if (page < 1) {
            page = 1;
        }
        if (pageSize < 1 || pageSize > 500) {
            pageSize = 20;
        }
        // 用 long 计算偏移量，避免 page 极大时 (page - 1) * pageSize 发生 int 溢出变成负数
        long offset = (long) (page - 1) * pageSize;

        List<BorrowRecord> list = new ArrayList<>();
        String sql = "SELECT id, book_name, borrower, borrow_date, create_time "
                + "FROM borrow_record ORDER BY id DESC LIMIT ? OFFSET ?";

        // try-with-resources：Connection / PreparedStatement / ResultSet 自动关闭，无资源泄漏
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setLong(2, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("查询借阅记录失败", e);
        }
        return list;
    }

    /**
     * 统计总记录数（配合分页使用）。
     */
    public long count() {
        String sql = "SELECT COUNT(*) FROM borrow_record";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getLong(1) : 0L;
        } catch (SQLException e) {
            throw new RuntimeException("统计借阅记录失败", e);
        }
    }

    /**
     * 新增一条借阅记录。
     */
    public void insert(BorrowRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("借阅记录不能为空");
        }
        String sql = "INSERT INTO borrow_record (book_name, borrower, borrow_date) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // PreparedStatement 占位符，防止 SQL 注入
            ps.setString(1, record.getBookName());
            ps.setString(2, record.getBorrower());

            if (record.getBorrowDate() != null) {
                ps.setTimestamp(3, new Timestamp(record.getBorrowDate().getTime()));
            } else {
                ps.setNull(3, Types.TIMESTAMP);
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("新增借阅记录失败", e);
        }
    }
     // 采纳Cline建议优化
    /**
     * 将结果集当前行映射为实体，避免重复代码。
     */
    private BorrowRecord mapRow(ResultSet rs) throws SQLException {
        BorrowRecord r = new BorrowRecord();
        // 用 getObject 读取，列值为 NULL 时返回 null，避免 getLong 自动拆箱成 0 造成数据失真
        r.setId(rs.getObject("id", Long.class));
        r.setBookName(rs.getString("book_name"));
        r.setBorrower(rs.getString("borrower"));
        r.setBorrowDate(rs.getTimestamp("borrow_date"));
        r.setCreateTime(rs.getTimestamp("create_time"));
        return r;// 查询所有记录，使用分页机制防止内存溢出
    }
}
