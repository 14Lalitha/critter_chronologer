package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public Schedule saveSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public List<Schedule> getScheduleForEmployee(Long employeeId) {

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule ->
                        schedule.getEmployees()
                                .stream()
                                .anyMatch(emp -> emp.getId().equals(employeeId))
                )
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForPet(Long petId) {

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule ->
                        schedule.getPets()
                                .stream()
                                .anyMatch(pet -> pet.getId().equals(petId))
                )
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForCustomer(Long customerId) {

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule ->
                        schedule.getPets()
                                .stream()
                                .anyMatch(pet ->
                                        pet.getCustomer() != null &&
                                                pet.getCustomer().getId().equals(customerId)
                                )
                )
                .collect(Collectors.toList());
    }
}
