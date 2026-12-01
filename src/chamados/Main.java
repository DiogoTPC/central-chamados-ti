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

            if (chamadoEncontrado.getStatus()==Status.CONCLUIDO){
                System.out.println("Não é possível alterar um chamado concluído");
            } else {
                System.out.println("Chamado encontrado! " + chamadoEncontrado.getTitulo());
                System.out.println("Escolha a nova prioridade do chamado: ");
                System.out.println("1 - Baixa");
                System.out.println("2 - Media");
                System.out.println("3 - Alta");
                int altPrioridade = entrada.nextInt();


                    while (!(altPrioridade==1 || altPrioridade==2 || altPrioridade==3)){
                        System.out.println("Digite um número válido");
                        altPrioridade= entrada.nextInt();
                }

                switch (altPrioridade){
                    case 1:
                        chamadoEncontrado.setPrioridade(Prioridade.BAIXA);
                        break;
                    case 2:
                        chamadoEncontrado.setPrioridade(Prioridade.MEDIA);
                        break;
                    case 3:
                        chamadoEncontrado.setPrioridade(Prioridade.ALTA);
                        break;
                }


                System.out.println("Escolha o novo status do chamado: ");
                System.out.println("1 - Aberto");
                System.out.println("2 - Em andamento");
                System.out.println("3 - Concluído");
                int altStatus = entrada.nextInt();

                while (!(altStatus==1 || altStatus==2 || altStatus==3)){
                    System.out.println("Digite um número válido");
                    altStatus= entrada.nextInt();
                }

                switch (altStatus){
                    case 1:
                        chamadoEncontrado.setStatus(Status.ABERTO);
                        break;
                    case 2:
                        chamadoEncontrado.setStatus(Status.EM_ANDAMENTO);
                        break;
                    case 3:
                        chamadoEncontrado.setStatus(Status.CONCLUIDO);
                        break;
                }


            System.out.println("Chamado atualizado");
                System.out.println("ID: "+chamadoEncontrado.getId());
                System.out.println("Título: "+chamadoEncontrado.getTitulo());
                System.out.println("Descrição: "+chamadoEncontrado.getDescricao());
                System.out.println("Prioridade: "+chamadoEncontrado.getPrioridade());
                System.out.println("Status: "+chamadoEncontrado.getStatus());
                System.out.println("Categoria: "+chamadoEncontrado.getCategoria());

            }
        } else {
            System.out.println("Chamado não encontrado");
        }

        entrada.close();
    }

    }


