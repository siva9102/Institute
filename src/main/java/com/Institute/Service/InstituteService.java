package com.Institute.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Institute.Dao.InstituteDao;
import com.Institute.Entity.InstituteEntity;


@Service
public class InstituteService {
	@Autowired
	InstituteDao idd;
	public String PostAll(List <InstituteEntity> a) {
		
		return idd.PostAll(a);
	}
	
	public InstituteEntity get(Integer a) {
		return  idd.get(a);
		
	}

	public String get1(Integer a) {
		return  idd.get1(a);
		
	}
	public String get123(InstituteEntity m,Integer a) {
		return  idd.get123(m,a);
		
	}
	public String get124(InstituteEntity m,Integer a) {
		return  idd.get124(m,a);
		
	}

}
