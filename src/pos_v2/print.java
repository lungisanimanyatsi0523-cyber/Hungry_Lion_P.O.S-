/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;
   import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JTable;
import javax.swing.JTextPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author TECH-LINK
 */
public class print {

    public static void printReceipt(JTable jTable, JTextPane printPane, String total, String subTotal, String tax, String change, String cashier) {
        printPane.setText("**********************HUNGRY LION**********************\n");

        printPane.setText(printPane.getText() + "Sishayi & Shozisa Rd, Mbabane\n");
        printPane.setText(printPane.getText() + "Tel: 00258-24041382\n");
        printPane.setText(printPane.getText() + "Fax: 00258-24041382\n");
        printPane.setText(printPane.getText() + "--------------------------------------------------------\n");
        printPane.setText(printPane.getText() + "Name\tDescription\tQuantity\tAmount\n");
        printPane.setText(printPane.getText() + "--------------------------------------------------------\n");

        DefaultTableModel model = (DefaultTableModel) jTable.getModel();
        int sum = 0;

        for (int i = 0; i < jTable.getRowCount(); i++) {
            String name = model.getValueAt(i, 0).toString();
            String desc = model.getValueAt(i, 1).toString();
            String qua = model.getValueAt(i, 2).toString();
            String amt = model.getValueAt(i, 3).toString();

            sum += Integer.parseInt(qua);

            printPane.setText(printPane.getText() + name + "\t" + desc + "\t" + qua + "\t" + amt + "\n");
        }

        printPane.setText(printPane.getText() + "--------------------------------------------------------\n");
        printPane.setText(printPane.getText() + "Total: " + sum + " items\t\t" + total + "\n");
        printPane.setText(printPane.getText() + "SubTotal: \t\t" + subTotal + "\n");
        printPane.setText(printPane.getText() + "Change: \t\tE " + change + "\n");
        printPane.setText(printPane.getText() + "Tax: \t\t" + tax + "%\n");
        printPane.setText(printPane.getText() + "--------------------------------------------------------\n");

        // Date and Time
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        
        printPane.setText(printPane.getText() + "Date: " + sdf.format(date) + "\tTime: " + timeFormat.format(date) + "\n");
        printPane.setText(printPane.getText() + "Cashier: " + cashier + "\n");
        printPane.setText(printPane.getText() + "--------------------------------------------------------\n");
        printPane.setText(printPane.getText() + "Thank you for choosing Hungry Lion\n");
        printPane.setText(printPane.getText() + "Please come again\n");
    }
}
    
