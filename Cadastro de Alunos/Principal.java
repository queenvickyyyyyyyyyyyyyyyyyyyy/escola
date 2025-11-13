public class Principal {
    public static void main(String[] args) {
        Escola escola = new Escola();
        
        Aluno a1 = new Aluno(101, "João Nono", 25, "TSI");
        Aluno a2 = new Aluno(102, "Maria Goto", 20, "TSI");
        Aluno a3 = new Aluno(103, "Doug Funny", 28, "TSI");
        Aluno a4 = new Aluno(104, "Paty Maionese", 25, "TSI");
        Aluno a5 = new Aluno(105, "Makita da Sliva", 456, "TSI");
        Aluno a6 = new Aluno(106, "Marta Mortinha", 24, "TSI");

        escola.addAluno(a1);
        escola.addAluno(a2);
        escola.addAluno(a3);
        escola.addAluno(a4);
        escola.addAluno(a5);
        escola.addAluno(a6);

        System.out.println("LISTA DOS ALUNOS:");
        escola.listarAlunos();
        System.out.println("");

        System.out.println("BUSCA POR ALUNOS:");
        Aluno buscado = escola.buscarPorId(105);
        if(buscado != null){
            buscado.exibirInfo();
        }
        System.out.println("");

        System.out.println("ATUALIZAÇÃO DE CURSO:");
        escola.atualizarCurso(104, "Medicina");
        System.out.println("");

        escola.removerAluno(101);

        System.out.println("LISTA DOS ALUNOS ATUALIZADA:");
        escola.listarAlunos();
        System.out.println("");

    }
}
