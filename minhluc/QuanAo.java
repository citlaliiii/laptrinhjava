
public abstract class QuanAo {
    static int idc = 1000;
    int id ;
    String ten;
    String hang;
    String chatLieu;
    String size; 
    double gia;
      public abstract void HienThi();

    QuanAo(String ten , String hang, String chatLieu , String size ,double gia ) {
        id = idc++; 
        this.ten = ten;
        this.hang = hang;
        this.chatLieu= chatLieu;
        this.size = size;
        this.gia = gia ;
    };
    public String getSize() {
        return size;
    }
    public String getChatLieu() {
        return chatLieu;
    }
    public double getGia() {
        return gia;
    }
    public String getHang() {
        return hang;
    }
    public int getId() {
        return id;
    }
    public String getTen() {
        return ten;
    }
    public static int getIdc() {
        return idc;
    }
    public void setChatLieu(String chatLieu) {
        this.chatLieu = chatLieu;
    }
    public void setGia(double gia) {
        this.gia = gia;
    }
    public void setHang(String hang) {
        this.hang = hang;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }
    public void setSize(String size) {
        this.size = size;
    }
}
