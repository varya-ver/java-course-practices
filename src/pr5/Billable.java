package pr5;

interface Billable {//интерфейс для выставления счетов

    void issueInvoice(); //например выставление счетов у дрона и у почты

    default void printCurrency() { //просто метод выводит на экран фразу
        System.out.println("[Валюта оплаты по умолчанию: Рубли]");
    }
}