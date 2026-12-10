package web.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("reportSale")
@RequestScoped
public class ReportSaleBean {

    @Inject
    private LoginBean login;

    @Inject
    private ShowSaleBean showSale;

    private String reason;

    public String report() {
        FacesContext context = FacesContext.getCurrentInstance();
        boolean sent = FacadeBean.getBusinessLogic().reportSale(login.getUserEmail(),
                showSale.getSale().getSaleNumber(), reason.trim());

        if (!sent) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "No se ha podido enviar la denuncia. Revisa el motivo.", null));
            return null;
        }
        // Conserva el mensaje después del redirect
        context.getExternalContext().getFlash().setKeepMessages(true);
        context.addMessage(null, new FacesMessage("Denuncia enviada. La revisará un administrador."));
        return "ok";
    }

    /** Solo se puede denunciar con sesión iniciada y si la oferta no es tuya. */
    public boolean isAllowed() {
        return login.isLoggedIn() && showSale.getSale() != null
                && !login.getUserEmail().equals(showSale.getSale().getSeller().getEmail());
    }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}