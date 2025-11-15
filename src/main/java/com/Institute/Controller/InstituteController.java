package com.Institute.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Service.InstituteService;


@RestController
@RequestMapping(value="/inst/api")
public class InstituteController {
	@Autowired
	InstituteService is;
	@PostMapping(value="/PostValue")
	public String PostAll(@RequestBody List<InstituteEntity> a) {
		
		return is.PostAll(a);
	}
	
	@GetMapping(value = "/getvalue/{a}")
	public InstituteEntity get(@PathVariable Integer a) {

		return is.get(a);
	}

	@PutMapping(value = "/putvalue/{s}")
	public String get123(@RequestBody InstituteEntity m,@PathVariable Integer s) {
		return is.get123(m,s);
	}
	
	@DeleteMapping(value = "/deletevalue/{a}")
	public String get1(@PathVariable Integer a) {
		return is.get1(a);
	}
	
	@PatchMapping(value = "/patchvalue/{s}")
	public String get124(@RequestBody InstituteEntity m,@PathVariable Integer s) {
		return is.get124(m,s);
	}

}
