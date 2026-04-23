package com.example.repository;

import com.example.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CourseRepository {

    private static List<Course> courses = new ArrayList<>();

    static {
        // Mock data - 5 khóa học (Đã sửa để khớp với Model mới)
        courses.add(new Course(
            "IELTS-6.5",
            "IELTS 6.5",
            "Intermediate",
            5000000.0,
            "Khóa học chuẩn bị cho kỳ thi IELTS với mục tiêu đạt band 6.5. Tập trung vào 4 kỹ năng: Listening, Reading, Writing, Speaking.",
            "Ms. Sarah Johnson",
            12,
            false,
            15
        ));

        courses.add(new Course(
            "TOEIC-700",
            "TOEIC 700+",
            "Intermediate",
            4500000.0,
            "Chuẩn bị cho kỳ thi TOEIC với mục tiêu 700+. Bao gồm Reading, Listening và kỹ năng giao tiếp kinh doanh.",
            "Mr. Mark Smith",
            10,
            false,
            25
        ));

        courses.add(new Course(
            "BEGINNER-A1",
            "English A1 - Beginner",
            "Beginner",
            3000000.0,
            "Khóa học cho những người hoàn toàn mới bắt đầu. Học các cụm từ cơ bản, ngữ pháp sơ cấp và kỹ năng giao tiếp hàng ngày.",
            "Ms. Emily Brown",
            16,
            false,
            12
        ));

        courses.add(new Course(
            "ADVANCED-C1",
            "English C1 - Advanced",
            "Advanced",
            7000000.0,
            "Khóa học cao cấp dành cho những người muốn nắm vững tiếng Anh ở mức độ gần như bản xứ. Nhấn mạnh vào nuances của ngôn ngữ.",
            "Mr. Robert Wilson",
            14,
            true,
            10
        ));

        courses.add(new Course(
            "BUSINESS-ENGLISH",
            "Business English Professional",
            "Advanced",
            6500000.0,
            "Tiếng Anh kinh doanh chuyên nghiệp. Tập trung vào negotiation, presentation, email writing và corporate communication.",
            "Ms. Jennifer Davis",
            12,
            true,
            18
        ));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Course findByCode(String code) {
        return courses.stream()
            .filter(c -> c.getCode().equals(code))
            .findFirst()
            .orElse(null);
    }

    public List<Course> findByLevel(String level) {
        return courses.stream()
            .filter(c -> c.getLevel().equalsIgnoreCase(level))
            .collect(Collectors.toList());
    }

    public List<Course> filterCourses(String level, Double maxPrice) {
        return courses.stream()
            .filter(c -> level == null || level.equals("ALL") || c.getLevel().equalsIgnoreCase(level))
            .filter(c -> maxPrice == null || c.getPrice() <= maxPrice)
            .collect(Collectors.toList());
    }

    public void update(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCode().equals(course.getCode())) {
                courses.set(i, course);
                break;
            }
        }
    }

    public boolean delete(String code) {
        Course course = findByCode(code);
        if (course != null && course.getStudentCount() == 0) {
            courses.remove(course);
            return true;
        }
        return false;
    }
}
