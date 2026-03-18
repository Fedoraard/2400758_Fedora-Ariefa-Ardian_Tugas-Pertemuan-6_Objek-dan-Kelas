class PersegiPanjang {

    int panjang;
    int lebar;
    
    PersegiPanjang() {
        panjang = 1;
        lebar = 1;
    }

    PersegiPanjang(int panjangBaru, int lebarBaru) {
        panjang = panjangBaru;
        lebar = lebarBaru;
    }

    int getLuas() {
        return panjang * lebar;
    }

    int getKeliling() {
        return 2 * (panjang + lebar);
    }

    void setPanjang(int panjangBaru) {
        panjang = panjangBaru;
    }

    void setLebar(int lebarBaru) {
        lebar = lebarBaru;
    }
}

public class Main {
    public static void main(String[] args) {

        PersegiPanjang pp1 = new PersegiPanjang();

        PersegiPanjang pp2 = new PersegiPanjang(30, 40);

        PersegiPanjang pp3 = new PersegiPanjang(25, 35);

        System.out.println("Persegi Panjang 1");
        System.out.println("Panjang: " + pp1.panjang);
        System.out.println("Lebar: " + pp1.lebar);
        System.out.println("Luas: " + pp1.getLuas());
        System.out.println("Keliling: " + pp1.getKeliling());

        System.out.println("\nPersegi Panjang 2");
        System.out.println("Panjang: " + pp2.panjang);
        System.out.println("Lebar: " + pp2.lebar);
        System.out.println("Luas: " + pp2.getLuas());
        System.out.println("Keliling: " + pp2.getKeliling());

        System.out.println("\nPersegi Panjang 3");
        System.out.println("Panjang: " + pp3.panjang);
        System.out.println("Lebar: " + pp3.lebar);
        System.out.println("Luas: " + pp3.getLuas());
        System.out.println("Keliling: " + pp3.getKeliling());
    }
}