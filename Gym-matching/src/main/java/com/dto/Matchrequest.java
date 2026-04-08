package com.dto;

public class Matchrequest {

	private int id;
	private String senderName;
	private String receiverName;
	private String status;

	public Matchrequest() {

	}

	public Matchrequest(int id,  String receiverName, String sendername, String status) {
		this.id = id;
		this.receiverName = receiverName;
		this.senderName = sendername;
		this.status=status;

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSenderName() {
		return senderName;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public String getReceiverName() {
		return receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
}
