package iuh.fit.is;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CourseList {
	 private List<Course> courses;

	    public CourseList() {
	        courses = new ArrayList<>();
	    }

	    public boolean addCourse(Course course) {
	        for (Course c : courses) {
	            if (c.getId().equalsIgnoreCase(course.getId())) {
	                System.out.println("Lỗi: Mã khóa học đã tồn tại!");
	                return false;
	            }
	        }
	        courses.add(course);
	        return true;
	    }

	    public List<Course> getAllCourses() {
	        return courses;
	    }

	    public boolean removeCourse(String id) {
	        for (Course c : courses) {
	            if (c.getId().equalsIgnoreCase(id)) {
	                courses.remove(c);
	                return true;
	            }
	        }
	        System.out.println("Lỗi: Không tìm thấy khóa học với mã " + id);
	        return false;
	    }

	    public Course findCourseById(String id) {
	        for (Course c : courses) {
	            if (c.getId().equalsIgnoreCase(id)) {
	                return c;
	            }
	        }
	        return null;
	    }

	    public List<Course> findCoursesByTitle(String title) {
	        List<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
	                result.add(c);
	            }
	        }
	        return result.isEmpty() ? null : result;
	    }

	    public List<Course> findCoursesByDepartment(String department) {
	        List<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getDepartment().equalsIgnoreCase(department)) {
	                result.add(c);
	            }
	        }
	        return result.isEmpty() ? null : result;
	    }

	    public List<Course> sortCoursesByTitle() {
	        List<Course> sorted = new ArrayList<>(courses);
	        sorted.sort(Comparator.comparing(Course::getTitle));
	        return sorted;
	    }

	    public List<Course> findMaxCreditCourses() {
	        List<Course> result = new ArrayList<>();
	        int max = 0;
	        for (Course c : courses) {
	            if (c.getCredit() > max) {
	                max = c.getCredit();
	            }
	        }
	        for (Course c : courses) {
	            if (c.getCredit() == max) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

	    public String findDepartmentWithMostCourses() {
	        if (courses.isEmpty()) return null;
	        java.util.Map<String, Integer> countMap = new java.util.HashMap<>();
	        for (Course c : courses) {
	            countMap.put(c.getDepartment(), countMap.getOrDefault(c.getDepartment(), 0) + 1);
	        }
	        String maxDept = null;
	        int max = 0;
	        for (String dept : countMap.keySet()) {
	            if (countMap.get(dept) > max) {
	                max = countMap.get(dept);
	                maxDept = dept;
	            }
	        }
	        return maxDept;
	    }

}
