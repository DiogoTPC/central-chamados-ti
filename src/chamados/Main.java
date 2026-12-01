package chamados;

public class Main {
    public static void main(String[] args){
    Chamado chamado1=new Chamado();
    chamado1.setTitulo("Computador quebrou");
    chamado1.setId(1);
    chamado1.setDescricao("Monitor não da vídeo");
    chamado1.setPrioridade(Prioridade.ALTA);
    chamado1.setStatus(Status.ABERTO);
    chamado1.setCategoria(Categoria.HARDWARE);

        System.out.println("ID: "+chamado1.getId());
        System.out.println("Título: "+chamado1.getTitulo());
        System.out.println("Descrição: "+chamado1.getDescricao());
        System.out.println("Prioridade: "+chamado1.getPrioridade());
        System.out.println("Status: "+chamado1.getStatus());
        System.out.println("Categoria: "+chamado1.getCategoria());

        Chamado chamado2=new Chamado();
        chamado2.setTitulo("Impressora quebrou");
        chamado2.setId(2);
        chamado2.setDescricao("Não imprimi");
        chamado2.setPrioridade(Prioridade.BAIXA);
        chamado2.setStatus(Status.CONCLUIDO);
        chamado2.setCategoria(Categoria.SOFTWARE);

        System.out.println("ID: "+chamado2.getId());
        System.out.println("Título: "+chamado2.getTitulo());
        System.out.println("Descrição: "+chamado2.getDescricao());
        System.out.println("Prioridade: "+chamado2.getPrioridade());
        System.out.println("Status: "+chamado2.getStatus());
        System.out.println("Categoria: "+chamado2.getCategoria());

    for (Prioridade p:Prioridade.values()){
        System.out.println(p);
    }
    for (Status p:Status.values()){
            System.out.println(p);
        }
    for (Categoria p:Categoria.values()){
            System.out.println(p);
        }
    }

    }


