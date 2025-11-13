public class Aluno{
    private int id;
    private String nome;
    private int idade;
    private String curso;

    public Aluno(int id, String nome, int idade, String curso){
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
    }

    public void exibirInfo(){
        System.out.println("ID: "+id+"| Nome: "+nome+"| Idade: "+idade+"| Curso: "+curso);
    }

    public int getId(){
        return id;
    }

    public void setCurso(String curso){
        this.curso = curso;
    }
}