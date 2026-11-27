package com.exp2.service;

import com.exp2.dao.BorrowRecordDao;
import com.exp2.entity.BorrowRecord;

import java.util.Date;
import java.util.List;

public class BorrowRecordService {
    private BorrowRecordDao dao = new BorrowRecordDao();

    public List<BorrowRecord> listAll() {
        return dao.findAll();
    }

    public void add(BorrowRecord record) {
        // 业务校验
        if (record.getBookName() == null || record.getBookName().trim().isEmpty()) {
            throw new IllegalArgumentException("书名不能为空");
        }
        if (record.getBorrower() == null || record.getBorrower().trim().isEmpty()) {
            throw new IllegalArgumentException("借阅人不能为空");
        }
        if (record.getBorrowDate() != null && record.getBorrowDate().after(new Date())) {
            throw new IllegalArgumentException("借阅时间不能晚于当前时间");
        }
        dao.insert(record);
    }
}