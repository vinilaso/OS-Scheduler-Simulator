package jvv.ifsc.osscheduler.abs;

public class Process {
	
	// Properties
	private int id;
	private int arrivalTime;
	private int completionTime;
	private int remainingTime;
	private final int totalExecutionTime;
	
	// Constructor
	public Process(int id, int executionTime) {
		this.id = id;
		this.arrivalTime = 0;
		this.totalExecutionTime = executionTime;
		this.remainingTime = executionTime;
		this.completionTime = -1;
	}
	
	// Methods
	
	public void decrementRemainingTime(int time) {
		this.remainingTime -= time;
	}
	
	public boolean isFinished() {
		return remainingTime == 0;
	}
	
	public int getTurnaroundTime() {
		if (completionTime == -1)
			return 0;
		return completionTime - arrivalTime;
	}
	
	public int getWaitingTime() {
		if (completionTime == -1)
			return 0;
		
		return getTurnaroundTime() - totalExecutionTime;
	}
	
	@Override
	public Process clone() {
		return new Process(this.id, this.totalExecutionTime);
	}
	
	@Override
	public String toString() {
		return "Process { " +
			   "id = " + id +
			   ", totalExecutionTime = " + totalExecutionTime +
			   "}";
	}
	
	
	// Getters & Setters
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(int arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public int getCompletionTime() {
		return completionTime;
	}

	public void setCompletionTime(int completionTime) {
		this.completionTime = completionTime;
	}

	public int getRemainingTime() {
		return remainingTime;
	}

	public void setRemainingTime(int remainingTime) {
		this.remainingTime = remainingTime;
	}

	public int getTotalExecutionTime() {
		return totalExecutionTime;
	}
}
