package com.model;

public class Course {
		
	private int cid;
	private String cname;
	
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getName() {
		return cname;
	}
	public void setName(String name) {
		this.cname = name;
	}
	@Override
	public String toString() {
		return "Course [cid=" + cid + ", name=" + cname + "]";
	}
	
	
}
