public class Turma {
    private String codigoTurma; // Atributo privado
    private String nomeTurma; // Atributo privado
    private int qtdVagas; // Atributo privado
    private int qtdMatriculados; // Atributo privado

    public Turma(){ // Construtor vazio
        this.codigoTurma = "0001";
        this.nomeTurma = "3H";
        this.qtdVagas = 0;
        this.qtdMatriculados = 40;
    }

    public Turma(String codigoTurma, String nomeTurma, int qtdVagas, int qtdMatriculados){ // Construtor com passagem de parâmetros
        this.codigoTurma = codigoTurma;
        this.nomeTurma = nomeTurma;
        this.qtdVagas = qtdVagas;
        this.qtdMatriculados = qtdMatriculados;
    }

    //Getters e Setters
    public String getCodigoTurma(){
        return this.codigoTurma;
    }

    public void setCodigoTurma(String codigoTurma){
        this.codigoTurma = codigoTurma;
    }

    public String getNomeTurma(){
        return this.nomeTurma;
    }

    public void setNomeTurma(String nomeTurma){
        this.nomeTurma = nomeTurma;
    }

    public int getQtdVagas(){
        return this.qtdVagas;
    }

    public void setQtdVagas(int qtdVagas){
        if(qtdVagas<0){
            qtdVagas = 0;
        }
        this.qtdVagas = qtdVagas;

    }

    public int getQtdMatriculados(){
        return this.qtdMatriculados;
    }

    public void setQtdMatriculados(int qtdMatriculados){
        if(qtdMatriculados<0){
            qtdMatriculados = 0;
        }
        this.qtdMatriculados = qtdMatriculados;
    }
}