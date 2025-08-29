package iuh.fit.is;

public class Course {
	    private String id;
	    private String title;
	    private int credit;
	    private String department;

	    public Course(String id, String title, int credit, String department) {
	        if (id == null || !id.matches("[A-Za-z0-9]{3,}")) {
	            throw new IllegalArgumentException("ID không hợp lệ (chỉ chứa chữ/số, tối thiểu 3 ký tự).");
	        }
	        if (title == null || title.trim().isEmpty()) {
	            throw new IllegalArgumentException("Tên khóa học không được rỗng.");
	        }
	        if (credit <= 0) {
	            throw new IllegalArgumentException("Số tín chỉ phải > 0.");
	        }
	        this.id = id;
	        this.title = title;
	        this.credit = credit;
	        this.department = department;
	    }

	    public String getId() {
	        return id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public int getCredit() {
	        return credit;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    @Override
	    public String toString() {
	        return String.format("%-10s | %-25s | %-6d | %-15s", id, title, credit, department);
	    }

}
