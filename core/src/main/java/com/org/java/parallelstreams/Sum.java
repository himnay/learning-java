package com.org.java.parallelstreams;

/** Deliberately not thread-safe: SumClient uses it to show a lost update. */
public class Sum {

    private int total;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void performSum(int input){
        total+=input;
    }

}
