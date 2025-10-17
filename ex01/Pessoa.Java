package ex01;
import javax.swing.JOptionPane;

public class Pessoa implements AutoCloseable {
    private int idPessoa;      
    public String nome;        

    public Pessoa() {
        idPessoa = 0;
        nome = "";
    }


    public int getIdPessoa() {
        return idPessoa;
    }

    public void setIdPessoa(int idPessoa) {
        this.idPessoa = idPessoa;
    }
	// isso é basicamente como uma classe destruidora
    @Override
    public void close(){
	    JOptionPane.showMessageDialog(null,"Pessoa/Funcionário"+ nome + "Destruída"); 
    }
    public void cadastrarPessoa() {
        idPessoa = Integer.parseInt(JOptionPane.showInputDialog("Seu número de identificação:"));
        nome = JOptionPane.showInputDialog("Qual o seu nome?");
    }
}
