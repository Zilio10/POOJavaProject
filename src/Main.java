import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Pegando as informações
        String codigoTurma = JOptionPane.showInputDialog("Digite o código da turma:");
        String nomeTurma = JOptionPane.showInputDialog("Digite o nome da turma:");
        int qtdVagas = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de vagas:"));
        int qtdMatriculados = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de alunos matriculados:"));

        // Criando Objeto
        Turma turma = new Turma(codigoTurma, nomeTurma, qtdVagas, qtdMatriculados);
        turma.setQtdVagas(qtdVagas);
        turma.setQtdMatriculados(qtdMatriculados);

        // Exibindo
        JOptionPane.showMessageDialog(null, "Turma:\nCódigo: " + turma.getCodigoTurma() +
                "\nNome: " + turma.getNomeTurma() + "\nVagas: " + turma.getQtdVagas() +
                "\nMatriculados: " + turma.getQtdMatriculados());

        // Pegando as informações
        String codigoCurso = JOptionPane.showInputDialog("Digite o código do curso:");
        String nomeCurso = JOptionPane.showInputDialog("Digite o nome do curso:");

        // Criando Objeto
        Curso curso = new Curso(codigoCurso, nomeCurso);

        JOptionPane.showMessageDialog(null, "Curso:\nCódigo: "+curso.getCodigoCurso()+"\nNome: "+curso.getNomeCurso());
    }
}
