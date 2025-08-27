import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GerenciadorDeTarefas {
    Scanner scanner = new Scanner(System.in);
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(String descricao){
        //*.add adiciona uma nova classe Tarefa na List tarefas */
        tarefas.add(new Tarefa(descricao));
    }

    public void listarTarefa(){
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa registrada");
        } else {
            for (int i = 0; i < tarefas.size(); i++){
                System.out.println((i + 1) + "." + tarefas.get(i));
            }
        }
    }
    
    public void removerTarefa(int indice){
        if (indice >= 0 && indice < tarefas.size()) {   
        } else {
            
        }
    }

    
}
