package kotretan.hariKerja;

public class HariKerjaExpression {
  public static void main(String[] args) {
    var kodeHari = 5;

  
    String status = switch (kodeHari) {
      case 1, 2, 3, 4, 5 -> {
        System.out.println("Mengecek hari kerja");
        yield "Hari kerja";
      }
    
      case 6, 7 -> "Akhir pekan";

      default -> "Kode hari tidak valid";
  
    };
    System.out.println(status);
  }
}
