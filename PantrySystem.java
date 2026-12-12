package communitypantry;

	import java.util.ArrayList;
	import java.io.BufferedReader;
	import java.io.BufferedWriter;
	import java.io.FileReader;
	import java.io.FileWriter;
	import java.io.IOException;
	import java.util.HashSet;
	import java.util.Set;
	
	public class PantrySystem {
	   private final ArrayList<Item> items = new ArrayList<>();
	   private final ArrayList<Request> requests = new ArrayList<>();
	   private int nextArrivalNumber = 1;
	   public boolean registerItem(String itemId, String itemName, int openingStock) {
	       String id = itemId.trim().toUpperCase();
	       String name = itemName.trim();
	       if (!id.matches("[A-Z][0-9]{3}")) {
	           System.out.println("Error: Item ID must be one letter followed by three digits (e.g. R001).");
	           return false;
	       }
	       if (findItem(id) != null) {
	           System.out.println("Error: This item ID already exists.");
	           return false;
	       }
	       if (name.isEmpty() || name.length() > 40
	    	       || name.contains("\t")
	    	       || name.contains("\n")
	    	       || name.contains("\r")) {
	    	   System.out.println("Error: Item name must contain 1 to 40 characters and cannot contain tabs or line breaks.");
	    	   return false;
	       }
	       if (openingStock < 0 || openingStock > 1000) {
	           System.out.println("Error: Opening stock must be between 0 and 1000.");
	           return false;
	       }
	       items.add(new Item(id, name, openingStock));
	       System.out.println("Item registered successfully.");
	       return true;
	   }
	   public Item findItem(String itemId) {
	       String id = itemId.trim().toUpperCase();
	       for (Item item : items) {
	           if (item.getItemId().equals(id)) {
	               return item;
	           }
	       }
	       return null;
	   }
	   public void lookupItem(String itemId) {
	       Item item = findItem(itemId);
	       if (item == null) {
	           System.out.println("Item not found.");
	       } else {
	           System.out.println("Item ID | Item Name | Stock");
	           item.displayDetails();
	       }
	   }
	   public boolean registerRequest(String requestId, String itemId, int quantity) {
		   return registerRequest(requestId, itemId, quantity, 2);
		}
		public boolean registerRequest(String requestId, String itemId,
		                              int quantity, int priority) {
		   String qid = requestId.trim().toUpperCase();
		   String iid = itemId.trim().toUpperCase();
		   if (!qid.matches("Q[0-9]{3}")) {
		       System.out.println("Error: Request ID must be Q followed by three digits (e.g. Q001).");
		       return false;
		   }
		   if (findRequest(qid) != null) {
		       System.out.println("Error: This request ID has already been used.");
		       return false;
		   }
		   if (findItem(iid) == null) {
		       System.out.println("Error: Item ID does not exist.");
		       return false;
		   }
		   if (quantity < 1 || quantity > 1000) {
		       System.out.println("Error: Request quantity must be between 1 and 1000.");
		       return false;
		   }
		   if (priority < 1 || priority > 3) {
		       System.out.println("Error: Priority must be 1, 2, or 3.");
		       return false;
		   }
		   requests.add(new Request(qid, iid, quantity,
		           nextArrivalNumber, priority));
		   System.out.println("Request registered. Arrival number: "
		           + nextArrivalNumber);
		   nextArrivalNumber++;
		   return true;
		}
		
	   private Request findRequest(String id) {
	       for (Request request : requests) {
	           if (request.getRequestId().equals(id)) {
	               return request;
	           }
	       }
	   return null;
	   }
	   public void processPendingRequestsFIFO() {
	       System.out.println("\n========== FIFO REQUEST PROCESSING ==========");
	       if (requests.isEmpty()) {
	           System.out.println("There are no requests to process.");
	           return;
	       }
	       boolean processed = false;
	       for (Request request : requests) {
	           if (!request.getStatus().equals("PENDING")) {
	               continue;
	           }
	           processed = true;
	           Item item = findItem(request.getItemId());
	           if (item == null) {
	               request.setStatus("REJECTED");
	               System.out.println(request.getRequestId() + " REJECTED: item record not found.");
	               continue;
	           }
	           int before = item.getStock();
	           System.out.println("\nRequest: " + request.getRequestId());
	           System.out.println("Stock before: " + before);
	           System.out.println("Requested quantity: " + request.getQuantity());
	           if (before >= request.getQuantity()) {
	               item.deductStock(request.getQuantity());
	               request.setStatus("FULFILLED");
	               System.out.println("Status: FULFILLED");
	               System.out.println("Stock after: " + item.getStock());
	           } else {
	               request.setStatus("REJECTED");
	               System.out.println("Status: REJECTED (insufficient stock)");
	               System.out.println("Stock after: " + item.getStock() + " (unchanged)");
	           }
	       }
	       if (!processed) {
	           System.out.println("No pending requests. Previously processed requests were skipped.");
	       }
	       System.out.println("========== END OF FIFO PROCESSING ==========");
	   }
	   public void displayAllRequests() {
	       System.out.println("\n================ REQUEST HISTORY ================");
	       if (requests.isEmpty()) {
	           System.out.println("No request records are available.");
	           return;
	       }
	       System.out.printf("%-8s | %-8s | %-8s | %-10s | %-7s | %s%n",
	    	       "Request", "Item", "Quantity", "Status", "Arrival", "Priority");
	       for (Request request : requests) {
	           request.displayDetails();
	       }
	   }
	   public void displayRequestSummary() {
		   int fulfilled = 0;
		   int rejected = 0;
		   int pending = 0;
		   for (Request request : requests) {
		       if (request.getStatus().equals("FULFILLED")) {
		           fulfilled++;
		       } else if (request.getStatus().equals("REJECTED")) {
		           rejected++;
		       } else if (request.getStatus().equals("PENDING")) {
		           pending++;
		       }
		   }
		   System.out.println("\n========== REQUEST SUMMARY ==========");
		   System.out.println("Fulfilled Requests: " + fulfilled);
		   System.out.println("Rejected Requests: " + rejected);
		   System.out.println("Pending Requests: " + pending);
		   System.out.println("Total Requests: " + requests.size());
		   System.out.println("=====================================");
		}
	   public void displayAllItems() {
	       System.out.println("\n================ ITEM RECORDS ================");
	       if (items.isEmpty()) {
	           System.out.println("No item records are available.");
	           return;
	       }
	       System.out.printf("%-8s | %-25s | %s%n",
	               "Item ID", "Item Name", "Stock");
	       for (Item item : items) {
	           item.displayDetails();
	       }
	   }
	   public void displayLowStockItems(int threshold) {
	       System.out.println("\n========== LOW-STOCK REPORT ==========");
	       System.out.println("Stock threshold: " + threshold);
	       boolean found = false;
	       System.out.printf("%-8s | %-25s | %s%n",
	               "Item ID", "Item Name", "Stock");
	       for (Item item : items) {
	           if (item.getStock() <= threshold) {
	               item.displayDetails();
	               found = true;
	           }
	       }
	       if (!found) {
	           System.out.println("No items are at or below this threshold.");
	       }
	   }
	   
	   public void processPendingRequestsByPriority() {
		   System.out.println("\n========== PRIORITY REQUEST PROCESSING ==========");
		   
		   ArrayList<Request> pendingRequests = new ArrayList<>();
		   
		   for (Request request : requests) {
		       if (request.getStatus().equals("PENDING")) {
		           pendingRequests.add(request);
		       }
		   }
		   
		   if (pendingRequests.isEmpty()) {
		       System.out.println("There are no pending requests to process.");
		       return;
		   }
		   
		   ArrayList<Request> sortedRequests =
		           new ArrayList<>(RequestSorter.sortByPriority(pendingRequests));
		   
		   for (Request request : sortedRequests) {
		       Item item = findItem(request.getItemId());
		       
		       System.out.println("\nRequest: " + request.getRequestId());
		       
		       if (item == null) {
		           request.setStatus("REJECTED");
		           System.out.println("Status: REJECTED - Item not found.");
		           continue;
		       }
		       
		       int before = item.getStock();
		       
		       System.out.println("Stock before: " + before);
		       System.out.println("Requested quantity: " + request.getQuantity());
		       
		       if (before >= request.getQuantity()) {
		           item.deductStock(request.getQuantity());
		           request.setStatus("FULFILLED");
		           
		           System.out.println("Status: FULFILLED");
		           System.out.println("Stock after: " + item.getStock());
		       } else {
		           request.setStatus("REJECTED");
		           
		           System.out.println("Status: REJECTED - Insufficient stock.");
		           System.out.println("Stock remains: " + item.getStock());
		       }
		   }
		   
		   System.out.println("\n========== END OF PRIORITY PROCESSING ==========");
		}


	   public void saveData() {
		   try (BufferedWriter writer =
		           new BufferedWriter(new FileWriter("pantry_data.txt"))) {
		       for (Item item : items) {
		           writer.write("ITEM\t" + item.getItemId() + "\t"
		                   + item.getItemName() + "\t" + item.getStock());
		           writer.newLine();
		       }
		       for (Request request : requests) {
		           writer.write("REQUEST\t" + request.getRequestId() + "\t"
		                   + request.getItemId() + "\t"
		                   + request.getQuantity() + "\t"
		                   + request.getArrivalNumber() + "\t"
		                   + request.getPriority() + "\t"
		                   + request.getStatus());
		           writer.newLine();
		       }
		       writer.write("NEXT\t" + nextArrivalNumber);
		       writer.newLine();
		       System.out.println("Data saved successfully.");
		   } catch (IOException e) {
		       System.out.println("Error saving data: " + e.getMessage());
		   }
		}
	   public void loadData() {
		   ArrayList<Item> loadedItems = new ArrayList<>();
		   ArrayList<Request> loadedRequests = new ArrayList<>();
		   Set<String> itemIds = new HashSet<>();
		   Set<String> requestIds = new HashSet<>();
		   Set<Integer> arrivalNumbers = new HashSet<>();
		   int loadedNextArrival = 1;
		   int maxArrival = 0;
		   boolean nextFound = false;
		   try (BufferedReader reader =
		           new BufferedReader(new FileReader("pantry_data.txt"))) {
		       String line;
		       while ((line = reader.readLine()) != null) {
		           String[] parts = line.split("\t", -1);
		           if (parts[0].equals("ITEM")) {
		               if (parts.length != 4) {
		                   throw new IOException("Invalid item record.");
		               }
		               String id = parts[1].trim().toUpperCase();
		               String name = parts[2].trim();
		               int stock = Integer.parseInt(parts[3]);
		               if (!id.matches("[A-Z][0-9]{3}")
		                       || name.isEmpty()
		                       || name.length() > 40
		                       || name.contains("\t")
		                       || name.contains("\n")
		                       || name.contains("\r")
		                       || stock < 0
		                       || stock > 1000
		                       || !itemIds.add(id)) {
		                   throw new IOException("Invalid or duplicate item.");
		               }
		               loadedItems.add(new Item(id, name, stock));
		           } else if (parts[0].equals("REQUEST")) {
		               if (parts.length != 7) {
		                   throw new IOException("Invalid request record.");
		               }
		               String id = parts[1].trim().toUpperCase();
		               String itemId = parts[2].trim().toUpperCase();
		               int quantity = Integer.parseInt(parts[3]);
		               int arrival = Integer.parseInt(parts[4]);
		               int priority = Integer.parseInt(parts[5]);
		               String status = parts[6];
		               if (!id.matches("Q[0-9]{3}")
		                       || quantity < 1 || quantity > 1000
		                       || arrival < 1
		                       || priority < 1 || priority > 3
		                       || !(status.equals("PENDING")
		                       || status.equals("FULFILLED")
		                       || status.equals("REJECTED"))
		                       || !requestIds.add(id)
		                       || !arrivalNumbers.add(arrival)) {
		                   throw new IOException("Invalid or duplicate request.");
		               }
		               Request request = new Request(
		                       id, itemId, quantity, arrival, priority);
		               request.setStatus(status);
		               loadedRequests.add(request);
		               if (arrival > maxArrival) {
		                   maxArrival = arrival;
		               }
		           } else if (parts[0].equals("NEXT")) {
		               if (parts.length != 2 || nextFound) {
		                   throw new IOException("Invalid or duplicate next arrival record.");
		               }
		               loadedNextArrival = Integer.parseInt(parts[1]);
		               if (loadedNextArrival < 1) {
		                   throw new IOException("Invalid arrival number.");
		               }
		               nextFound = true;
		           } else {
		               throw new IOException("Unknown data record.");
		           }
		       }
		       if (!nextFound) {
		           throw new IOException("Missing next arrival record.");
		       }
		       if (loadedNextArrival <= maxArrival) {
		           throw new IOException("Next arrival number must be greater than existing arrival numbers.");
		       }
		       for (Request request : loadedRequests) {
		           boolean found = false;
		           for (Item item : loadedItems) {
		               if (item.getItemId().equals(request.getItemId())) {
		                   found = true;
		                   break;
		               }
		           }
		           if (!found) {
		               throw new IOException("Request refers to unknown item.");
		           }
		       }
		       // Replace current data only after all validation succeeds.
		       items.clear();
		       items.addAll(loadedItems);
		       requests.clear();
		       requests.addAll(loadedRequests);
		       nextArrivalNumber = loadedNextArrival;
		       System.out.println("Data loaded successfully.");
		   } catch (IOException | NumberFormatException e) {
		       System.out.println("Error loading data: " + e.getMessage());
		   }
		}

	}