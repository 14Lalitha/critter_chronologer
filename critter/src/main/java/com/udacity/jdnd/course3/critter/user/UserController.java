package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.CustomerService;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private PetService petService;

    @PostMapping("/customer")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDTO, customer);
        Customer savedCustomer = customerService.saveCustomer(customer);
        CustomerDTO savedCustomerDTO = new CustomerDTO();
        BeanUtils.copyProperties(savedCustomer, savedCustomerDTO);
        if (savedCustomer.getPets() != null) {
            List<Long> petIds = savedCustomer.getPets().stream()
                    .map(Pet::getId)
                    .collect(Collectors.toList());
            savedCustomerDTO.setPetIds(petIds);
        }
        return savedCustomerDTO;
    }
    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomers().stream().map(customer -> {
            CustomerDTO customerDTO = new CustomerDTO();
            BeanUtils.copyProperties(customer, customerDTO);
            if (customer.getPets() != null) {
                List<Long> petIds = customer.getPets().stream()
                        .map(Pet::getId)
                        .collect(Collectors.toList());
                customerDTO.setPetIds(petIds);
            }
            return customerDTO;
        }).collect(Collectors.toList());
    }
    @GetMapping("/customer/pet/{petId}")
    public CustomerDTO getOwnerByPet(@PathVariable long petId) {
        Pet pet = petService.getPetById(petId);
        if (pet != null && pet.getCustomer() != null) {
            CustomerDTO customerDTO = new CustomerDTO();
            BeanUtils.copyProperties(pet.getCustomer(), customerDTO);
            if (pet.getCustomer().getPets() != null) {
                List<Long> petIds = pet.getCustomer().getPets().stream()
                        .map(Pet::getId)
                        .collect(Collectors.toList());
                customerDTO.setPetIds(petIds);
            }
            
            return customerDTO;
        }
        return null;
    }
    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDTO, employee);
        Employee savedEmployee = employeeService.saveEmployee(employee);
        EmployeeDTO savedEmployeeDTO = new EmployeeDTO();
        BeanUtils.copyProperties(savedEmployee, savedEmployeeDTO);
        return savedEmployeeDTO;
    }
    @PostMapping("/employee/{employeeId}")
    public void setAvailability(@RequestBody Set<DayOfWeek> daysAvailable, @PathVariable long employeeId) {
        employeeService.setAvailability(daysAvailable, employeeId);
    }
    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable long employeeId) {
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee != null) {
            EmployeeDTO employeeDTO = new EmployeeDTO();
            BeanUtils.copyProperties(employee, employeeDTO);
            return employeeDTO;
        }
        return null;
    }
    @PostMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(@RequestBody EmployeeRequestDTO employeeDTO) {
        List<Employee> employees = employeeService.findEmployeesForService(employeeDTO.getSkills(), employeeDTO.getDate().getDayOfWeek());
        return employees.stream().map(employee -> {
            EmployeeDTO dto = new EmployeeDTO();
            BeanUtils.copyProperties(employee, dto);
            return dto;
        }).collect(Collectors.toList());
    }
}