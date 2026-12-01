package model;

public class MotoModel extends VeiculoModel{

    private Integer cilindradas;



    public MotoModel(){

        super();
    }

    public MotoModel(Integer codigo, String modelo, Integer ano, ProprietarioModel proprietario, Integer cilindradas){

        super(codigo,modelo,ano,proprietario);
        setCilindradas(cilindradas);
    }

    public Integer getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(Integer cilindradas) {
        if(cilindradas == null || cilindradas <=0){
            System.out.println("Erro: Cilindradas devem ser preenchidas e positivo");
            return;
        }

        this.cilindradas = cilindradas;
    }

    @Override
    public void imprimeVeiculo(){

        super.imprimeVeiculo();
        System.out.println("Cilindradas: " + getCilindradas());
        System.out.println("==============================");

    }
}
