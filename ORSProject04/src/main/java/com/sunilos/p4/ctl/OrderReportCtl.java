package com.sunilos.p4.ctl;

import java.util.List;

import com.sunilos.p4.bean.OrderBean;
import com.sunilos.p4.model.OrderModel;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/OrderReportCtl")
public class OrderReportCtl  extends BaseReportCtl <OrderBean> {
	



    @Override
    public List<OrderBean> getList() {
        OrderModel model = new OrderModel();
        List<OrderBean> list = model.list();
        return list;
    }

    @Override
    public String getView() {
        return "/reports/ OrderListReport_1.jrxml";
    }

    @Override
    public String getCompiledReportKey() {
        return "ORDER_ALERT_COMPILED_REPORT";
    }
}


	

