package controller;

import model.ProprietarioModel;
import model.VeiculoModel;

import java.util.ArrayList;

public class VeiculoController {

    private ArrayList<VeiculoModel> vetVeiculo;



    public VeiculoController(){

        this.vetVeiculo = new ArrayList<>();

    }





    public void insereVeiculo(VeiculoModel veiculo){

        if(veiculo == null || veiculo.getCodigo() == null || veiculo.getModelo() == null || veiculo.getAno() == null){

            System.out.println("Erro: Veiculo com dados invalidos!");
            return;

        }

        if(veiculo.getProprietario() != null && (veiculo.getProprietario().getNome() == null || veiculo.getProprietario().getTelefone() == null)){

            System.out.println("Erro: Proprietario nao tem todas as informacoes preenchidas corretamente. Por favor preencher os campos solicitados!");
            return;
        }


        for(VeiculoModel veiculoAntigo : vetVeiculo){
            if(veiculoAntigo.getCodigo().equals(veiculo.getCodigo())){

                System.out.println("Mesmo codigo para veiculos diferentes!");
                return;
            }
        }
        vetVeiculo.add(veiculo);
        System.out.println("Veiculo inserido com sucesso!");
    }

    public void imprimeVetVeiculo(){


        if(vetVeiculo.isEmpty()){

            System.out.println("Lista vazia!");
            return;
        }

        for( VeiculoModel veiculo : vetVeiculo){

            veiculo.imprimeVeiculo();

        }
    }

    public void buscarVeiculoPorCodigo(Integer codigo){

        for(VeiculoModel veiculo : vetVeiculo){

            if(veiculo.getCodigo().equals(codigo)){


                veiculo.imprimeVeiculo();
                return;
            }
        }
        System.out.println("Veiculo nao encontrado");




    }

    public void atualizaProprietarioPorCodigo(ProprietarioModel proprietario, Integer codigo){

        if(proprietario != null && (proprietario.getNome() == null || proprietario.getTelefone() == null)){

            System.out.println("Erro: Proprietario nao tem todas as informacoes preenchidas corretamente. Por favor preencher os campos solicitados!");
            return;
        }


        for(VeiculoModel veiculo : vetVeiculo){

            if(veiculo.getCodigo().equals(codigo)){

                veiculo.setProprietario(proprietario);
                System.out.println("Proprietario atualizado com sucesso!");
                return;
            }


        }
        System.out.println("Nenhum veiculo encontrado");

    }



    public void removerVeiculoPorCodigo(Integer codigo){

        for (VeiculoModel veiculo : vetVeiculo) {

            if(veiculo.getCodigo().equals(codigo)){

                vetVeiculo.remove(veiculo);
                System.out.println("Veiculo removido com sucesso!");
                return;
            }
        }

        System.out.println("Nenhum veiculo encontrado");

    }

}
