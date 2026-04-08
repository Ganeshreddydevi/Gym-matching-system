package com.dto;

public class Gym {
	 private int id;
	    private String name;
	    private int age;
	    private String gym;
	    private String experience;
	    private String workoutTime;
	    private String frequency;
	    private String goals;
	    private String trainingStyle;
	    public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public String getGym() {
			return gym;
		}
		public void setGym(String gym) {
			this.gym = gym;
		}
		public String getExperience() {
			return experience;
		}
		public void setExperience(String experience) {
			this.experience = experience;
		}
		public String getWorkoutTime() {
			return workoutTime;
		}
		public void setWorkoutTime(String workoutTime) {
			this.workoutTime = workoutTime;
		}
		public String getFrequency() {
			return frequency;
		}
		public void setFrequency(String frequency) {
			this.frequency = frequency;
		}
		public String getGoals() {
			return goals;
		}
		public void setGoals(String goals) {
			this.goals = goals;
		}
		public String getTrainingStyle() {
			return trainingStyle;
		}
		public void setTrainingStyle(String trainingStyle) {
			this.trainingStyle = trainingStyle;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		private String username;
	    private String password;
	    public Gym() {
	    	
	    }
	    public Gym(int id,String name,int age,String gym,String experience,String workouttime,String frequency,String goals,String trainingstyle,String username,String password) {
	    	this.id=id;
	    	this.name=name;
	    	this.age=age;
	    	this.gym=gym;
	    	this.experience=experience;
	    	this.workoutTime=workouttime;
	    	this.frequency=frequency;
	    	this.goals=goals;
	    	this.trainingStyle=trainingstyle;
	    	this.username=username;
	    	this.password=password;
	    	
	    }
	    

}
