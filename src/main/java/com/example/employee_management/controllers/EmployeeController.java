package com.example.employee_management.controllers;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repo;
    private final com.example.employee_management.repository.DepartmentRepository departmentRepo;

    public EmployeeController(EmployeeRepository repo,
            com.example.employee_management.repository.DepartmentRepository departmentRepo) {
        this.repo = repo;
        this.departmentRepo = departmentRepo;
    }

    // LIST view
    @GetMapping
    public String list(@RequestParam(required = false) String search, Model model) {
        java.util.List<Employee> employees;
        if (search != null && !search.trim().isEmpty()) {
            employees = repo.findByNameContainingOrEmailContaining(search, search);
        } else {
            employees = repo.findAll();
        }
        model.addAttribute("employees", employees);
        return "employee/index";
    }

    // SHOW create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentRepo.findAll());
        return "employee/form";
    }

    // HANDLE create
    @PostMapping
    public String create(@Valid @ModelAttribute("employee") Employee employee,
            BindingResult br,
            RedirectAttributes ra,
            Model model) {
        if (br.hasErrors()) {
            model.addAttribute("departments", departmentRepo.findAll());
            return "employee/form";
        }
        repo.save(employee);
        ra.addFlashAttribute("success", "Employee created");
        log.info("Employee created: {}", employee);
        return "redirect:/employees";
    }

    // SHOW edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Employee> e = repo.findById(id);
        if (e.isEmpty()) {
            ra.addFlashAttribute("error", "Employee not found");
            return "redirect:/employees";
        }
        model.addAttribute("employee", e.get());
        model.addAttribute("departments", departmentRepo.findAll());
        return "employee/form";
    }

    // HANDLE update (reuse same form)
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult br,
            RedirectAttributes ra,
            Model model) {
        if (br.hasErrors()) {
            model.addAttribute("departments", departmentRepo.findAll());
            return "employee/form";
        }
        employee.setId(id); // ensure id set
        repo.save(employee);
        ra.addFlashAttribute("success", "Employee updated");
        log.info("Employee updated: {}", employee);
        return "redirect:/employees";
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        repo.deleteById(id);
        ra.addFlashAttribute("success", "Employee deleted");
        log.info("Employee deleted: {}", id);
        return "redirect:/employees";
    }
}
