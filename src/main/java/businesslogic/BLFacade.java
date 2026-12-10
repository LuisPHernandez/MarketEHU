package businesslogic;

import java.io.File;
import java.util.Date;
import java.util.List;

import domain.Admin;
import domain.Eskaera;
import domain.Salaketa;
import domain.Sale;
import domain.Seller;
import exceptions.FileNotUploadedException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.SaleAlreadyExistException;

import java.awt.image.BufferedImage;
import java.awt.Image;

/**
 * Interface that specifies the business logic.
 */
public interface BLFacade {

	/**
	 * This method creates/adds a product to a seller
	 * 
	 * @param title           of the product
	 * @param description     of the product
	 * @param status
	 * @param selling         price
	 * @param category        of a product
	 * @param publicationDate
	 * @return Sale
	 */
	public Sale createSale(String title, String description, int status, float price, Date pubDate, String sellerEmail,
			File file) throws FileNotUploadedException, MustBeLaterThanTodayException, SaleAlreadyExistException;

	/**
	 * This method retrieves the products that contain desc
	 * 
	 * @param desc the text to search
	 * @return collection of sales that contain desc
	 */
	public List<Sale> getSales(String desc);

	/**
	 * This method retrieves the products that contain desc as an extended iterator
	 * 
	 * @param desc the text to search
	 * @return iterator over the sales that contain desc
	 */
	public ExtendedIterator<Sale> getSalesIterator(String desc);

	/**
	 * * This method retrieves the products that contain a desc text in a title and
	 * the publicationDate today or before
	 * 
	 * @param desc    the text to search
	 * @param pubDate the date of the publication date
	 * @return collection of sales that contain desc and published before pubDate
	 */
	public List<Sale> getPublishedSales(String desc, Date pubDate);

	/**
	 * This method calls the data access to initialize the database with some
	 * sellers and products.
	 * It is only invoked when the option "initialize" is declared in the tag
	 * dataBaseOpenMode of resources/config.xml file
	 */
	public void initializeBD();

	public Image downloadImage(String imageName);

	public Seller isLogged(String log, String pass);

	public Seller isRegister(String erabiltzaile, String helbidea, String pass, String confirmPass);

	public boolean buyProduct(String buyerEmail, Integer saleNumber);

	public List<Sale> getPurchasedItems(String email);

	public float getMoney(String email);

	public boolean addMoney(String email, float zenbat);

	public List<Sale> getSellerSales(String email);

	public List<Sale> getSoldItems(String email);

	public boolean reportSale(String userEmail, Integer saleNumber, String reason);

	public List<Sale> getReportedSales();

	public boolean resolveReport(Integer saleNumber, Salaketa sal, boolean aceptar);

	public boolean addErreklamazioa(Integer saleNumber, String reason, String buyerEmail);

	public List<Sale> getClaimedSales();

	public boolean resolveErreklamazioa(Integer saleNumber, boolean accept);

	public Admin isAdmin(String log, String pass);

	public boolean addToBasket(String email, Integer saleNumber);

	public boolean removeFromBasket(String email, Integer saleNumber);

	public List<Sale> getBasket(String email);

	public boolean buyBasket(String email);

	public boolean createEskaera(String buyerEmail, String title, String description);

	public List<Eskaera> getOpenEskaerak();

	public boolean addEskaintza(Integer eskaeraId, String sellerEmail, float price, String message);

	public boolean acceptEskaintza(Integer eskaeraId, Integer eskaintzaId);

	public boolean confirmArrival(Integer saleNumber);
}
