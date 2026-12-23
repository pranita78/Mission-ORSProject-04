package com.sunilos.p4.ctl;

import java.util.List;

import com.sunilos.p4.bean.OrderBean;
import com.sunilos.p4.model.OrderModel;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/OrderReportCtl")
public class OrderReportCtl extends BaseReportCtl<OrderBean> {

	private static final long serialVersionUID = 1L;

	@Override
	public List<OrderBean> getList() {
		OrderModel model = new OrderModel();
		List<OrderBean> list = model.list();
		return list;
	}

	@Override
	public String getView() {
		return ORSView.ORDER_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {
		return "ORDER_COMPILED_REPORT";
	}
}