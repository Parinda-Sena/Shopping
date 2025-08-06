package Lib;

public class CartItem {
    private final Product product;
    private int quantity;
private void checkRep(){
    if (product == null){
        throw new RuntimeException("RI violated: productName");
    }
    if (quantity <= 0){
        throw new RuntimeException("RI violated: quantity");
    }
  }
  public CartItem(Product product, int quantity){
    this.product = product;
    this.quantity = quantity;
  }
  /**
   * @return object Product
    */    
    public Product getProduct(){ return product;}
    public int getquantity(){ return quantity;}
  /**
   * เพิ่มจำนวนสินค้าในรายการ
   * @param amount จำนวนที่ต้องการเพิ่ม (ต้องเป็นค่าบวก)
    */  
    public void IncreaseQuantity(int amount){
        if (amount >0){
            this.quantity += amount;
        }
        checkRep();
    }
}
