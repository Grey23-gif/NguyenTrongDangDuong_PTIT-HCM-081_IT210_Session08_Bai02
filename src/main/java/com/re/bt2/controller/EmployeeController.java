package com.re.bt2.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult, // Đưa lên ngay sau đối tượng được validate
            Model model) {

        if (bindingResult.hasErrors()) {
            // Khi có lỗi, Spring sẽ giữ lại dữ liệu đã nhập trong 'employee'
            // và trả về view để hiển thị thông báo lỗi.
            return "employee-form";
        }

        // Gọi Service lưu vào DB...
        return "redirect:/hr/success";
    }
}

// BindingResult bắt buộc phải nằm ngay sau đối tượng được validate (đối tượng có @Valid)