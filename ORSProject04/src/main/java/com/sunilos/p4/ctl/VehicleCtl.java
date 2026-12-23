package com.sunilos.p4.ctl;

import java.util.LinkedHashMap;

import com.sunilos.p4.bean.VehicleBean;
import com.sunilos.p4.model.VehicleModel;
import com.sunilos.p4.util.DataUtility;
import com.sunilos.p4.util.DataValidator;
import com.sunilos.p4.util.PropertyReader;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/VehicleCtl")
public class VehicleCtl extends BaseCtl<VehicleBean, VehicleModel> {

	private static final long serialVersionUID = 1L;

	@Override
	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("vehicleNumber"))) {
			request.setAttribute("vehicleNumber", PropertyReader.getValue("error.require", "vehicleNumber"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("vehicleName"))) {
			request.setAttribute("vehicleName", PropertyReader.getValue("error.require", "vehicleName"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("vehicleType"))) {
			request.setAttribute("vehicleType", PropertyReader.getValue("error.require", "vehicleType"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("status"))) {
			request.setAttribute("status", PropertyReader.getValue("error.require", "status"));
			pass = false;
		}

		return pass;
	}

	@Override
	protected VehicleBean populateBean(HttpServletRequest request) {
		VehicleBean bean = new VehicleBean();
		bean.setVehicleNumber(DataUtility.getString(request.getParameter("vehicleNumber")));
		bean.setVehicleName(DataUtility.getString(request.getParameter("vehicleName")));
		bean.setVehicleType(DataUtility.getString(request.getParameter("vehicleType")));
		bean.setStatus(DataUtility.getString(request.getParameter("status")));
		populateDTO(bean, request);
		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.VEHICLE_VIEW;
	}

	@Override
	protected String getView(String op) {
		if (OP_CANCEL.equalsIgnoreCase(op)) {
			return ORSView.VEHICLE_CTL;
		}
		return ORSView.VEHICLE_VIEW;
	}

	@Override
	protected VehicleModel getModel() {
		return new VehicleModel();
	}

	protected void preShow(HttpServletRequest request) {
		preload(request);
	}
}