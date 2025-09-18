package com.example.mysqljava;

import com.example.mysqljava.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // ✅ Read all
    @GetMapping("/read")
    public List<Employee> getParth() {
        return employeeRepository.findAll();
    }

    // ✅ Read by ID
    @GetMapping("/read/{id}")
    public Employee getParthById(@PathVariable Integer id) {
        return employeeRepository.findById(id).orElse(null);
    }

    // ✅ Add new
    @PostMapping("/add")
    public Employee addParth(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // ✅ Edit existing
    @PutMapping("/edit/{id}")
    public Employee editParth(@PathVariable Integer id, @RequestBody Employee updatedEmployee) {
        return employeeRepository.findById(id).map(employee -> {
            employee.setName(updatedEmployee.getName());
            employee.setDept(updatedEmployee.getDept());
            employee.setSalary(updatedEmployee.getSalary());
            return employeeRepository.save(employee);
        }).orElse(null);
    }

    // ✅ Delete
    @DeleteMapping("/delete/{id}")
    public String deleteParth(@PathVariable Integer id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return "Deleted employee with ID: " + id;
        } else {
            return "Employee not found with ID: " + id;
        }
    }
}
