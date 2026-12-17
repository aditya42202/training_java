//package OOPs.encapsulation;
//
//public class Main {
//    public Main() {
//    }
//
//
//    public static void main(String[] args) {
//        student S1 = new student();
//
//
//        S1.setName("Rahul");
//        S1.setAge(21);
//        S1.setContact(9955221144);
//
//        System.out.println("Name: " + S1.getName());
//        System.out.println("Age: " + S1.getAge());
//        System.out.println("Contact: " + S1.getContact());
//    }
//}
//
//class student {
//    private String name;
//    private int age;
//    private int contact;
//
//    // --- GETTER METHODS ---
//    public String getName() {
//        return name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public long getContact() {
//        return contact;
//    }
//
//    // --- SETTER METHODS ---
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setAge(int age) {
//        if (age > 0) {
//            this.age = age;
//        } else {
//            System.out.println("Invalid age! Please enter valid age");
//        }
//    }
//
//    public void setContact(int contact) {
//        if (contact > 0 && contact <= 10) {
//            this.contact = contact;
//        } else {
//            System.out.println("Invalid contact! Please enter 10-digit valid contact");
//        }
//    }
//}


//package OOPs.encapsulation;
//
//public class Main {
//    public Main() {
//    }
//
//    public static void main(String[] args) {
//        student S1 = new student();
//
//        S1.setName("Rahul");
//        S1.setAge(21);
//        S1.setContact(9955221144L); // 'L' lagana zaroori hai
//
//        System.out.println("Name: " + S1.getName());
//        System.out.println("Age: " + S1.getAge());
//        System.out.println("Contact: " + S1.getContact());
//    }
//}
//
//class student {
//    private String name;
//    private int age;
//    private long contact; // 'int' ko 'long' kiya
//
//    // --- GETTER METHODS ---
//    public String getName() {
//        return name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public long getContact() {
//        return contact;
//    }
//
//    // --- SETTER METHODS ---
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setAge(int age) {
//        if (age > 0) {
//            this.age = age;
//        } else {
//            System.out.println("Invalid age! Please enter valid age");
//        }
//    }
//
//    public void setContact(long contact) { // 'int' ko 'long' kiya
//        // 10 digits check karne ka sahi logic
//        if (String.valueOf(contact).length() == 10) {
//            this.contact = contact;
//        } else {
//            System.out.println("Invalid contact! Please enter 10-digit valid contact");
//        }
//    }
//}
//package OOPs.encapsulation;
//
//public class Main {
//    public Main() {
//    }
//
//    public static void main(String[] args) {
//        student S1 = new student();
//
//        S1.setName("Rahul");
//        S1.setAge(21);
//        S1.setContact(9955221144L); // 'L' lagana zaroori hai
//
//        System.out.println("Name: " + S1.getName(344));
//        System.out.println("Age: " + S1.getAge());
//        System.out.println("Contact: " + S1.getContact());
//    }
//}
//
//class student {
//    private String name;
//    private int age;
//    private long contact;
//
//    // --- GETTER METHODS ---
//    public String getName() {
//        if(otp == 344){
//            return this.name;
//        }
//        else{
//            return "Invalid otp";
//        }
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public long getContact() {
//        return contact;
//    }
//
//    // --- SETTER METHODS ---
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setAge(int age) {
//        if (age > 0) {
//            this.age = age;
//        } else {
//            System.out.println("Invalid age! Please enter valid age");
//        }
//    }
//
//    public void setContact(long contact) {
//        if (contact >= 1000000000L && contact <= 9999999999L) {
//            this.contact = contact;
//        } else {
//            System.out.println("Invalid contact! Please enter 10-digit valid contact");
//        }
//    }
//}


package OOPs.encapsulation;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        student S1 = new student();

        S1.setName("Rahul");
        S1.setAge(21);
        S1.setContact(9955221144L);

        // Yahan 344 pass ho raha hai
        System.out.println("Name: " + S1.getName(344));
        System.out.println("Age: " + S1.getAge());
        System.out.println("Contact: " + S1.getContact());
    }
}

class student {
    private String name;
    private int age;
    private long contact;

    // --- GETTER METHODS ---
    // Yahan brackets mein 'int otp' parameter add kiya gaya hai
    public String getName(int otp) {
        if (otp == 344) {
            return this.name;
        } else {
            return "Invalid otp";
        }
    }

    public int getAge() {
        return age;
    }

    public long getContact() {
        return contact;
    }

    // --- SETTER METHODS ---
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Please enter valid age");
        }
    }

    public void setContact(long contact) {
        if (contact >= 1000000000L && contact <= 9999999999L) {
            this.contact = contact;
        } else {
            System.out.println("Invalid contact! Please enter 10-digit valid contact");
        }
    }
}
