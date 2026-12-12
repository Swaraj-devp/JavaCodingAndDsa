package com.nt.Day03;

public class A08PerfectNumberOrnot {

    public static void main(String[] args) {

        int num = 28;
        int sum = 1;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) {

                sum += i;

                if (i != num / i) {
                    sum += num / i;
                }
            }
        }

        if (num > 1 && sum == num) {
            System.out.println(num + " is a Perfect Number");
        } else {
            System.out.println(num + " is not a Perfect Number");
        }
    }
}