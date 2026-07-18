package com.hasan.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hasan.entity.Bank;
import com.hasan.entity.BankFactory;

@Component
public class ConcreteBankFactory implements BankFactory {
	@Autowired private SBI sbi;
    @Autowired private HDFC hdfc;
//    @Autowired private Bank b;

    public Bank createBank(String bankType) {
        if (bankType.equalsIgnoreCase("SBI")) return sbi;
        if (bankType.equalsIgnoreCase("HDFC")) return hdfc;
        return null;
//    	if (bankType.equalsIgnoreCase("SBI")) b=new SBI();
//    	else b=new HDFC();
//    	return b;
    	
    }
}
