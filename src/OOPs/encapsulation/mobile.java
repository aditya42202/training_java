//package OOPs.encapsulation;
//
//public class mobile {
//
//    private int volume = 30;
//
//
//    public int getVolume() {
//        return volume;
//    }
//
//    public void incVolume() {
//        if (volume < 100) {
//            volume += 10;
//        } else {
//            System.out.println("Max volume reached!");
//        }
//    }
//
//    public void decVolume() {
//        if (volume > 0) {
//            volume -= 10;
//        } else {
//            System.out.println("Min volume reached!");
//        }
//    }
//
//    public static void main(String[] args) {
//        mobile m1 = new mobile();
//
//        System.out.println("Default Volume: " + m1.getVolume());
//
//        m1.incVolume();
//        m1.incVolume();
//        System.out.println("After increasing twice: " + m1.getVolume());
//
//        m1.decVolume();
//        System.out.println("After decreasing once: " + m1.getVolume());
//    }
//}

package OOPs.encapsulation;

public class mobile {

    private int volume = 30;

    public int getVolume() {
        return volume;
    }

    public void incVolume() {
        if (volume < 100) {
            volume += 10;
        } else {
            System.out.println("Max volume reached!");
        }
    }

    public void decVolume() {
        if (volume > 0) {
            volume -= 10;
        } else {
            System.out.println("Min volume reached!");
        }
    }

    public static void main(String[] args) {
        mobile m1 = new mobile();


        int v1 = m1.getVolume();
        System.out.println("Default Volume: " + v1);


        m1.incVolume();
        m1.incVolume();
        int v2 = m1.getVolume();
        System.out.println("After increasing twice: " + v2);


        m1.decVolume();
        int v3 = m1.getVolume();
        System.out.println("After decreasing once: " + v3);
    }
}
