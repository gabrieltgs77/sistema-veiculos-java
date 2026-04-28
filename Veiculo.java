public class Veiculo {

    String modelo;
    String marca;
    int ano;
    String cor;
    double preco;
    double quilometragem;
    String status;

    public Veiculo(String modelo, String marca, int ano, String cor,
                   double preco, double quilometragem, String status) {

        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.cor = cor;
        this.preco = preco;
        this.quilometragem = quilometragem;
        this.status = status;
    }

    public void exibirDados() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("Preço: " + preco);
        System.out.println("KM: " + quilometragem);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}