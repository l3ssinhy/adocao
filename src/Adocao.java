public class Adocao {

    private String nome;
    private String idade;
    private Enum tipo;
    private String raca;
    private String endereco;
    private int telefone;

    public Adocao(){}

    public Adocao(String nome, String idade, Enum tipo, String raca, String endereco, int telefone) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.raca = raca;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdade() {
        return idade;
    }
    public void setIdade(String idade) {
        this.idade = idade;
    }

    public Enum getTipo() {
        return tipo;
    }
    public void setTipo(Enum tipo) {
        this.tipo = tipo;
    }

    public String getRaca() {
        return raca;
    }
    public void setRaca(String raça) {
        this.raca = raça;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getTelefone() {
        return telefone;
    }
    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Adocao{" +
                "nome='" + nome + '\'' +
                ", idade='" + idade + '\'' +
                ", tipo=" + tipo +
                ", raca='" + raca + '\'' +
                ", endereco='" + endereco + '\'' +
                ", telefone=" + telefone +
                '}';
    }


}