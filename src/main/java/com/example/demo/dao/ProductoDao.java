package com.example.demo.dao;

import com.example.demo.entity.Producto;
import java.util.List;

public interface ProductoDao {
 
	Producto create(Producto p);
    Producto update(Producto p);
    void delete(Long id);
    Producto read(Long id);
    List<Producto> readAll();
    
    
}