package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import com.udacity.jdnd.course3.critter.service.PetService;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;
    private final PetService petService;
    private final EmployeeService employeeService;

    @Autowired
    public ScheduleController(ScheduleService scheduleService,
                              PetService petService,
                              EmployeeService employeeService) {
        this.scheduleService = scheduleService;
        this.petService = petService;
        this.employeeService = employeeService;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleDTO) {

        Schedule scheduleEntity = new Schedule();
        BeanUtils.copyProperties(scheduleDTO, scheduleEntity);

        if (scheduleDTO.getPetIds() != null) {
            scheduleEntity.setPets(
                    new HashSet<>(
                            scheduleDTO.getPetIds()
                                    .stream()
                                    .map(petService::getPetById)
                                    .collect(Collectors.toList())
                    )
            );
        }

        if (scheduleDTO.getEmployeeIds() != null) {
            scheduleEntity.setEmployees(
                    new HashSet<>(
                            scheduleDTO.getEmployeeIds()
                                    .stream()
                                    .map(employeeService::getEmployeeById)
                                    .collect(Collectors.toList())
                    )
            );
        }

        Schedule saved = scheduleService.saveSchedule(scheduleEntity);
        return convertToDTO(saved);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {

        return scheduleService.getAllSchedules()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {

        return scheduleService.getScheduleForPet(petId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {

        return scheduleService.getScheduleForEmployee(employeeId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {

        return scheduleService.getScheduleForCustomer(customerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ScheduleDTO convertToDTO(Schedule schedule) {

        ScheduleDTO dto = new ScheduleDTO();
        BeanUtils.copyProperties(schedule, dto);

        if (schedule.getPets() != null) {
            dto.setPetIds(
                    schedule.getPets()
                            .stream()
                            .map(Pet::getId)
                            .collect(Collectors.toList())
            );
        }

        if (schedule.getEmployees() != null) {
            dto.setEmployeeIds(
                    schedule.getEmployees()
                            .stream()
                            .map(Employee::getId)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}
