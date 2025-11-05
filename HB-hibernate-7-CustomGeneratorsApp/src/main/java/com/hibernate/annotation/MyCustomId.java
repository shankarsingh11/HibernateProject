package com.hibernate.annotation;


import org.hibernate.annotations.IdGeneratorType;

import com.hibernate.idgenerator.MyCustomGenerator;

/**
 * Annotation to link our custom generator with Hibernate.
 */
@IdGeneratorType(MyCustomGenerator.class)
public @interface MyCustomId {

}
