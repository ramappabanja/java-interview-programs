import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DistinctTransactions {
//    Question:----Find out distinct records?
//    distinct should be on whole object(Java8 stream API)
//    Fields->account_no, date, and amount_trans(There is no primary key)
//    Input Data:-
//    List<Transaction> transactions = List.of(new Transaction(1, "2024-05-05", 84.4),
//            new Transaction(1, "2024-05-05", 84.4),
//            new Transaction(2, "2024-04-04", 85));

    public static void main(String[] args){
        List<Transaction> transactions = List.of(new Transaction(1, "2024-05-05", 84.4),
            new Transaction(1, "2024-05-05", 84.4),
            new Transaction(1, "2024-05-05", 4.4),
            new Transaction(2, "2024-04-04", 85));

//        List<Transaction> distinctList = transactions.stream().distinct().toList();
        List<Transaction> distinctList = transactions.stream()
                        .collect(Collectors.toMap(
                                Transaction::getAccountNo,
                                t-> t,
                                (existing, latest) -> latest
                        ))
                                .values()
                                        .stream().toList();

        System.out.println("distinctList :::"+distinctList);
    }
}

class Transaction {
    private int accountNo;
    private String date;
    private double amountTrans;

    public Transaction(int accountNo, String date, double amountTrans) {
        this.accountNo = accountNo;
        this.date = date;
        this.amountTrans = amountTrans;
    }

    // getters

    public int getAccountNo() {
        return accountNo;
    }

    public String getDate() {
        return date;
    }

    public double getAmountTrans() {
        return amountTrans;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction)) return false;
        Transaction t = (Transaction) o;
        return accountNo == t.accountNo
                && Double.compare(t.amountTrans, amountTrans) == 0
                && Objects.equals(date, t.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNo, date, amountTrans);
    }

    @Override
    public String toString() {
        return "Transaction{accountNo=" + accountNo + ", date='" + date + "', amountTrans=" + amountTrans + "}";
    }
}
