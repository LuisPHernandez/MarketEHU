package web.bean;

import java.util.ArrayList;
import java.util.List;

import domain.Sale;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("mySales")
@RequestScoped
public class MySalesBean {

    @Inject
    private LoginBean login;

    private List<Sale> sales = new ArrayList<>();

    @PostConstruct
    public void init() {
        if (login.isLoggedIn()) {
            sales = FacadeBean.getBusinessLogic().getSellerSales(login.getUserEmail());
        }
    }

    public List<Sale> getSales() {
        return sales;
    }
}