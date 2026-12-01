package model;

public class CarroModel extends VeiculoModel {

    private Integer quantidadePortas;




         public CarroModel(){

            super();
         }

         public CarroModel(Integer codigo, String modelo, Integer ano, ProprietarioModel proprietario, Integer quantidadePortas){

            super(codigo,modelo,ano,proprietario);
            setQuantidadePortas(quantidadePortas);

         }


    public Integer getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(Integer quantidadePortas) {
        if(quantidadePortas == null || quantidadePortas <=0){

            System.out.println("Erro: A quantidade de portas deve ser preenchida e positiva");
            return;
        }

        this.quantidadePortas = quantidadePortas;
    }


    @Override
    public void imprimeVeiculo(){


        super.imprimeVeiculo();
        System.out.println("Quantidade de Portas: " + getQuantidadePortas());

    }


}
