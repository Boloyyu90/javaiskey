public class SwitchStatement {
  public static void main(String[] args) {
    var nilai = "AB";

    switch (nilai) {
      case "A":
        System.out.println("Wow, Anda Lulus dengan Baik!");
        break;
      case "B":
      case "C":
        System.out.println("Nilai Anda Cukup Baik!");
        break;
      case "D":
        System.out.println("Anda Tidak Lulus!");
        break;
      default:
        System.out.println("Anda Salah Jurusan!");
        break;
    }

    
  }
}
