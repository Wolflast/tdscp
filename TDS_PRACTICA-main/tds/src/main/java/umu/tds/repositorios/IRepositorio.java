package umu.tds.repositorios;

import java.util.List;
import java.util.Optional;

public interface IRepositorio<T, ID> {
	
    void add(T entidad);
    void update(T entidad);
    void remove(ID id);
    Optional<T> get(ID id);
    List<T> getAll();
    void cargar();
}