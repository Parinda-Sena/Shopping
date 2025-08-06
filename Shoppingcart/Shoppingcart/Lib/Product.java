package Lib;

public final class Product {
    private final String productId;
    private final String productName;
    private final double price;
private void checkRap(){
    if (productId == null || productId.isBlank()){
        throw new RuntimeException("RI violated: productId");
    }
    if (productName == null || productName.isBlank()){
        throw new RuntimeException("RI violated: productName");
    }
    if (price<0){
        throw new RuntimeException("RI violated: price");
    }
}  
    /**
     * @param productId รหัสสินค้า ห้ามเป็นค่าว่าง
     * @param productName ชื่อสินค้า ห้ามเป็นค่าว่าง
     * @param price ราคาต้องไม่ติดลบ
     */
    public Product (String productId, String productName, double price){
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRap(); //ตรวจสอบความถูกต้อง
    } 
    public String getProductId(){ return productId;}
    public String getProductName(){ return productName;}
    public double getPrice(){ return price;}
    /**
     * เปรียบเทียบ product 2 ชิ้นโดยใช้ productId
     * @param OBJ ออบเจ็กต์ที่ต้องการเปรียบเทียบ
     * @return หาก productId เหมือนกัน
     */
    @Override
    public boolean equals (Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass());
        Product product  = (Product) obj;
        return productId.equals(product.productId);
    }
}
