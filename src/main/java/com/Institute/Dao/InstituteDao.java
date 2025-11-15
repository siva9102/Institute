package com.Institute.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Repository.InstituteRepository;


@Repository
public class InstituteDao {
	@Autowired
	InstituteRepository ir;
	public String PostAll(List<InstituteEntity> a) {
		ir.saveAll(a);
		return "saved successfully";
	}
	
public InstituteEntity get(Integer a) {
		
		
		InstituteEntity x = ir.findById(a).orElse(null);
		return x;
	}	
	
public String get1(Integer a) {
	
	
	 ir.deleteById(a);;
	return "deleted successfully";
}
public String get123(@RequestBody InstituteEntity m,@PathVariable Integer a) {
	InstituteEntity x = ir.findById(a).get();
	x.setName(m.getName());
	x.setLoaction(m.getLoaction());
	x.setDep(m.getDep());
	
	 ir.save(x);
	return "updates successfully";
}
public String get124(@RequestBody InstituteEntity m,@PathVariable Integer a) {
	InstituteEntity x = ir.findById(a).get();
	x.setDep(m.getDep());
	ir.save(x);
	return "updates successfully";
}	

}
