package com.hibernate.idgenerator;

import java.util.EnumSet;

import org.hibernate.dialect.Dialect;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.EventType;
import org.hibernate.generator.OnExecutionGenerator;

/*
 * Hibernate 7 custom ID generator (type-safe using @IdGeneratorType).
 * This generates IDs like EMP-101, EMP-102, ...
 */

public class MyCustomGenerator implements OnExecutionGenerator {

	private static final long serialVersionUID = 1L;
	private static long counter = 100; // start from EMP-100

	@Override
	public EnumSet<EventType> getEventTypes() {

		return EnumSet.of(EventType.INSERT);// We only care about INSERT operations

	}

	public String generate(SharedSessionContractImplementor session, Object owner, Object currentValue,
			EventType eventType) {

		// Generate custom ID (EMP + incremental number)
		synchronized (MyCustomGenerator.class) {
			counter++;
			return "EMP-" + counter;
		}
	}

	@Override
	public boolean referenceColumnsInSql(Dialect dialect) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean writePropertyValue() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String[] getReferencedColumnValues(Dialect dialect) {
		// TODO Auto-generated method stub
		return null;
	}

}
