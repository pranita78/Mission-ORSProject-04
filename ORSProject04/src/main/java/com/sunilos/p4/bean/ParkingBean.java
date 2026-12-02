package com.sunilos.p4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ParkingBean extends BaseBean {

	private static final long serialVersionUID = 1L;

	private String parkingCode;
	private String vehicleNumber;
	private String parkingLocation;
	private String status;

	public String getParkingCode() {
		return parkingCode;
	}

	public void setParkingCode(String parkingCode) {
		this.parkingCode = parkingCode;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getParkingLocation() {
		return parkingLocation;
	}

	public void setParkingLocation(String parkingLocation) {
		this.parkingLocation = parkingLocation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String getKey() {
		return id + "";
	}

	@Override
	public String getValue() {
		return parkingCode;
	}

	@Override
	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setParkingCode(rs.getString("PARKING_CODE"));
			this.setVehicleNumber(rs.getString("VEHICLE_NUMBER"));
			this.setParkingLocation(rs.getString("PARKING_LOCATION"));
			this.setStatus(rs.getString("STATUS"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}