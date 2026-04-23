package com.example.controller;

import com.example.model.Course;
import com.example.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/list")
    public String listCourses(
            @RequestParam(value = "level", required = false, defaultValue = "ALL") String level,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
            Model model) {

        List<Course> courses = courseService.filterCourses(level, maxPrice);

        model.addAttribute("courses", courses);
        model.addAttribute("selectedLevel", level);
        model.addAttribute("selectedMaxPrice", maxPrice);
        model.addAttribute("levels", new String[]{"Beginner", "Intermediate", "Advanced"});

        return "course/list";
    }

    @GetMapping("/detail/{code}")
    public String detailCourse(
            @PathVariable("code") String code,
            Model model,
            RedirectAttributes redirectAttributes) {

        Course course = courseService.getCourseByCode(code);

        if (course == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Khóa học không tồn tại!");
            return "redirect:/course/list";
        }

        model.addAttribute("course", course);
        return "course/detail";
    }

    @GetMapping("/edit/{code}")
    public String editForm(
            @PathVariable("code") String code,
            Model model,
            RedirectAttributes redirectAttributes) {

        Course course = courseService.getCourseByCode(code);

        if (course == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Khóa học không tồn tại!");
            return "redirect:/course/list";
        }

        model.addAttribute("course", course);
        return "course/edit";
    }

    @PostMapping("/edit/{code}")
    public String updateCourse(
            @PathVariable("code") String code,
            @ModelAttribute("course") Course course,
            RedirectAttributes redirectAttributes) {

        Course existingCourse = courseService.getCourseByCode(code);

        if (existingCourse == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Khóa học không tồn tại!");
            return "redirect:/course/list";
        }

        // Chỉ cập nhật giá (price) theo yêu cầu
        existingCourse.setPrice(course.getPrice());

        courseService.updateCourse(existingCourse);

        redirectAttributes.addFlashAttribute("successMessage",
            "Khóa học '" + existingCourse.getName() + "' đã được cập nhật thành công!");

        return "redirect:/course/list";
    }

    @PostMapping("/delete/{code}")
    public String deleteCourse(
            @PathVariable("code") String code,
            RedirectAttributes redirectAttributes) {

        Course course = courseService.getCourseByCode(code);

        if (course == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Khóa học không tồn tại!");
            return "redirect:/course/list";
        }

        if (course.getStudentCount() > 0) {
            redirectAttributes.addFlashAttribute("errorMessage",
                "Không thể hủy khóa học đã có học viên đăng ký!");
            return "redirect:/course/list";
        }

        boolean deleted = courseService.deleteCourse(code);

        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage",
                "Khóa học '" + course.getName() + "' đã được hủy thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi hủy khóa học!");
        }

        return "redirect:/course/list";
    }
}
