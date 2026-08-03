package mini_bank_project;

class Bank{

    private int acn;
    private String name;
    private int balance;

    Bank(int acn,String name,int balance){
        this.acn=acn;
        this.name=name;
        this.balance=balance;


    }

    void deposit(int amount){

        balance=balance+amount;
        System.out.println(amount+" successfully deposited");

    }

    void withraw(int amount){

        if(amount<=balance){

            balance=balance-amount;

        }else{
            System.out.println("Insuffient balance");
        }
    }

    void checkbalance(){

        System.out.println("Your Balance"+ balance);
    }

    void acd(){

        System.out.println(acn+" "+name+" "+balance);
    }


}

public class mini_bank_project {

    public static void main(String[] args) throws Exception {


        Bank b=new Bank(101,"zaheer",1000);

        b.deposit(2000);
        b.acd();
        b.withraw(1000);
        b.acd();
        b.withraw(6000);
        b.acd();




    }
}
