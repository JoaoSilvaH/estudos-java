import controller.VeiculoController;
import model.CarroModel;
import model.MotoModel;
import model.ProprietarioModel;
import model.VeiculoModel;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            ProprietarioModel p1 = new ProprietarioModel("Joao","679998895777");
            ProprietarioModel p2 = new ProprietarioModel("Maria"," ");

            VeiculoController controller = new VeiculoController();

            controller.imprimeVetVeiculo();

            CarroModel c1 = new CarroModel(100,"Esportivo",2020,p1,4);
            MotoModel m1 = new MotoModel(200,"Street",2020,null,160);
            MotoModel m2 = new MotoModel(100,"Scoter",2025,p1,150);

            VeiculoModel v1 = new VeiculoModel(-400," ",-2010,p2);

            controller.insereVeiculo(c1);
            controller.insereVeiculo(m1);
            controller.insereVeiculo(m2);

            controller.imprimeVetVeiculo();



            controller.insereVeiculo(null);
            controller.insereVeiculo(v1);


        c1.setAno(0);
        c1.setQuantidadePortas(-4);
        c1.setModelo(" ");
        c1.setCodigo(200);

        c1.imprimeVeiculo();



        controller.buscarVeiculoPorCodigo(200);

        controller.buscarVeiculoPorCodigo(999);

        controller.atualizaProprietarioPorCodigo(p1,200);

        m1.imprimeVeiculo();

        controller.atualizaProprietarioPorCodigo(p2,200);
        m1.imprimeVeiculo();


        controller.atualizaProprietarioPorCodigo(p1,999);

    }
}