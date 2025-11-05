package com.hibernate.idgenerator;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class MyGenerator implements IdentifierGenerator {

	private static final long serialVersionUID = 1L;

	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) {
		
       String date = new SimpleDateFormat("xxxx-mm-dd").format(new Date());
       
       int num = new Random().nextInt(1000);
       String prefix1 = "SH ";
       String prefix2 = "HB";
       
		return prefix1 + date + prefix2 + "-" + num;
	}

}
