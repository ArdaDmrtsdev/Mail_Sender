import java.util.Arrays;



/** Array işlemleri için yardımcı sınıf (array parametre kullanımını gösterir) */
class GradeUtils {
    static double average(int[] arr) {
        if (arr == null || arr.length == 0) return 0.0;
        int sum = 0;
        for (int v : arr)
            sum += v;
        return sum / (double) arr.length;
    }

    static int max(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int m = arr[0];
        for (int v : arr)
            if (v > m)
                m = v;
        return m;
    }

    /** DİKKAT: Yerinde değiştirir (in-place). Array referansı parametre olarak gelir. */
    static void curveInPlace(int[] arr, int bonus) {
        if (arr == null) return;
        for (int i = 0; i < arr.length; i++) {

            int v = arr[i] + bonus;

            if (v < 0)
                v = 0;
            if (v > 100)
                v = 100;

            arr[i] = v;
        }
    }
}

/** Değişebilir öğrenci (mutable). getGrades orijinal diziyi döndürür. */
class Student {
    private String name;
    private String id;
    private int[] grades;

    public Student(String name, String id, int[] grades) {
        // this kullanımı: alan/param ayrımı
        this.name = name;
        this.id = id;
        this.grades = grades; // bilinçli: referansı doğrudan tutuyoruz (mutable davranışı göstermek için)
    }

    public String getName() { return name; }
    public String getId() { return id; }

    /** BİLEREK kopya döndürmüyoruz; dışarıdan değiştirilebilir. */
    public int[] getGrades() { return grades; }

    public void setGrades(int[] grades) {
        // this kullanımı
        this.grades = grades;
    }

    public void printInfo() {
        System.out.println("Öğrenci: " + name + " (" + id + ")");
        System.out.println("Notlar : " + Arrays.toString(grades));
        System.out.printf("Ortalama: %.2f, Max: %d\n",
                GradeUtils.average(grades), GradeUtils.max(grades));
    }
}

/** Değişmez öğrenci (immutable). Defensive copy uygulanır. */
final class ImmutableStudent {
    private final String name;
    private final String id;
    private final int[] grades; // içte değiştirilmeyecek, dışa kopya verilecek

    public ImmutableStudent(String name, String id, int[] grades) {
        this.name = name;
        this.id = id;

        // defensive copy (null emniyeti dahil)
        //Kurucuda (constructor) gelen diziyi/Collection’ı kopyala ve içeride kopyayı sakla
        this.grades = (grades == null) ? new int[0] : Arrays.copyOf(grades, grades.length);
        //Eğer grades == null ise → new int[0] (uzunluğu 0 olan boş int dizisi) üretilir.
        //grades null değilse) → Arrays.copyOf(grades, grades.length) çalışır.
        /*
        Arrays.copyOf(grades, grades.length) ne yapar?

        Yeni bir dizi tahsis eder ve elemanları tek tek kopyalar.

        Sonuç: this.grades farklı bir dizi nesnesine (yeni referans) bakar.
        */


    }

    public String getName() { return name; }
    public String getId() { return id; }

    /** Her çağrıda kopya döndürür → dışarıdan değiştirilemez. */
    //Getter’da da kopyasını geri ver
    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }

    @Override
    public String toString() {
        return "ImmutableStudent{name='%s', id='%s', grades=%s}"
                .formatted(name, id, Arrays.toString(grades));
    }
}

/** Ders sınıfı: Student[] ile çalışır, this kullanımı gösterilir. */
class Course {
    private String courseName;
    private Student[] students;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;           // this
        this.students = new Student[capacity];  // this
    }

    public String getCourseName() { return courseName; }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= this.students.length) {
            throw new IndexOutOfBoundsException("Geçersiz index: " + index);
        }
        this.students[index] = s; // this kullanımı
    }

    /** Tüm öğrencilerin notlarını gezip birleşik ortalama hesaplar. */
    public double courseAverage() {
        int total = 0;
        int count = 0;
        for (Student s : this.students) {
            if (s == null) continue;
            int[] g = s.getGrades();
            if (g == null || g.length == 0) continue;
            for (int v : g) {
                total += v;
                count++;
            }
        }
        return (count == 0) ? 0.0 : total / (double) count;
    }
}


public class Hafta4_Uyg {

    public static void main(String[] args) {

        int[] gradesA = {65, 70, 80};
        Student s1 = new Student("Ayşe Yılmaz", "S001", gradesA);
        System.out.println("=== BAŞLANGIÇ: Değişebilir Student ===");
        s1.printInfo();

        // Array'i parametre olarak gönderme ve yerinde eğri verme (curve)
        GradeUtils.curveInPlace(s1.getGrades(), 5); // getGrades orijinal diziyi döndürür!
        System.out.println("\n=== EĞRİ SONRASI: Değişebilir Student (getGrades orijinali döndürdü) ===");
        s1.printInfo(); // notlar gerçekten arttı

        // 3) Değişmez ImmutableStudent ile deney
        int[] gradesB = {75, 90, 85};
        ImmutableStudent is1 = new ImmutableStudent("Mehmet Demir", "S002", gradesB);
        System.out.println("\n=== BAŞLANGIÇ: ImmutableStudent ===");
        System.out.println(is1);

        //Immutable nesnenin içi değişmeyecek!
        int[] copyFromImmutable = is1.getGrades();         // kopya
        GradeUtils.curveInPlace(copyFromImmutable, 10);     // kopyayı değiştiriyoruz
        System.out.println("\n===  DENEMESİ SONRASI: ImmutableStudent (içi değişmedi) ===");
        System.out.println("ImmutableStudent (orijinal): " + is1);
        System.out.println("Dışarıda değiştirdiğimiz kopya: " + Arrays.toString(copyFromImmutable));

        // 4) Course ile dizi ve this kullanımı
        Course c = new Course("Yapay Zeka", 3);
        c.addStudent(s1, 0);
        c.addStudent(new Student("Zeynep Kaya", "S003", new int[]{90, 95, 100}), 1);
        c.addStudent(new Student("Ali Koç", "S004", new int[]{50, 60, 70}), 2);

        System.out.println("\n=== DERS ORTALAMASI (Course) ===");
        System.out.printf("%s dersi ortalaması: %.2f\n", c.getCourseName(), c.courseAverage());

    }
}
