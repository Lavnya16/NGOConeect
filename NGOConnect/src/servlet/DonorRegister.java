package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DonorRegister
 */
public class DonorRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DonorRegister() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection con = DbConnection.connect();
		int id = 0;
		String name= request.getParameter("name");
		String contact= request.getParameter("contact");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		try {
			
			PreparedStatement pstmt = con.prepareStatement("insert into donor values(?,?,?,?,?)");
			
			pstmt.setInt(1, id);
			pstmt.setString(2, name);
			pstmt.setString(3, contact);
			pstmt.setString(4, email);
			pstmt.setString(5, password);
			
			int i = pstmt.executeUpdate();
			if(i>0){
				response.sendRedirect("donorLogin.html");
			}
			else{
				response.sendRedirect("error.html");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		doGet(request, response);
	}

}
