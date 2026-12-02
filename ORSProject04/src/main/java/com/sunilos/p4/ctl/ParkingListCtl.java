package com.sunilos.p4.ctl;

import com.sunilos.p4.bean.ParkingBean;
import com.sunilos.p4.model.ParkingModel;
import com.sunilos.p4.util.DataUtility;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/ParkingListCtl")
public class ParkingListCtl extends BaseListCtl<ParkingBean, ParkingModel> {

	private static final long serialVersionUID = 1L;

	@Override
	protected ParkingBean populateBean(HttpServletRequest request) {
		ParkingBean bean = new ParkingBean();
		bean.setParkingCode(DataUtility.getString(request.getParameter("parkingCode")));
		populateDTO(bean, request);
		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.PARKING_VIEW;
	}

	@Override
	protected String getView(String op) {
		return ORSView.PARKING_LIST_VIEW;
	}

	@Override
	protected ParkingModel getModel() {
		return new ParkingModel();
	}
}