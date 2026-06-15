public class Aluno {
    private String rmAluno; // Atributo privado
    private String nomeAluno; // Atributo privado

    public Aluno(){ // Construtor vazio
        this.rmAluno = "50220414";
        this.nomeAluno = "Henrique Biasoli Zilio";
    }

    public Aluno(String rmAluno, String nomeAluno){ // Construtor com passagem de parâmetros
        this.rmAluno = rmAluno;
        this.nomeAluno = nomeAluno;
    }

    //Getters e Setters
    public String getRmAluno(){
        return this.rmAluno;
    }

    public void setRmAluno(String rmAluno){
        this.rmAluno = rmAluno;
    }

    public String getNomeAluno(){
        return this.nomeAluno;
    }

    public void setNomeAluno(String nomeAluno){
        this.nomeAluno = nomeAluno;
    }
}
