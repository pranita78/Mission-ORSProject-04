package com.sunilos.p4.ctl;

import com.sunilos.p4.bean.VehicleBean;
import com.sunilos.p4.model.VehicleModel;
import com.sunilos.p4.util.DataUtility;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/VehicleListCtl")
public class VehicleListCtl extends BaseListCtl<VehicleBean, VehicleModel> {

	private static final long serialVersionUID = 1L;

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
		return ORSView.VEHICLE_LIST_VIEW;
	}

	@Override
	protected VehicleModel getModel() {
		return new VehicleModel();
	}
}
