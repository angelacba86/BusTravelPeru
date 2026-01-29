package persistencia.db;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMysql {

	public static Connection getConnection() {

		Connection connection = null;
		try {
			String url = "jdbc:mysql://localhost:3306/bd_bustravel_peru?useSSL=false&serverTimezone=UTC-5&allowPublicKeyRetrieval=true";
			String user = "angelaAdmin";
			String password = "Admin123456";

			Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();
			connection = DriverManager.getConnection(url, user, password);
			System.out.println("Conexion exitosa a DB_BUSTRAVEL_PERU");

		} catch (Exception e) {
			System.out.println("ERROR conexión: " + e.getMessage());
		}

		return connection;

	}

	public static void close(CallableStatement statement) {

		if (statement != null) {
			try {
				statement.close();
			} catch (SQLException e) {
				e.printStackTrace(System.err);
			} finally {

			}
		}

	}

	public static void close(Connection connection) {
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace(System.err);
			}
		}

	}
//para poder usar close(statement)
	public static void close(java.sql.Statement statement) {
		try {
			if (statement != null) {
				statement.close();
			}
		} catch (java.sql.SQLException e) {
			e.printStackTrace();
		}
	}
	//para poder usar close(resultSet)
	public static void close(java.sql.ResultSet resultSet) {
		try {
			if (resultSet != null) {
				resultSet.close();
			}
		} catch (java.sql.SQLException e) {
			e.printStackTrace();
		}
	}
}