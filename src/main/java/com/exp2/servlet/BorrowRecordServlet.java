package com.exp2.servlet;

import com.exp2.entity.BorrowRecord;
import com.exp2.service.BorrowRecordService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/borrow")
public class BorrowRecordServlet extends HttpServlet {
    private BorrowRecordService service = new BorrowRecordService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String action = req.getParameter("action");
        if (action == null || "list".equals(action)) {
            List<BorrowRecord> list = service.listAll();
            req.setAttribute("records", list);
            req.getRequestDispatcher("/list.jsp").forward(req, resp);
        } else if ("toAdd".equals(action)) {
            req.getRequestDispatcher("/add.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String bookName = req.getParameter("bookName");
        String borrower = req.getParameter("borrower");
        String borrowDateStr = req.getParameter("borrowDate");

        try {
            BorrowRecord record = new BorrowRecord();
            record.setBookName(bookName);
            record.setBorrower(borrower);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            record.setBorrowDate(sdf.parse(borrowDateStr));

            service.add(record);
            // 新增成功后重定向到列表页
            resp.sendRedirect(req.getContextPath() + "/borrow?action=list");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/add.jsp").forward(req, resp);
        }
    }
}