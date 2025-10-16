package ex01;
import javax.swing.JOptionPane;

public class Pessoa {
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

    public void cadastrarPessoa() {
        idPessoa = Integer.parseInt(JOptionPane.showInputDialog("Seu número de identificação:"));
        nome = JOptionPane.showInputDialog("Qual o seu nome?");
    }
}

Classe Funcionário
package ex01;
import javax.swing.JOptionPane;

public class Funcionario extends Pessoa {
    private String cargo;
    private float salario;

    public Funcionario() {
        cargo = "";
        salario = 0.0f;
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

package ex01;

public class Principal {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        Funcionario f = new Funcionario();

        p.cadastrarPessoa();
        f.cadastrarFuncionario();

        JOptionPane.showMessageDialog("Pessoa cadastrada: " + p.getIdPessoa() + " - " + p.nome);
        JOptionPane.ShowMessageDialog("Funcionário: " + f.getCargo() + " - R$ " + f.getSalario());
    }
}

Escreva uma classe do seu interesse: 
Deve ter pelo menos: 
-UM atributo não ponteiro;
-um ponteiro ;
-um construtor e destruidor;
-um outro método;
-um membro privado; 
-um membro público;
-Usar a classe na função principal.