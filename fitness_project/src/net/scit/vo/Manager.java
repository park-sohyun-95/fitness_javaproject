package net.scit.vo;

public class Manager {

	// db에서 자동 설정
	private int managerId;

	// 직접 설정
	private String managerName;
	private int jobPeriod;

	// 계산 데이터
	private int influenceLevel; // 경력기간에 따라 설정됨
	private String feedback;
	public Manager() {
		super();
		calcInfluenceLevel();
	}
		
	public Manager(String managerName, int jobPeriod) {
		super();
		this.managerName = managerName;
		this.jobPeriod = jobPeriod;
		calcInfluenceLevel();
	}

	public Manager(int managerId, String managerName, int jobPeriod, int influenceLevel, String feedback) {
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.jobPeriod = jobPeriod;
		this.influenceLevel = influenceLevel;
		this.feedback = feedback;
		calcInfluenceLevel();
	}
	public int getManagerId() {
		return managerId;
	}
	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}
	public String getManagerName() {
		return managerName;
	}
	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}
	public int getJobPeriod() {
		return jobPeriod;
	}
	public void setJobPeriod(int jobPeriod) {
		this.jobPeriod = jobPeriod;
		calcInfluenceLevel();
	}
	public int getInfluenceLevel() {
		return influenceLevel;
	}
	public void setInfluenceLevel(int influenceLevel) {
		this.influenceLevel = influenceLevel;
	}
	public String getFeedback() {
		return feedback;
	}
	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
	public void calcInfluenceLevel(){
		if(jobPeriod <2) {
		influenceLevel = 1;
		}else if(jobPeriod <4) {
			influenceLevel = 2;
		}else if(jobPeriod <7) {
			influenceLevel = 3;
		}else if(jobPeriod <10) {
			influenceLevel = 4;
		}else {
			influenceLevel = 5;
		}
		
		
	}
	
	@Override
	public String toString() {
		return String.format("%-4d\t %-5s\t %5d\t %5d", managerId, managerName, jobPeriod, influenceLevel);
				
	}
	
	

}