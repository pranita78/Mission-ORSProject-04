
package com.sunilos.p4.ctl;

import java.util.List;

import com.sunilos.p4.bean.WeatherAlertBean;
import com.sunilos.p4.model.WeatherAlertModel;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/WeatherAlertReportCtl")
public class WeatherAlertReportCtl extends BaseReportCtl<WeatherAlertBean> {

    @Override
    public List<WeatherAlertBean> getList() {
        WeatherAlertModel model = new WeatherAlertModel();
        List<WeatherAlertBean> list = model.list();
        return list;
    }

    @Override
    public String getView() {
        return "/reports/WeatherAlertListReport_1.jrxml";
    }

    @Override
    public String getCompiledReportKey() {
        return "WEATHER_ALERT_COMPILED_REPORT";
    }
}
