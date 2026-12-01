package model;

public class ProprietarioModel {

    private String nome;
    private String telefone;



    public ProprietarioModel(){}

    public ProprietarioModel(String nome, String telefone){

        setTelefone(telefone);
        setNome(nome);



    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isBlank()){

            System.out.println("Erro: Nome deve ser preenchido.");
            return;
        }
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if(telefone == null || telefone.isBlank()){

            System.out.println("Erro: Telefone deve ser preenchido.");
            return;

        }
        this.telefone = telefone;
    }

    public void imprimeProprietario(){
        System.out.println("========Proprietario========");
        System.out.println("Nome: " + getNome());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("============================");
    }
}
