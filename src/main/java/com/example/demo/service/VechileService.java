package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Vechiledto;

public interface VechileService {
	
	public Vechiledto createvehile(Vechiledto vechiledto);
	
	public Vechiledto getVechildetails(Long bookingId);
	
	public String deletevechile(Long vechileid);
	
	public Vechiledto updateVechile(Long vechileid,Vechiledto vechiledto);
	
	public List<Vechiledto> getAllvechile();

}
