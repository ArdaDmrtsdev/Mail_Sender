abstract  class RobotGorevi
{
    protected  String robotAdi;

    public RobotGorevi(String robotAdi)
    {
        this.robotAdi=robotAdi;
    }
    public  void  sistemKontroluYap()
    {
        System.out.println(robotAdi+"--> Sistem kontrolü yapılıyor.");
        System.out.println(robotAdi+"...>Pil seviyesi Ok, sensörler Ok.");
    }

     public abstract void  goreveBasla();
     public abstract  void gunSonuRaporu();

}

class TemizlikRabotGorevi extends  RobotGorevi
{

    public TemizlikRabotGorevi(String robotAdi)
    {
        super(robotAdi);
    }

    @Override
    public void  goreveBasla()
    {
        System.out.println(robotAdi+"--> Koridorları süpürmeye başlıyor");

    }

    @Override
    public  void  gunSonuRaporu()
    {
        System.out.println(robotAdi+"--> Gün sonu raporu : 5 oda temızlendı,3 çöp kutusu boşaltıldı");
    }

}

class GuvenlikRobotGorevi extends  RobotGorevi{

    public  GuvenlikRobotGorevi(String robotAdi)
    {
        super(robotAdi);
    }
    @Override
    public void  goreveBasla()
    {
        System.out.println(robotAdi+"---->Gece devriyesi başlıyor, kapı ve pencereleri tarıyor");
    }
    @Override
    public  void  gunSonuRaporu()
    {
        System.out.println(robotAdi+"---->Gün sonu raporu :  5 tur devriye atıldı,şüpheli durum tespit edilemedi");
    }
}

public class Main {
    public static void main(String[] args) {

        //  RobotGorevi g = new RobotGorevi("Soyut class");  abstract classtan nesne oluşturamayız!! hata verir

        RobotGorevi r1 = new TemizlikRabotGorevi("TemizlikRabot-q1");
        RobotGorevi r2 = new GuvenlikRobotGorevi("GüvenlikRabot-s1");

        RobotGorevi [] gorevler={r1,r2};

        for (RobotGorevi gorev: gorevler){

            System.out.println("\n-----"+gorev.robotAdi+" için görev başlıyor---");
            gorev.sistemKontroluYap();
            gorev.goreveBasla();
            gorev.gunSonuRaporu();
        }

    }
}