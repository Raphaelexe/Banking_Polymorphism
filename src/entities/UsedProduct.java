package entities;

import java.time.LocalDate;

public class UsedProduct extends Product {
	private LocalDate manufaturingDate;

	public UsedProduct(String name, Double price, LocalDate manufaturingDate) {
		super(name, price);
		this.manufaturingDate = manufaturingDate;
	}
	
	@Override
	public String priceTag() {
		return getName()+ " (used) $ "+ getPrice() +" (Manufacture date: "+ manufaturingDate +") ";
	}

}
