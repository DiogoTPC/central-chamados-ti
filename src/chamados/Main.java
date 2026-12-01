package chamados;

public class Main {
    public static void main(String[] args){
    Chamado chamado1=new Chamado();
    chamado1.setTitulo("Computador quebrou");
    chamado1.setId(1);
    chamado1.setDescricao("Monitor não da vídeo");

        System.out.println(chamado1.getTitulo() + chamado1.getDescricao() + chamado1.getId());

        Chamado chamado2=new Chamado();
        chamado2.setTitulo("Impressora quebrou");
        chamado2.setId(2);
        chamado2.setDescricao("Não imprimi");

        System.out.println(chamado2.getTitulo() + chamado2.getDescricao() + chamado2.getId());
    }

    }


