public class Pessoa
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private int idade;
    private String nome;
    private String cpf;
    private float salario;

    
    public Pessoa()
    {
        idade = 0;
        nome = "";
        cpf = "";
        salario = 0.0f;
    }
    
    public void setSalario(float novoSalario){
        salario = novoSalario;
    }
    
    public float getSalario(){
        return salario; 
    }
    
    public String faixaSalarial(){
        if(salario < 759){
            return "Baixa Renda";
        } else if (salario >= 760 && salario <= 1412){
            return "Classe E";
        } else if (salario >= 1413 && salario <= 4236){
            return "Classe D";
        } else {
            return "Classe C";
        }
    }
    
    public void isAniversario(){
        idade = idade + 1;
    }
    
    public int isMeses(){
        return idade * 12;
    }
    
    public String classificacao(){
        if(idade <= 16){
            return "adolescente";
        } else if (idade > 16 && idade <= 20){
            return "Jovem";
        }else if(idade > 20 && idade <= 40){
            return "Adulto";
        }else{
            return "Melhor idade";
        }
    
    }
    
    public void setCpf(String novo_cpf){
        cpf = novo_cpf;
    }
    
    public String getcpf(){
        return cpf;
    }
    
    public void setNome(String novo_nome){
        nome = novo_nome;
    }
    
    public void setIdade(int nova_idade){
        idade = nova_idade;
    }
    
    public String isVotante(){
        if(idade >= 18){
            return "Vota";        
        }else{
            return "Não Vota!";
        }
    }
    
    public String getNome(){
        return nome;
    }
    
    public int getIdade(){
        return idade;
    }
    
    public void exibirDados()
    {
        System.out.println("Dados das pessoas: ");
        System.out.println("Idade: " + idade);
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }
    
    
}







 