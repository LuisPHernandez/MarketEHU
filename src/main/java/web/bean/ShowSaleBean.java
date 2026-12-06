package web.bean;

import java.io.Serializable;

import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import web.util.SaleStatus;

@Named("showSale")
@SessionScoped
public class ShowSaleBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Sale sale;

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public String getStatusLabel() {
        return SaleStatus.label(sale.getStatus());
    }
}