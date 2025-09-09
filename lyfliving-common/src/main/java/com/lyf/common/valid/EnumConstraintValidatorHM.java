//package com.lyf.common.valid;
//
//import javax.validation.ConstraintValidator;
//import javax.validation.ConstraintValidatorContext;
//import java.util.HashSet;
//import java.util.Set;
//
//public class EnumConstraintValidatorHM implements ConstraintValidator<EnumValidate,Integer> {
//    String regexp = "";
//    @Override
//    public void initialize(EnumValidate constraintAnnotation) {
//        regexp = constraintAnnotation.regexp();
//    }
//
//    @Override
//    public boolean isValid(Integer value, ConstraintValidatorContext context) {
//        System.out.println("表单传入的value-"+value);
//        return value.toString().matches(regexp);
//    }
//}
