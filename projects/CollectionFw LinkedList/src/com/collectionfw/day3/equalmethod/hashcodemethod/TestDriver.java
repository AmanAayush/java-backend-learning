package com.collectionfw.day3.equalmethod.hashcodemethod;
class RPSEmployee{
    int id;

    RPSEmployee(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}

public class TestDriver {

	public static void main(String[] args) {
		RPSEmployee e1 = new RPSEmployee(101);
        RPSEmployee e2 = new RPSEmployee(101);

        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
        System.out.println(e1.hashCode() == e2.hashCode());

	}

}
