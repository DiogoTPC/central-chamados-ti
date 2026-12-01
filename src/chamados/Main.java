package chamados;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ArrayList<Chamado> listaChamados = new ArrayList<>();

        Scanner entrada = new Scanner(System.in);

    Chamado chamado1=new Chamado();
    chamado1.setTitulo("Computador quebrou");
    chamado1.setId(1);
    chamado1.setDescricao("Monitor não da vídeo");
    chamado1.setPrioridade(Prioridade.ALTA);
    chamado1.setStatus(Status.ABERTO);
    chamado1.setCategoria(Categoria.HARDWARE);

    listaChamados.add(chamado1);




        Chamado chamado2=new Chamado();
        chamado2.setTitulo("Impressora quebrou");
        chamado2.setId(2);
        chamado2.setDescricao("Não imprimi");
        chamado2.setPrioridade(Prioridade.BAIXA);
        chamado2.setStatus(Status.CONCLUIDO);
        chamado2.setCategoria(Categoria.SOFTWARE);

        listaChamados.add(chamado2);


        for (Chamado chamado : listaChamados){
            System.out.println("ID: "+chamado.getId());
            System.out.println("Título: "+chamado.getTitulo());
            System.out.println("Descrição: "+chamado.getDescricao());
            System.out.println("Prioridade: "+chamado.getPrioridade());
            System.out.println("Status: "+chamado.getStatus());
            System.out.println("Categoria: "+chamado.getCategoria());
        }

        Chamado chamadoEncontrado = null;

        System.out.println("Digite o Id da chamada para buscar: ");
        int idBusca=entrada.nextInt();

        for (Chamado chamado : listaChamados){
            if (idBusca==chamado.getId()){
                chamadoEncontrado=chamado;
                break;
            }
        }
        if (chamadoEncontrado!=null){
            System.out.println("Chamado encontrado: "+chamadoEncontrado.getTitulo());
        } else {
            System.out.println("Chamado não encontrado");
        }

        entrada.close();
    }

    }


