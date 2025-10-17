
//Classe Funcionário
package ex01;
import javax.swing.JOptionPane;

public class Funcionario extends Pessoa {
    private String cargo;
    private float salario;

    public Funcionario() {
        cargo = "";
        salario = 0.0f;
	JOptionPane.showMessageDialog(null,"Funcionário Criado!");
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }


    public void cadastrarFuncionario() {
        cargo = JOptionPane.showInputDialog("Qual é seu cargo?");
        salario = Float.parseFloat(JOptionPane.showInputDialog("Qual é o seu salário (R$)?"));
    }
}

