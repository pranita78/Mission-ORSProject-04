package com.sunilos.p4.ctl;

import com.sunilos.p4.bean.ParkingBean;
import com.sunilos.p4.model.ParkingModel;
import com.sunilos.p4.util.DataUtility;
import com.sunilos.p4.util.DataValidator;
import com.sunilos.p4.util.PropertyReader;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/ParkingCtl")
public class ParkingCtl extends BaseCtl<ParkingBean, ParkingModel> {

	private static final long serialVersionUID = 1L;

	@Override
	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("parkingCode"))) {
			request.setAttribute("parkingCode", PropertyReader.getValue("error.require", "parkingCode"));
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("vehicleNumber"))) {
			request.setAttribute("vehicleNumber", PropertyReader.getValue("error.require", "vehicleNumber"));
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("parkingLocation"))) {
			request.setAttribute("parkingLocation", PropertyReader.getValue("error.require", "parkingLocation"));
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("status"))) {
			request.setAttribute("status", PropertyReader.getValue("error.require", "status"));
			pass = false;
		}
		return pass;
	}

	@Override
	protected ParkingBean populateBean(HttpServletRequest request) {
		ParkingBean bean = new ParkingBean();
		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setParkingCode(DataUtility.getString(request.getParameter("parkingCode")));
		bean.setVehicleNumber(DataUtility.getString(request.getParameter("vehicleNumber")));
		bean.setParkingLocation(DataUtility.getString(request.getParameter("parkingLocation")));
		bean.setStatus(DataUtility.getString(request.getParameter("status")));
		populateDTO(bean, request);
		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.PARKING_VIEW;
	}

	@Override
	protected String getView(String op) {
		if (OP_CANCEL.equalsIgnoreCase(op)) {
			return ORSView.PARKING_CTL;
		}
		return ORSView.PARKING_VIEW;
	}

	@Override
	protected ParkingModel getModel() {
		return new ParkingModel();
	}
}