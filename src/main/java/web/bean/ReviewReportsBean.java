package web.bean;

import java.util.ArrayList;
import java.util.List;

import domain.Sale;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import domain.Salaketa;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("reviewReports")
@RequestScoped
public class ReviewReportsBean {

    @Inject
    private LoginBean login;

    private List<Sale> sales = new ArrayList<>();

    @PostConstruct
    public void init() {
        if (login.isAdmin()) {
            sales = FacadeBean.getBusinessLogic().getReportedSales();
        }
    }

    public List<Sale> getSales() {
        return sales;
    }

    public String accept(Sale sale, Salaketa report) {
        return resolve(sale, report, true);
    }

    public String reject(Sale sale, Salaketa report) {
        return resolve(sale, report, false);
    }

    private String resolve(Sale sale, Salaketa report, boolean accepted) {
        FacesContext context = FacesContext.getCurrentInstance();
        if (!login.isAdmin()) {
            return null;
        }

        boolean done = FacadeBean.getBusinessLogic().resolveReport(sale.getSaleNumber(), report, accepted);
        if (!done) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "No se ha podido resolver la denuncia.", null));
            return null;
        }

        context.getExternalContext().getFlash().setKeepMessages(true);
        context.addMessage(null, new FacesMessage(accepted
                ? "Denuncia aceptada: la oferta se ha eliminado."
                : "Denuncia rechazada: la oferta se mantiene."));
        return "ReviewReports?faces-redirect=true";
    }
}