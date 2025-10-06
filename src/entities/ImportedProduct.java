package entities;

public class ImportedProduct extends Product {
	private Double customsFee;
	private Double totalPrice;

	public ImportedProduct(String name, Double price, Double customsFee) {
		super(name, price);
		this.customsFee = customsFee;
		totalPrice = getPrice()+customsFee;
	}
	
	@Override
	public String priceTag() {
		return getName() + " $ " + totalPrice +" (Customs fee: $ "+ customsFee + ")";
	}
	
}
