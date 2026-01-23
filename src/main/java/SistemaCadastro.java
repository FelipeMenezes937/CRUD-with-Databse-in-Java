import java.util.List;
import java.util.Scanner;

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FabricaConexao.conectar();
        CadastroRepository repository = new CadastroRepository();

//        System.out.println("Digite o nome para cadastro: ");
//        String nomeEntrada = sc.nextLine();
//        System.out.println("Digite o idade para cadastro: ");
//        Integer idadeEntrada = sc.nextInt();
//
//        Cadastro cadastro = new Cadastro();
//        cadastro.setNome(nomeEntrada);
//        cadastro.setIdade(idadeEntrada);

         //repository.salvar(cadastro);
        // repository.excluir(1);
        //repository.alterar(cadastro, 5);
//        List<Cadastro> lista = repository.listar();
//        for (Cadastro cadastro : lista){
//            System.out.println("id: " + cadastro.getId() + " | nome: " + cadastro.getNome() + " | idade: " + cadastro.getIdade());
//        }


        repository.buscar();
    }
}
