public class PrisonTest {
    public static void main(String[] args) {
          Prisoner twitch = new Prisoner();
        twitch.nama = "twitch";
        twitch.tinggi = 1.73;
        twitch.sentence =3;
        System.out.println(twitch);

        Prisoner bubba = new Prisoner();
        bubba.nama = "bubba";
        bubba.tinggi = 2.03;
        bubba.sentence = 4;
        System.out.println(bubba);

        System.out.println("===Latihan 1 Bagian 1===");
        System.out.println("Prisoner 1" + twitch.nama + " | " + twitch.tinggi + "m |" + twitch.sentence + "tahun" +" | Alamat memori1 " + twitch);
        System.out.println("Prisoner 2" + bubba.nama + " | " + bubba.tinggi + "m |" + bubba.sentence + "tahun" +" | Alamat memori1" +bubba);

          System.out.println("===Latihan 1 Bagian 2===");
        System.out.println("Apakah bubba == twitch? " + (bubba == twitch));

        twitch.nama = "bubba";
        twitch.tinggi = 2.03;
        twitch.sentence = 4;

        System.out.println("Apakah bubba == twitch setelah properti sama? " + (bubba == twitch));
        System.out.println();

        Prisoner bubba2 = new Prisoner();
        bubba2.nama = "bubba";
        bubba2.tinggi = 2.03;
        bubba2.sentence = 4;

        Prisoner twitch2 = new Prisoner();
        twitch2.nama = "twitch";
        twitch2.tinggi = 1.73;
        twitch2.sentence = 3;

        System.out.println("===Latihan 2===");
        System.out.println("Apakah bubba2 sama dengan twitch2? " + (bubba2 == twitch2));

        bubba2 = twitch2;
        System.out.println("Apakah bubba2 === twitch2 setelah ubah referensi? " + (bubba2 == twitch2));
        System.out.println("nama bubba2 sekarang adalah " + bubba2.nama); //twitch
        System.out.println();


        Camera remote1 = new Camera();
        Camera remote2 = new Camera();

        remote1.play();
        remote1.stop();
        System.out.println();

        Camera remote3 = new Camera();
        Camera remote4 = remote3; //referensi remote4 sama dengan remote3

        remote3.play();
        remote4.stop();
        System.out.println();

        Camera remote5 = new Camera();
        Camera remote6 = remote5;

        remote5.play();
        remote6.stop();
        System.out.println();


        TV tv1 = new TV();
        tv1.menu();
        System.out.println();

    
        bubba.nama = "Bubba";
        bubba.think();
}

    



        







    }

