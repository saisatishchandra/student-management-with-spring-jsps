package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.StudentDto;
import com.codegnan.exception.StudentNotFoundException;


public interface StudentService {
	 	
		StudentDto save(StudentDto studentDto);
	    
	    StudentDto findById(Long id)throws StudentNotFoundException;
   
	    void deleteById(Long id)throws StudentNotFoundException;
	    
	    List<StudentDto> findAllStudents();
	    
	    StudentDto update(Long id, StudentDto student)throws StudentNotFoundException;

}
