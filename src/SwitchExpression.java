public class SwitchExpression {
  public static void main(String[] args) {
    var nilai = "D";
    
    // Switch Lambda - Rilis Java 14
    switch (nilai) {
      case "A" -> System.out.println("Wow, Anda Lulus dengan Baik!");
      case "B", "C" -> System.out.println("Anda Lulus!");
      case "D" -> System.out.println("Anda Tidak Lulus!");
      default -> {
        System.out.println("Mungkin, hmm...Anda Salah Jurusan!");
      }
    }

    // Switch Lambda tanpa Yield - Rilis Java 14
    String ucapan;
    switch (nilai) {
      case "A" -> ucapan = "Wow, Anda Lulus dengan Baik!";
      case "B", "C" -> ucapan = "Anda Lulus!";
      case "D" -> ucapan = "Anda Tidak Lulus!";
      default -> {
        ucapan = "Mungkin, hmm...Anda Salah Jurusan!";
      }
    }

    System.out.println(ucapan);

     // Switch Lambda dengan Yield - Rilis Java 14
    ucapan = switch (nilai) {
      case "A":
        yield "Wow, Anda Lulus dengan Baik!";
      case "B", "C":
        yield "Nilai Anda Cukup Baik!";
      case "D":
        yield "Anda Tidak Lulus!";
      default:
        yield "Mungkin, hmm...Anda Salah Jurusan!";
    };
    
    System.out.println(ucapan);
  }
}
