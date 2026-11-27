package org.bits.services;

import java.util.List;

import org.bits.repositories.EmpSalesInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpSalesInfoService
{
	@Autowired
	private EmpSalesInfoRepository empSalesInfoRepository;
	
	public String findTotalSalesByAllEmployees()
	{
		return empSalesInfoRepository.findTotalSalesByAllEmployees();
	}
	
	public List<Object[]> findTotalSalesByEachEmployee()
	{
		return empSalesInfoRepository.findTotalSalesByEachEmployee();
	}
}
