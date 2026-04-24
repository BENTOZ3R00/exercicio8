
import javax.swing.JOptionPane;
public class Principal {

    public static void main(String[] args) {
        
        int A = Integer.parseInt(JOptionPane.showInputDialog("digite o primeiro numero inteiro:"));
        int B = Integer.parseInt(JOptionPane.showInputDialog("digite o segundo numero inteiro:"));
        int soma = A + B;
        JOptionPane.showMessageDialog(null,"A Soma desses numeros inteiros e = \n" + soma);
        
    }
    
}
