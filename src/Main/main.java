package Main;

import model.Veiculo;

public class main {
    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo("joao", "H@AG#", 0);
        System.out.println("Combustivel atualizado: " + veiculo.getNivelCombustivel());

        veiculo.adicionarCombustivel(200);
        veiculo.gastarCombustivel(50);

        System.out.println("Dono: " + veiculo.getNomeProprietario() + " | Placa: " + veiculo.getPlacaVeiculo() + " | Gasolina: " + veiculo.getNivelCombustivel());
    }
}
