package com.sedena.app.services;

import java.util.List;

import com.sedena.app.entities.Item;

public interface IService {
	boolean insert(Item i);
	Item selectByName(String name);
	boolean updateById(Item i);
	List<Item> selectAll();
	boolean deleteById(long id);
	Item findById(long id);
}
