package iuh.fit.is;

import java.util.Scanner;
import java.util.List;

public class Main {
	public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			CourseList list = new CourseList();
			int choice;

			do {
			    System.out.println("\n===== MENU =====");
			    System.out.println("1. Thêm khóa học");
			    System.out.println("2. Hiển thị danh sách");
			    System.out.println("3. Xóa khóa học");
			    System.out.println("4. Tìm theo mã");
			    System.out.println("5. Tìm theo tên");
			    System.out.println("6. Tìm theo khoa");
			    System.out.println("7. Sắp xếp theo tên");
			    System.out.println("8. Tìm khóa học tín chỉ lớn nhất");
			    System.out.println("9. Tìm khoa có nhiều khóa học nhất");
			    System.out.println("0. Thoát");
			    System.out.print("Chọn: ");
			    choice = sc.nextInt();
			    sc.nextLine();

			    switch (choice) {
			        case 1:
			            System.out.print("Nhập mã khóa học: ");
			            String id = sc.nextLine();
			            System.out.print("Nhập tên khóa học: ");
			            String title = sc.nextLine();
			            System.out.print("Nhập số tín chỉ: ");
			            int credit = sc.nextInt();
			            sc.nextLine();
			            System.out.print("Nhập khoa phụ trách: ");
			            String dept = sc.nextLine();
			            try {
			                Course c = new Course(id, title, credit, dept);
			                if (list.addCourse(c)) {
			                    System.out.println("Thêm thành công!");
			                }
			            } catch (Exception e) {
			                System.out.println("Lỗi: " + e.getMessage());
			            }
			            break;

			        case 2:
			            System.out.println("\nID        | Tên khóa học             | Credit | Khoa phụ trách");
			            System.out.println("--------------------------------------------------------------");
			            for (Course c : list.getAllCourses()) {
			                System.out.println(c);
			            }
			            break;

			        case 3:
			            System.out.print("Nhập mã cần xóa: ");
			            String removeId = sc.nextLine();
			            if (list.removeCourse(removeId)) {
			                System.out.println("Xóa thành công!");
			            }
			            break;

			        case 4:
			            System.out.print("Nhập mã cần tìm: ");
			            String findId = sc.nextLine();
			            Course found = list.findCourseById(findId);
			            if (found != null) {
			                System.out.println(found);
			            } else {
			                System.out.println("Không tìm thấy!");
			            }
			            break;

			        case 5:
			            System.out.print("Nhập tên cần tìm: ");
			            String findTitle = sc.nextLine();
			            List<Course> byTitle = list.findCoursesByTitle(findTitle);
			            if (byTitle != null) {
			                for (Course c : byTitle) System.out.println(c);
			            } else System.out.println("Không tìm thấy!");
			            break;

			        case 6:
			            System.out.print("Nhập khoa cần tìm: ");
			            String findDept = sc.nextLine();
			            List<Course> byDept = list.findCoursesByDepartment(findDept);
			            if (byDept != null) {
			                for (Course c : byDept) System.out.println(c);
			            } else System.out.println("Không tìm thấy!");
			            break;

			        case 7:
			            System.out.println("Danh sách sau khi sắp xếp:");
			            List<Course> sorted = list.sortCoursesByTitle();
			            for (Course c : sorted) System.out.println(c);
			            break;

			        case 8:
			            System.out.println("Khóa học có tín chỉ lớn nhất:");
			            for (Course c : list.findMaxCreditCourses()) System.out.println(c);
			            break;

			        case 9:
			            String maxDept = list.findDepartmentWithMostCourses();
			            if (maxDept != null) {
			                System.out.println("Khoa có nhiều khóa học nhất: " + maxDept);
			            } else {
			                System.out.println("Danh sách rỗng!");
			            }
			            break;

			        case 0:
			            System.out.println("Thoát chương trình.");
			            break;

			        default:
			            System.out.println("Chọn sai, vui lòng nhập lại!");
			    }
			} while (choice != 0);
		}
    }

}
