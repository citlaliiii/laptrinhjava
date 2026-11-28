public class Quan extends QuanAo {
    String kieuOngQuan;
    double chieuDai;
    Quan(String ten , String hang, String chatLieu , String size ,double gia,String kieuOngQuan,double chieuDai ){
        super(ten, hang, chatLieu,size, gia);
        this.kieuOngQuan= kieuOngQuan;
        this.chieuDai = chieuDai;
    }
    @Override 
    public void HienThi(){
        System.out.println("ten " + ten + " hang " + hang + " chat lieu " + chatLieu + " size " + size+" gia "+ gia + " kieu ong quan "+ kieuOngQuan+ " chieu dai "+ chieuDai);
    }
   public String getKieuOngQuan() {
       return kieuOngQuan;
   }
   public double getChieuDai() {
       return chieuDai;
   }
   public void setKieuOngQuan(String kieuOngQuan) {
       this.kieuOngQuan = kieuOngQuan;
   }
   public void setChieuDai(double chieuDai) {
       this.chieuDai = chieuDai;
   }
}
