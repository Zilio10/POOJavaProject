public class Curso {
    private String codigoCurso; // Atributo privado
    private String nomeCurso; // Atributo privado


    public Curso(){ // Construtor vazio
        this.codigoCurso = "0001";
        this.nomeCurso = "Informática";
    }  

    public Curso(String codigoCurso, String nomeCurso){ // Construtor com passagem de parâmetros
        this.codigoCurso = codigoCurso;
        this.nomeCurso = nomeCurso;
    }
    
    // Getters e Setters
    public String getCodigoCurso(){
        return this.codigoCurso;
    }

    public void setCodigoCurso(String codigoCurso){
        this.codigoCurso = codigoCurso;
    }

    public String getNomeCurso(){
        return this.nomeCurso;
    }

    public void setNomeCurso(String nomeCurso){
        this.nomeCurso = nomeCurso;
    }

}

