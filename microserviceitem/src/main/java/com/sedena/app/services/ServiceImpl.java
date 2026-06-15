package com.sedena.app.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.sedena.app.daos.IMicroserviceDAO;
import com.sedena.app.entities.Item;

@Service
public class ServiceImpl implements IService {
	public ServiceImpl(IMicroserviceDAO dao) {
		this.dao=dao;
	}
	private IMicroserviceDAO dao;
	
	@Override
	public boolean insert(Item i) {
		if(i.getId()==0) {
			Item result=dao.save(i);
			return result!=null;
		}
		return false;
	}

	@Override
	public Item selectByName(String name) {
		return dao.searchByName(name).orElseThrow();
	}
	

	@Override
	public boolean updateById(Item i) {
		if(dao.existsById(i.getId())) {
			dao.save(i);
			return true;
		}
		throw new NoSuchElementException("El item "+i.getId()+" no existe");
	}

	@Override
	public List<Item> selectAll() {
		return (List<Item>)dao.findAll();
	}

	@Override
	public boolean deleteById(long id) {
		if(dao.existsById(id)) {
			dao.deleteById(id);
			return true;
		}
		throw new NoSuchElementException("El item "+id+" no existe");
	}
	
	@Override
	public Item findById(long id) {
	    return dao.findById(id).orElseThrow();
	}
}
