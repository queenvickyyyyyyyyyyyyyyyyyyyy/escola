public class Escola {
    private Aluno[] aluno;
    private int qtd;

    public Escola(){
        aluno = new Aluno[20];
        qtd = 0;
    }

    public void addAluno(Aluno a){
        if(qtd < aluno.length){
            aluno[qtd] = a;
            qtd++;
        }
    }

    public void listarAlunos(){
        for(int i = 0; i < qtd; i++){
            if(aluno[i] != null){
                aluno[i].exibirInfo();
            }
        }
    }

    public Aluno buscarPorId(int id){
        for(int i = 0; i < qtd; i++){
            if(aluno[i] != null && aluno[i].getId() == id){
                aluno[i].exibirInfo();
                return aluno[i];
            }
        }
        return null;
    }

    public void removerAluno(int id){
        for(int i = 0; i < qtd; i++){
            if(aluno[i] != null && aluno[i].getId() == id){
                for(int j = i; j < qtd - 1; j++){
                    aluno[j] = aluno[j + 1];
                }
                aluno[qtd - 1] = null;
                qtd--;
                break;
            }
        }
    }

    public void atualizarCurso(int id, String novoCurso){
        for(int i = 0; i < qtd; i++){
            if(aluno[i] != null && aluno[i].getId() == id){
                aluno[i].setCurso(novoCurso);
                break;
            }
        }
    }
}
