package communitypantry;

public class Item {
	private final String itemId;
	private final String itemName;
	private int stock;

	public Item(String itemId, String itemName, int stock) {
		this.itemId = itemId.trim().toUpperCase();
		this.itemName = itemName.trim();
		this.stock = stock;
	}

	public String getItemId() {
		return itemId;
	}

	public String getItemName() {
		return itemName;
	}

	public int getStock() {
		return stock;
	}
	
	public void setStock(int stock) {
		   this.stock = stock;
	}
	
	public void deductStock(int quantity) {
		   if (quantity <= 0 || quantity > stock) {
		       throw new IllegalArgumentException("Invalid stock deduction.");
		   }
		   stock -= quantity;
	}
		

	public void displayDetails() {
		System.out.printf("%-8s | %-25s | %d%n", itemId, itemName, stock);
	}
}
