/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import java.util.Random;

/**
 *
 * @author ashvi
 */
public class InvoiceNumberGenerator {
    private static final Random RANDOM = new Random();
    public static String generateInvoiceNumber(){
        StringBuilder invoiceNumber=new StringBuilder("HO");
        int length=6;
        for (int i=0; i<length; i++){
            invoiceNumber.append(RANDOM.nextInt(10));
        }
        return invoiceNumber.toString();
    }
}
