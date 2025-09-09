package com.lyf.common.valid;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import javax.validation.ConstraintViolation;
import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Set;

public class EnumConstraintValidator implements ConstraintValidator<EnumValidate,Integer> {
    private Set<Integer> set = new HashSet<Integer>();
    @Override
    public void initialize(EnumValidate constraintAnnotation) {
        int[] values = constraintAnnotation.values();
        for (int value : values) {
            set.add(value);
//            System.out.println("注解指定的value="+value);
        }
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
//        System.out.println("表单传入的value-"+value);
        return set.contains(value);
    }
}
