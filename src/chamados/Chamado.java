package chamados;

public class Chamado {
    private int id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Status status;
    private Categoria categoria;




    public int getId() {
        return id;
    }
    public void  setId(int id){
        this.id=id;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao){
        this.descricao=descricao;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Prioridade getPrioridade(){
        return prioridade;
    }
    public void setPrioridade(Prioridade prioridade){
        this.prioridade=prioridade;
    }


    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
