package kotretan;

public class HariKerja {
  public static void main(String[] args) {
    var kodeHari = 1;
    
    switch (kodeHari) {
      case 1:
      case 2:
      case 3:
      case 4:
      case 5:
        System.out.println("Hari kerja");
        break;
      case 6:
      case 7:
        System.out.println("Akhir pekan");
        break;
      default:
        System.out.println("Kode hari tidak valid");       
    }
  }
}
