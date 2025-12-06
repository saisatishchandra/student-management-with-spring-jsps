package com.codegnan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.codegnan.dto.StudentDto;
import com.codegnan.entity.Student;
import com.codegnan.exception.StudentNotFoundException;
import com.codegnan.map.StudentMap;
import com.codegnan.repo.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService{
	
	private final StudentMap sm;
	
	private final StudentRepo sr;

	public StudentServiceImpl(StudentMap sm, StudentRepo sr) {
		super();
		this.sm = sm;
		this.sr = sr;
	}

	@Override
	public StudentDto save(StudentDto studentDto) {
		Student s=sm.toEntity(studentDto);
		sr.save(s);
		return sm.toDto(s);
	}

	@Override
	public StudentDto findById(Long id) throws StudentNotFoundException{
		Student s = sr.findById(id)
		        .orElseThrow(() -> new StudentNotFoundException("No Student Found with ID: " + id));

		return sm.toDto(s);
		
	}

	@Override
	public void deleteById(Long id) throws StudentNotFoundException {
		StudentDto s=findById(id);
		sr.deleteById(id);
		
		
	}

	@Override
	public List<StudentDto> findAllStudents() {
		List<StudentDto> list = sr.findAll()
		        .stream()
		        .map(sm::toDto)
		        .collect(Collectors.toList());
		for(StudentDto s:list) {
			System.out.println(s.toString());
		}
		return list;
	}

	@Override
	public StudentDto update(Long id, StudentDto dto) throws StudentNotFoundException {
		 Student existing = sr.findById(id)
		            .orElseThrow(() -> new StudentNotFoundException("No Student Found"));

		    existing.setFirstName(dto.getFname());
		    existing.setLastName(dto.getLname());
		    existing.setEmail(dto.getMail());
		    existing.setPhone(dto.getMobile());

		    Student updated = sr.save(existing);

		    return sm.toDto(updated);
	}



	
}
