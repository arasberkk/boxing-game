public class Ring {
    Fighter f1;
    Fighter f2;
    int minWeight;
    int maxWeight;

    public Ring(Fighter f1, Fighter f2, int minWeight, int maxWeight) {
        this.f1 = f1;
        this.f2 = f2;
        this.minWeight = minWeight;
        this.maxWeight = maxWeight;
    }

    public void run() {
        if (checkWeight()) {
            // %50 olasılıkla kimin başlayacağını belirliyoruz
            // Math.random() 0.0 ile 1.0 arası değer üretir. 0.5'ten küçükse f2 başlar.
            boolean f1Starts = Math.random() < 0.5;
            
            if (f1Starts) {
                System.out.println("Maça " + f1.name + " başlıyor!");
            } else {
                System.out.println("Maça " + f2.name + " başlıyor!");
                // Eğer f2 başlayacaksa, döngü mantığının bozulmaması için 
                // f1 ve f2'nin referanslarını yer değiştiriyoruz.
                Fighter temp = f1;
                f1 = f2;
                f2 = temp;
            }

            while (f1.health > 0 && f2.health > 0) {
                System.out.println("======== YENİ ROUND ===========");
                f2.health = f1.hit(f2);
                if (isWin()) break;

                f1.health = f2.hit(f1);
                if (isWin()) break;

                printScore();
            }
        } else {
            System.out.println("Sporcuların ağırlıkları uyuşmuyor.");
        }
    }

    public boolean checkWeight() {
        return (f1.weight >= minWeight && f1.weight <= maxWeight) && 
               (f2.weight >= minWeight && f2.weight <= maxWeight);
    }

    public boolean isWin() {
        if (f1.health == 0) {
            System.out.println("Maçı Kazanan : " + f2.name);
            return true;
        } else if (f2.health == 0) {
            System.out.println("Maçı Kazanan : " + f1.name); // Buradaki küçük hatayı düzelttim (f2 yazıyordu)
            return true;
        }
        return false;
    }

    public void printScore() {
        System.out.println("------------");
        System.out.println(f1.name + " Kalan Can \t:" + f1.health);
        System.out.println(f2.name + " Kalan Can \t:" + f2.health);
    }
}
