package persistencia;

import persistencia.dao.BusDao;
import persistencia.dao.CiudadDao;
import persistencia.dao.UsuarioDao;
import persistencia.dao.ViajeDao;
import persistencia.dao.mysql.BusDaoImpl;
import persistencia.dao.mysql.CiudadDaoImpl;
import persistencia.dao.mysql.DashboardDaoImpl;
import persistencia.dao.mysql.UsuarioDaoImpl;
import persistencia.dao.mysql.ViajeDaoImpl;

public class MysqlDaoFactory extends DAOFactory{

	@Override
	public CiudadDao getCiudadDao() {
		return new CiudadDaoImpl();
	}
	
	@Override
	public ViajeDao getViajeDao() {
		return new ViajeDaoImpl();
	}
	
	@Override
	public UsuarioDao getUsuarioDao() {
		// TODO Auto-generated method stub
		return new UsuarioDaoImpl();
	}
	
	@Override
	public persistencia.dao.DashboardDao getDashboardDao() {
	    return new DashboardDaoImpl();
	}
	
	@Override
    public BusDao getBusDao() {
        return new BusDaoImpl();
    }

}
