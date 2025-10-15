package com.solid.d.good;
import com.solid.i.Invoice;
import com.solid.i.good.GoodInvoicePrinter_I;


public class HtmlInvoicePrinter implements GoodInvoicePrinter_I {

    @Override
    public void print(Invoice invoice) {
        System.out.println("<html><body><h1>Invoice:" + invoice + "</h1></body></html>");
    }
}
