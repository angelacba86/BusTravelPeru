package persistencia.dao;
import java.util.List;
import dto.Bus;

public interface BusDao {
    public List<Bus> listar();
    public void crear(Bus b);
    public void actualizar(Bus b);
    public void eliminar(int id);
    public Bus buscar(int id);
}