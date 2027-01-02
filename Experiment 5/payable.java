interface Payable {
    double calPay();
}

abstract class employee {
    String name;
    int id;

    employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract void details();
}

class manager extends employee implements Payable {

    manager(String name, int id) {
        super(name, id);
    }

    public double calPay() {
        return 40000;
    }

    void details() {
        System.out.println("Manager Name: " + name);
        System.out.println("ID: " + id);
    }
}

class developer extends employee implements Payable {

    developer(String name, int id) {
        super(name, id);
    }

    public double calPay() {
        return 30000;
    }

    void details() {
        System.out.println("Developer Name: " + name);
        System.out.println("ID: " + id);
    }
}

class main {
    public static void main(String[] args) {
        Payable p1 = new manager("Ravi", 101);
        Payable p2 = new developer("Priya", 102);
        employee e1 = (employee) p1;
        e1.details();

        System.out.println("Manager Salary: " + p1.calPay());
        employee e2 = (employee) p2;
        e2.details();
        System.out.println("Developer Salary: " + p2.calPay());

    }
}