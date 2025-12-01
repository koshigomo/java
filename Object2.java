class Test {
    public static void main(String[] args) {
        Human h = new Human("kure", 30);
        Telephone tel = new Telephone(1000, 100);
        h.setTelephone(tel);
        h.setMoney();
        h.showPay();
    }
}

class Human {
    private String _name;
    private int _minutes;
    private int _money;
    private Telephone _tel;

    public Human(String name, int minutes) {
        _name = name;
        _minutes = minutes;
    }

    public void setTelephone(Telephone tel) {
        _tel = tel;
    }

    public void setMoney() {
        _money = _tel.charge(_minutes);
    }

    public void showPay() {
        System.out.println(_name + "さんの今月の電話料金は" + _money + "円です。");

    }

}

class Telephone {
    private int _base;
    private int _pay1minites;

    public Telephone(int base, int pay1minites) {
        _base = base;
        _pay1minites = pay1minites;
    }

    public int charge(int minutes) {
        return _base + (_pay1minites * minutes);
    }
}