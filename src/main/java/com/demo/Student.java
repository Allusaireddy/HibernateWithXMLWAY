package com.demo;

public class Student {
	
	private int stid;
	private String stname;
	private int stmarks;
	private String stadd;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public int getStid() {
		return stid;
	}

	public void setStid(int stid) {
		this.stid = stid;
	}

	public String getStname() {
		return stname;
	}

	public void setStname(String stname) {
		this.stname = stname;
	}

	public int getStmarks() {
		return stmarks;
	}

	public void setStmarks(int stmarks) {
		this.stmarks = stmarks;
	}

	public String getStadd() {
		return stadd;
	}

	public void setStadd(String stadd) {
		this.stadd = stadd;
	}

	@Override
	public String toString() {
		return "Student [stid=" + stid + ", stname=" + stname + ", stmarks=" + stmarks + ", stadd=" + stadd + "]";
	}

	public Student(String stname, int stmarks, String stadd) {
		super();
		this.stname = stname;
		this.stmarks = stmarks;
		this.stadd = stadd;
	}
	
	
	

}
