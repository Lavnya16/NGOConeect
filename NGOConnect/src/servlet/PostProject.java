package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PostProject extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public PostProject() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DbConnection.connect();

            // Get and validate parameters
            String ngoidStr = request.getParameter("ngoid");
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String goalAmountStr = request.getParameter("goalAmount");
            String startDate = request.getParameter("startDate");

            // If any required parameter is missing
            if (ngoidStr == null || title == null || description == null ||
                goalAmountStr == null || startDate == null ||
                ngoidStr.isEmpty() || title.isEmpty() || description.isEmpty() ||
                goalAmountStr.isEmpty() || startDate.isEmpty()) {
                response.sendRedirect("error.html");
                return;
            }

            int ngoid = Integer.parseInt(ngoidStr);
            double goalAmount = Double.parseDouble(goalAmountStr);

            // SQL insert (assuming 'id' is auto-increment)
            String sql = "INSERT INTO projects (ngoid, title, description, goalAmount, startDate) VALUES (?, ?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, ngoid);
            pstmt.setString(2, title);
            pstmt.setString(3, description);
            pstmt.setDouble(4, goalAmount);
            pstmt.setString(5, startDate);

            int i = pstmt.executeUpdate();
            if (i > 0) {
                response.sendRedirect("viewProject.jsp");
            } else {
                response.sendRedirect("error.html");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.html");
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}
