package com.klu.model;

import java.util.List;

<<<<<<< HEAD
import com.fasterxml.jackson.annotation.JsonIgnore;

=======
>>>>>>> 84d8747e52e5aee52d7d3133b1066ff33ab0deaf
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="Dept")
public class Department {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long did;
	private String dName;
	
	//one dept=many emp's
	@OneToMany(mappedBy ="dept",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
<<<<<<< HEAD
	@JsonIgnore
=======
>>>>>>> 84d8747e52e5aee52d7d3133b1066ff33ab0deaf
	private List<Employee> employees;
}
