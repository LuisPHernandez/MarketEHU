package web.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import businesslogic.BLFacade;
import configuration.UtilDate;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("querySales")
@SessionScoped
public class QuerySalesBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String searchText = "";
    private List<Sale> sales = new ArrayList<>();

    public String getSearchText() {
        return searchText;
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public String search() {
        BLFacade facade = FacadeBean.getBusinessLogic();
        Date today = UtilDate.trim(new Date());
        sales = facade.getPublishedSales(searchText, today);

        if (sales.isEmpty()) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("No hay ofertas que contengan \"" + searchText + "\"."));
        }
        return null;
    }
}
