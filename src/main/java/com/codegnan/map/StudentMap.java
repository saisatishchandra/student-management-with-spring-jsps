package com.codegnan.map;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.codegnan.dto.StudentDto;
import com.codegnan.entity.Student;


@Mapper(componentModel="spring")
public interface StudentMap {
	
	    @Mapping(target = "fname",  source = "firstName")
	    @Mapping(target = "lname",  source = "lastName")
	    @Mapping(target = "mail",   source = "email")
	    @Mapping(target = "mobile", source = "phone")
		abstract
	    StudentDto toDto(Student student);

	    @Mapping(source = "fname",  target = "firstName")
	    @Mapping(source = "lname",  target = "lastName")
	    @Mapping(source = "mail",   target = "email")
	    @Mapping(source = "mobile", target = "phone")
	    Student toEntity(StudentDto dto);
	
	
	

}
