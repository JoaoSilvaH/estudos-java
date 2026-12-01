package model;

public class VeiculoModel {

    private Integer codigo;
    private String modelo;
    private Integer ano;
    private ProprietarioModel proprietario;



    public VeiculoModel(){

    };

    public VeiculoModel(Integer codigo, String modelo, Integer ano, ProprietarioModel proprietario){

        setProprietario(proprietario);
        setModelo(modelo);
        setAno(ano);
        setCodigo(codigo);
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        if(codigo == null ||codigo <=0){

            System.out.println("Erro: Codigo deve ser preenchido e positivo.");
            return;
        }

        if(this.codigo !=  null){

            System.out.println("Codigo nao pode ser alterado!");
            return;
        }


        this.codigo = codigo;
    }

    public String getModelo() {

        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo == null || modelo.isBlank()){

            System.out.println("Erro: Modelo deve ser preenchido.");
            return;
        }

        this.modelo = modelo;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        if(ano == null ||ano <=0){

            System.out.println("Erro:Ano deve ser preenchido e ser positivo.");
            return;
        }

        this.ano = ano;
    }

    public ProprietarioModel getProprietario() {
        return proprietario;
    }

    public void setProprietario(ProprietarioModel proprietario) {
        this.proprietario = proprietario;
    }

    public void imprimeVeiculo(){



        System.out.println("=========Veiculo==========");
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAno());

        if(proprietario == null){

            System.out.println("Proprietario nao existe.");

        }
        else {
            getProprietario().imprimeProprietario();
        }


    }

}
