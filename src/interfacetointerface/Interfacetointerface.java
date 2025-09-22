package interfacetointerface;

interface Father {
    void fatherInfo();
}

interface Mother {
    void motherInfo();
}

interface Child extends Father, Mother {
    void childInfo();
}

class Family implements Child {
    public void fatherInfo() {
        System.out.println("Father: Mr. Smith");
    }

    public void motherInfo() {
        System.out.println("Mother: Mrs. Smith");
    }

    public void childInfo() {
        System.out.println("Child: John Smith");
    }
}

public class Interfacetointerface {
    public static void main(String[] args) {
        Family f = new Family();
        f.fatherInfo();
        f.motherInfo();
        f.childInfo();
    }
}
