package communitypantry;

public class Request {
	
   private final String requestId;
   private final String itemId;
   private final int quantity;
   private final int arrivalNumber;
   private String status;
   private int priority;
   
   // Original constructor: old requests use NORMAL priority (2)
   public Request(String requestId, String itemId, int quantity, int arrivalNumber) {
       this(requestId, itemId, quantity, arrivalNumber, 2);
   }
   
   // New constructor with priority
   public Request(String requestId, String itemId, int quantity,
                  int arrivalNumber, int priority) {
	   
       this.requestId = requestId;
       this.itemId = itemId;
       this.quantity = quantity;
       this.arrivalNumber = arrivalNumber;
       this.priority = priority;
       this.status = "PENDING";
   }
   
   public String getRequestId() {
       return requestId;
   }
   
   public String getItemId() {
       return itemId;
   }
   
   public int getQuantity() {
       return quantity;
   }
   
   public int getArrivalNumber() {
       return arrivalNumber;
   }
   
   public String getStatus() {
       return status;
   }
   
   public int getPriority() {
       return priority;
   }
   
   public String getPriorityName() {
       if (priority == 1) {
           return "HIGH";
       } else if (priority == 2) {
           return "NORMAL";
       } else {
           return "INVALID";
       }
   }
   
   public void setStatus(String status) {
       this.status = status;
   }
   
   public void setPriority(int priority) {
       this.priority = priority;
   }
   
   public void displayDetails() {
       System.out.printf("%-8s | %-8s | %-8d | %-10s | %-7d | %d%n",
               requestId, itemId, quantity, status, arrivalNumber, priority);
   }
}
