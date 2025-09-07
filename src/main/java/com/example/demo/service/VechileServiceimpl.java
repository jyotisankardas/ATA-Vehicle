package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.convotor.VechileMapper;
import com.example.demo.dto.Vechiledto;
import com.example.demo.entity.VehicleEntity;
import com.example.demo.repo.VechileRepo;

@Service
public class VechileServiceimpl implements VechileService {

	@Autowired
	private VechileRepo vechilerepo;

	@Autowired
	private VechileMapper vechilemapper;

	@Override
	public Vechiledto createvehile(Vechiledto vechiledto) {

		VehicleEntity save = vechilerepo.save(vechilemapper.convertToEntiy(vechiledto));
		return vechilemapper.convertToDto(save);
	}

	@Override
	public Vechiledto getVechildetails(Long bookingId) {
		 VehicleEntity orElseThrow = vechilerepo.findByBookingId(bookingId).get();
				//.orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

		return vechilemapper.convertToDto(orElseThrow);
	}

	@Override
	public String deletevechile(Long vechileid) {
		int count = 0;
		try {

			if (vechilerepo.findById(vechileid) != null) {
				vechilerepo.deleteById(vechileid);
				count++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count > 0 ? vechileid + " sucessfully deleted..." : vechileid + " not deleted...";
	}

	@Override
	public Vechiledto updateVechile(Long vechileid, Vechiledto vechiledto) {
		VehicleEntity save=null;
		if(vechilerepo.findById(vechileid) != null) {
			VehicleEntity convertToEntiy = vechilemapper.convertToEntiy(vechiledto);
			convertToEntiy.setVehicleId(convertToEntiy.getVehicleId());
			 save = vechilerepo.save(convertToEntiy);
		}
		return vechilemapper.convertToDto(save);
	}

	@Override
	public List<Vechiledto> getAllvechile() {
		List<Vechiledto> listvechile=new ArrayList<>();
		Iterable<VehicleEntity> all = vechilerepo.findAll();
		for(VehicleEntity v: all) {
			listvechile.add(vechilemapper.convertToDto(v));
		}
		return listvechile;
	}

	

}
