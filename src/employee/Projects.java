package employee;

public class Projects {

	String projectCode;
	String name;
	String client;
	public Projects(String projectCode, String name, String client) {
		super();
		this.projectCode = projectCode;
		this.name = name;
		this.client = client;
	}
	public String getProjectCode() {
		return projectCode;
	}
	public void setProjectCode(String projectCode) {
		this.projectCode = projectCode;
	}
	@Override
	public String toString() {
		return "Projects [projectCode=" + projectCode + ", name=" + name + ", client=" + client + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getClient() {
		return client;
	}
	public void setClient(String client) {
		this.client = client;
	}
	
}
