package web.bean;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import configuration.UtilDate;
import domain.Sale;
import exceptions.FileNotUploadedException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.SaleAlreadyExistException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;
import web.util.SaleStatus;


@Named("createSale")
@RequestScoped
public class CreateSaleBean {
	@Inject
    private LoginBean login;

    private String title;
    private String description;
    private Float price;
    private int status;
    private Date pubDate = new Date();
    private Part picture;
        
      public String create() {
        File image = null;
        try {
            image = saveToTempFile();
            if(image == null){
                return error("Debes incluir una imagen PNG o JPG.");
            }
             Sale sale = FacadeBean.getBusinessLogic().createSale(title, description, status, price,
                    UtilDate.trim(pubDate), login.getUserEmail(), image);
            return sale != null ? "ok" : error("No se ha podido crear la oferta.");
        } catch (MustBeLaterThanTodayException e) {
            return error("La fecha de publicación no puede ser anterior a hoy.");
        } catch (SaleAlreadyExistException e) {
            return error("Ya tienes una oferta con ese título.");
        } catch(FileNotUploadedException e) {
            return error("Debes incluir una imagen PNG o JPG.");

        }catch(IOException e){
            return error("No se ha podido leer la imagen.");
        }finally{
            if(image !=null){
                image.delete();
            }  
        }
    }

    private File saveToTempFile() throws IOException{
        if (picture == null || picture.getSize() == 0) {
            return null;
    }
    String name = picture.getSubmittedFileName().toLowerCase();
        if (!name.matches(".+\\.(jpg|jpeg|png)")) {
            return null;
        }
        try (InputStream in = picture.getInputStream()) {
            if (ImageIO.read(in) == null) {
                return null; // tiene extensión de imagen, pero no lo es
            }
        }
        Path temp = Files.createTempFile("market", name.substring(name.lastIndexOf('.')));
        try (InputStream in = picture.getInputStream()) {
            Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
        }
        return temp.toFile();
    }


    private String error(String text) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, text, null));
        return null;
    }
       public List<SelectItem> getStatusItems() {
        List<SelectItem> items = new ArrayList<>();
        List<String> labels = SaleStatus.labels();
        for (int i = 0; i < labels.size(); i++) {
            items.add(new SelectItem(i, labels.get(i)));
        }
        return items;
    }
        public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Float getPrice() { return price; }
    public void setPrice(Float price) { this.price = price; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getPubDate() { return pubDate; }
    public void setPubDate(Date pubDate) { this.pubDate = pubDate; }
    
    public Part getPicture() { return picture; }
    public void setPicture(Part picture) { this.picture = picture; }
}
