package model;

public class Veiculo {
    private String nomeProprietario;
    private String placaVeiculo;
    private int nivelCombustivel;

    public Veiculo(String nomeProprietario, String placaVeiculo, int nivelCombustivel) {
        this.setNomeProprietario(nomeProprietario);
        this.setPlacaVeiculo(placaVeiculo);
        this.nivelCombustivel = nivelCombustivel;
    }

    public void adicionarCombustivel(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade de combustivel deve ser maior que zero.");
            return;
        }
        this.nivelCombustivel += quantidade;
        System.out.println("Combustivel adicionado...");
        System.out.println("Combustivel atualizado: " + getNivelCombustivel());
    }

    public void gastarCombustivel(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade de combustivel deve ser maior que zero.");
            return;
        }
        if (quantidade > this.nivelCombustivel) {
            System.out.println("Combustivel insuficiente.");
            return;
        }
        this.nivelCombustivel -= quantidade;
        System.out.println("Combustivel gastando...");
        System.out.println("Combustivel atualizado: " + getNivelCombustivel());
    }

    public String getNomeProprietario() {
        return nomeProprietario;
    }

    public void setNomeProprietario(String nomeProprietario) {
        if (nomeProprietario == null || nomeProprietario.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do proprietario nao pode ser vazio.");
        }
        this.nomeProprietario = nomeProprietario;
    }

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public void setPlacaVeiculo(String placaVeiculo) {
        if (placaVeiculo == null || placaVeiculo.trim().isEmpty()) {
            throw new IllegalArgumentException("A placa do veiculo nao pode ser vazia.");
        }
        this.placaVeiculo = placaVeiculo;
    }

    public int getNivelCombustivel() {
        return nivelCombustivel;
    }
}
