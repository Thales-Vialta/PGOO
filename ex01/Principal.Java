package ex01;
import javax.swing.*;
public class Principal {
    public static void main(String[] args) {
	
	try(Pessoa p = new Pessoa();  Funcionario f = new Funcionario()){

        p.cadastrarPessoa();
        f.cadastrarFuncionario();

        JOptionPane.showMessageDialog("Pessoa cadastrada: " + p.getIdPessoa() + " - " + p.nome);
        JOptionPane.ShowMessageDialog("Funcionário: " + f.getCargo() + " - R$ " + f.getSalario());
        }//aqui é usado a classe destruidora feita lá em cima
    }
}

/*Escreva uma classe do seu interesse: 
Deve ter pelo menos: 
-UM atributo não ponteiro;
-um ponteiro ;
-um construtor e destruidor;
-um outro método;
-um membro privado; 
-um membro público;
-Usar a classe na função principal.*/