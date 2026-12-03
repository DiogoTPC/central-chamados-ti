package chamados;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner entrada = new Scanner(System.in);
    static void main() {
        ArrayList<Chamado> listaChamados = new ArrayList<>();


        int opcao = -1;
        int id = 1;
        while (opcao != 0) {

            menu();

            opcao = validar(0,5);

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar chamado");
                    Chamado chamado = new Chamado();
                    chamado.setId(id);
                    id++;

                    System.out.println("Digite o título: ");
                    String titulo = lerString();
                    chamado.setTitulo(titulo);

                    System.out.println("Digite a descrição: ");
                    String descricao = lerString();
                    chamado.setDescricao(descricao);

                    prioridade(chamado);

                    categoria(chamado);

                    chamado.setStatus(Status.ABERTO);

                    listaChamados.add(chamado);

                    break;
                case 2:
                    System.out.println("Listar chamados");

                    if (listaChamados.isEmpty()) {
                        System.out.println("Nenhum chamado cadastrado");
                    } else {
                        for (Chamado lista : listaChamados) {
                            exibirChamado(lista);
                        }
                    }

                    break;
                case 3:
                    System.out.println("Buscar Chamados");

                    Chamado chamadoEncontrado = buscarChamadoPorId(listaChamados);
                    if (chamadoEncontrado != null) {
                        exibirChamado(chamadoEncontrado);
                    } else {
                        System.out.println("Chamado não encontrado");
                    }

                    break;
                case 4:
                    System.out.println("Atualizar Chamado");

                    chamadoEncontrado = buscarChamadoPorId(listaChamados);

                    if (chamadoEncontrado == null) {
                        System.out.println("Chamado não encontrado");
                    } else if (chamadoEncontrado.getStatus() == Status.CONCLUIDO) {
                        System.out.println("Um chamado já concluído não pode ser atualizado");

                    } else {
                        System.out.println("Chamado econtrado - " + chamadoEncontrado.getTitulo());
                        System.out.println("Escolha o que atualizar");
                        System.out.println("1 - Prioridade");
                        System.out.println("2 - Categoria");
                        System.out.println("3 - Status");
                        int atualizar = validar(1,3);
                        switch (atualizar) {
                            case 1:
                                prioridade(chamadoEncontrado);
                                break;
                            case 2:
                                categoria(chamadoEncontrado);
                                break;
                            case 3:
                                status(chamadoEncontrado);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Finalizar Chamado");

                    chamadoEncontrado = buscarChamadoPorId(listaChamados);

                    if (chamadoEncontrado == null){
                        System.out.println("Chamado não encontrado");
                    }else if (chamadoEncontrado.getStatus()==Status.CONCLUIDO) {
                        System.out.println("Esse chamado já está finalizado");
                    } else {
                        System.out.println("Chamado concluído com sucesso!");
                        chamadoEncontrado.setStatus(Status.CONCLUIDO);
                    }

                    break;
                case 0:
                    System.out.println("Encerrando sistema");
                    break;
            }
        }

        entrada.close();
    }

    public static void menu(){
        System.out.println("---Central de Chamados---");
        System.out.println("1 - Cadastrar Chamado");
        System.out.println("2 - Listar Chamados");
        System.out.println("3 - Buscar Chamados");
        System.out.println("4 - Atualizar Chamado");
        System.out.println("5 - Finalizar Chamado");
        System.out.println("0 - Sair");
    }

    public static void prioridade(Chamado chamado){
        System.out.println("Escolha a prioridade: ");
        System.out.println("1 - Baixa");
        System.out.println("2 - Media");
        System.out.println("3 - Alta");

        int prioridade = validar(1,3);

        switch (prioridade) {
            case 1:
                chamado.setPrioridade(Prioridade.BAIXA);
                break;
            case 2:
                chamado.setPrioridade(Prioridade.MEDIA);
                break;
            case 3:
                chamado.setPrioridade(Prioridade.ALTA);
                break;
        }
    }

    public static void categoria(Chamado chamado){
        System.out.println("Escolha a categoria: ");
        System.out.println("1 - Hardware");
        System.out.println("2 - Software");
        System.out.println("3 - Rede");
        System.out.println("4 - Outro");

        int altCategoria = validar(1,4);

        switch (altCategoria) {
            case 1:
                chamado.setCategoria(Categoria.HARDWARE);
                break;
            case 2:
                chamado.setCategoria(Categoria.SOFTWARE);
                break;
            case 3:
                chamado.setCategoria(Categoria.REDE);
                break;
            case 4:
                chamado.setCategoria(Categoria.OUTROS);
                break;
        }
    }
    public static void status(Chamado chamado){
        System.out.println("Escolha o novo status do chamado: ");
        System.out.println("1 - Aberto");
        System.out.println("2 - Em andamento");
        System.out.println("3 - Concluído");

        int altStatus = validar(1,3);

        switch (altStatus) {
            case 1:
                chamado.setStatus(Status.ABERTO);
                break;
            case 2:
                chamado.setStatus(Status.EM_ANDAMENTO);
                break;
            case 3:
                chamado.setStatus(Status.CONCLUIDO);
                break;
        }
    }

    public static void exibirChamado(Chamado chamado) {
        System.out.println("ID: " + chamado.getId());
        System.out.println("Título: " + chamado.getTitulo());
        System.out.println("Descrição: " + chamado.getDescricao());
        System.out.println("Prioridade: " + chamado.getPrioridade());
        System.out.println("Status: " + chamado.getStatus());
        System.out.println("Categoria: " + chamado.getCategoria());
    }

    public static Chamado buscarChamadoPorId(ArrayList<Chamado> listaChamados) {
        System.out.println("Digite o ID do chamado: ");
        int buscaId = lerInt();
        for (Chamado busca : listaChamados) {
            if (buscaId == busca.getId()) {
                return busca;
            }
        }
        return null;
    }

    public static int validar(int min, int max){
        int opcao = lerInt();
        while (opcao<min||opcao>max){
            System.out.println("Escolha uma opção válida");
            opcao=lerInt();
        }
        return opcao;
    }
    public static int lerInt(){
        while (true){
            try{
                return Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Digite um número válido");
            }
        }
    }
    public static String lerString(){
        String texto = entrada.nextLine();
        while (texto.trim().isEmpty()){
            System.out.println("O campo não pode ficar vazio!");
            texto= entrada.nextLine();
        }
        return texto;
    }


}


