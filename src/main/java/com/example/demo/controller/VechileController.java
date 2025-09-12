package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Vechiledto;
import com.example.demo.service.VechileService;

/**
 * @author jyotisda
 * 
 */
@RestController
@RequestMapping("/vechile")
public class VechileController {
	
	@Autowired
	private VechileService vechileservice;
	
	
	/**
	 * @author jyotisda
	 * @apiNote : Add Vehicle
	 */
	
	@PostMapping("/create")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<Vechiledto> createvechile(@RequestBody Vechiledto vechiledto){
		Vechiledto createvehile = vechileservice.createvehile(vechiledto);
		
		return new ResponseEntity<Vechiledto>(createvehile,HttpStatus.CREATED);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote : delete Vehicle byid
	 */
	/**
	 * 
	 * @param vechileid
	 * @return 
	 */
	
	@DeleteMapping("/delete/{vid}")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<String> deletevechile(@PathVariable("vid")Long vechileid){
		String deletevechile = vechileservice.deletevechile(vechileid);
		return new ResponseEntity<String>(deletevechile,HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote : View All Vehicle
	 */
	
	@GetMapping("/getAll")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<List<Vechiledto>> getAllvechile(){
		List<Vechiledto> allvechile = vechileservice.getAllvechile();
		
		return new ResponseEntity<List<Vechiledto>>(allvechile,HttpStatus.OK);
	}
	/**
	 * @author jyotisda
	 * @apiNote : View  Vehicle by id
	 */
	
	@GetMapping("/getvechile/{bookingid}")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<Vechiledto> getvechile(@PathVariable("bookingid")Long bookingId){
		Vechiledto vechildetails = vechileservice.getVechildetails(bookingId);
		
		return new ResponseEntity<Vechiledto>(vechildetails,HttpStatus.OK);
	}
	
	
	/**
	 * @author jyotisda
	 * @apiNote : Modify Vehicle
	 */
	@PutMapping("/update")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<Vechiledto>updateVechile(@RequestParam("id") Long vechileid,@RequestBody Vechiledto vechiledto){
	Vechiledto updateVechile = vechileservice.updateVechile(vechileid,vechiledto);
		return new ResponseEntity<Vechiledto>(updateVechile,HttpStatus.OK);
	}
	

}
