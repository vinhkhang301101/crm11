package crm11;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.config.MysqlConfig;
import crm11.entity.UserEntity;

@WebServlet(name = "loginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("login.jsp").forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//B1: Lấy tham số email, password
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		//B2: Chuẩn bị câu truy vấn
		String query = "SELECT *\n"
				+ "FROM users\n"
				+ "WHERE email = ? AND password = ?";
		
		//B3: Mở kết nối CSDL
		Connection connection = MysqlConfig.getConnection();
		
		try {
			//B4: Truyền câu query vào kết nối mở
			PreparedStatement statement = connection.prepareStatement(query);
			
			//B5: Truyền tham số vào câu query (nếu có)
			statement.setString(1, email);
			statement.setString(2, password);
			
			//B6: Thực hiện câu truy vấn
			//excuteUpdate: nếu ko phải thì sử dụng
			//excuteQuery: nếu câu truy vấn là câu SELECT thì sử dụng
			ResultSet resultSet = statement.executeQuery();
			
			//Tạo ra list user rỗng
			List<UserEntity> listUser = new ArrayList<UserEntity>();
			
			//Duyệt qua từng phần tử của resultSet để gán giá trị của câu truy vấn thành công thành mảng để đi xử lý
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setEmail(resultSet.getString("email"));
				
				listUser.add(userEntity);
			}
			
			if(listUser.size() > 0) {
				System.out.println("Đăng nhập thành công");
			} else {
				System.out.println("Đăng nhập thất bại");
			}
			
		} catch (SQLException e) {
			System.out.println("Error query " + e.getMessage());
		}
		
		req.getRequestDispatcher("login.jsp").forward(req, resp);
		
		//Design Pattern: Onion DP, Strategy DP: chia nhỏ thành những package:
		//- Controller: định nghĩa đường dẫn và tham số đường dẫn (ko xử lý logic code), validation tham số - optional
		//- Services: xử lý logic code cho controller
		//- Repository: chỉ truy vấn dữ liệu và trả ra kết quả truy vấn
	}
}
