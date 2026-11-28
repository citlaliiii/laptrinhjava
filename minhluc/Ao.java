public class Ao extends QuanAo{
    String kieuCoAo;
    String kieuTayAo;
    Ao(String ten , String hang, String chatLieu , String size ,double gia,String kieuCoAo,String kieuTayAo ){
        super(ten, hang, chatLieu, size,gia);
        this.kieuCoAo= kieuCoAo;
        this.kieuTayAo = kieuTayAo;
    }
    @Override 
    public void HienThi(){
        System.out.println("ten " + ten + " hang " + hang + " chat lieu " + chatLieu + " size " + size +" gia "+ gia + " kieu co ao  "+ kieuCoAo+ " kieu tay ao "+ kieuTayAo);
    }
    public String getKieuCoAo() {
        return kieuCoAo;
    }
    public void setKieuCoAo(String kieuCoAo) {
        this.kieuCoAo = kieuCoAo;
    }
    public String getKieuTayAo() {
        return kieuTayAo;
    }
    public void setKieuTayAo(String kieuTayAo) {
        this.kieuTayAo = kieuTayAo;
    }
}
