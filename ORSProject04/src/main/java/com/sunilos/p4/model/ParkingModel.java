package com.sunilos.p4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.sunilos.p4.bean.ParkingBean;
import com.sunilos.p4.exception.ApplicationException;
import com.sunilos.p4.exception.DuplicateRecordException;
import com.sunilos.p4.util.JDBCDataSource;

public class ParkingModel extends BaseModel<ParkingBean> {

	@Override
	public ParkingBean getBean() {
		return new ParkingBean();
	}

	@Override
	public long add(ParkingBean bean) throws ApplicationException, DuplicateRecordException {
		log.debug("Model add Started");
		Connection conn = null;
		int pk = 0;

		ParkingBean existbean = findByParkingCode(bean.getParkingCode());
		if (existbean != null) {
			throw new DuplicateRecordException("parkingCode already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			pk = nextPK();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO " + getTable() + " VALUES(?,?,?,?,?,?,?,?,?)");
			pstmt.setInt(1, pk);
			pstmt.setString(2, bean.getParkingCode());
			pstmt.setString(3, bean.getVehicleNumber());
			pstmt.setString(4, bean.getParkingLocation());
			pstmt.setString(5, bean.getStatus());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			throw new ApplicationException("Exception : " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		log.debug("Model add End");
		return pk;
	}

	@Override
	public void update(ParkingBean bean) throws ApplicationException, DuplicateRecordException {
		log.debug("Model update Started");
		Connection conn = null;

		ParkingBean existbean = findByParkingCode(bean.getParkingCode());
		if (existbean != null && existbean.getId() != bean.getId()) {
			throw new DuplicateRecordException("parkingCode already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("UPDATE " + getTable()
					+ " SET PARKING_CODE=?, VEHICLE_NUMBER=?, PARKING_LOCATION=?, STATUS=?, MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=?");
			pstmt.setString(1, bean.getParkingCode());
			pstmt.setString(2, bean.getVehicleNumber());
			pstmt.setString(3, bean.getParkingLocation());
			pstmt.setString(4, bean.getStatus());
			pstmt.setString(5, bean.getModifiedBy());
			pstmt.setTimestamp(6, bean.getModifiedDatetime());
			pstmt.setLong(7, bean.getId());
			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			throw new ApplicationException("Exception : " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		log.debug("Model update End");
	}

	@Override
	public String getWhereClause(ParkingBean bean) {
		StringBuffer sql = new StringBuffer();
		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" AND id = " + bean.getId());
			}
			if (bean.getParkingCode() != null && bean.getParkingCode().length() > 0) {
				sql.append(" AND PARKING_CODE like '" + bean.getParkingCode() + "%'");
			}
		}
		return sql.toString();
	}

	public ParkingBean findByParkingCode(String parkingCode) {
		return findByUniqueColumn("PARKING_CODE", parkingCode);
	}

	@Override
	public String getTable() {
		return "st_parking";
	}
}