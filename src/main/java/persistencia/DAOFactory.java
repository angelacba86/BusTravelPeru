package persistencia;

import persistencia.dao.BusDao;
import persistencia.dao.CiudadDao;
import persistencia.dao.DashboardDao;
import persistencia.dao.UsuarioDao;
import persistencia.dao.ViajeDao;

public abstract class DAOFactory {

	public static final int DB_MYSQL = 1;


	public static DAOFactory getDaoFactory(int tipo) {

		switch (tipo) {
		case DB_MYSQL:
			return new MysqlDaoFactory();

		default:
			return null;
		}
	}
	
	public abstract CiudadDao getCiudadDao();
	
	public abstract ViajeDao getViajeDao();
	
	public abstract UsuarioDao getUsuarioDao();
	
	public abstract DashboardDao getDashboardDao();
	
	public abstract BusDao getBusDao();
}
