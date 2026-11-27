import java.util.Date;

public class TestStudent {
    public static void main(String[] args) {
        Student mhs = new Student(
            "Andi", "Pratama", "Wijaya", new Date(),
            "20261045", "Ilmu Komputer", "Sarjana", 2029
        );

        String[] daftarNilai = {"A", "A-", "B+", "B", "A"};
        mhs.calculateGPA(daftarNilai);

        System.out.println("Nama Lengkap : " + mhs.getName());
        System.out.println("NIM          : " + mhs.getNim());
        System.out.println("Jurusan Awal : " + mhs.getMajor());
        System.out.println("Gelar        : " + mhs.getDegree());
        System.out.println("Tahun Lulus  : " + mhs.getExpectedGraduationYear());
        System.out.printf("IP (GPA)     : %.2f%n", mhs.getGpa());

        mhs.changeMajor("Matematika");
        System.out.println("Jurusan Baru : " + mhs.getMajor());
    }
}