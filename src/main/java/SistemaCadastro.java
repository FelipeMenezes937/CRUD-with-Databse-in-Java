import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FabricaConexao.conectar();
        CadastroRepository repository = new CadastroRepository();
        System.out.println("---GERENCIAMENTO DE CADASTROS---");
        System.out.println("digite qual acao deseja fazer: \n1.Cadastrar usuário\n2.listar usuários\n3.editar usuário \n4.excluir usuário \n5.salvar");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("<---CRIAR USUÁRIO NOVO--->");
                System.out.println("Digite o nome para cadastro: ");
                String nomeEntrada = sc.next();

                System.out.println("Digite o idade para cadastro: ");
                Integer idadeEntrada = sc.nextInt();

                Cadastro cadastroSalvar = new Cadastro();
                cadastroSalvar.setNome(nomeEntrada);
                cadastroSalvar.setIdade(idadeEntrada);
                repository.salvar(cadastroSalvar);
                break;

            case 2:
                System.out.println("<---LISTAR TODOS OS USUARIOS--->");
                List<Cadastro> lista = repository.listar();
                for (Cadastro c : lista){
                    System.out.println("id: " + c.getId() + " | nome: " + c.getNome() + " | idade: " + c.getIdade());
                }
                break;
            case 3:
                System.out.println("<---EDITAR USUARIO--->");
                System.out.println("Digite id do usuário que deseja editar: ");
                Integer id = sc.nextInt();

                System.out.println("Digite o nome para cadastro: ");
                String nomeEntradaEditar = sc.next();

                System.out.println("Digite o idade para cadastro: ");
                Integer idadeEntradaEditar = sc.nextInt();


                Cadastro cadastroEditar = new Cadastro();

                cadastroEditar.setNome(nomeEntradaEditar);
                cadastroEditar.setIdade(idadeEntradaEditar);
                repository.alterar(cadastroEditar, id);
                break;

            case 4:
                System.out.println("<---EXCLUIR USUARIO--->");
                System.out.println("digite o id que deseja excluir");
                Integer idExcluir = sc.nextInt();
                repository.excluir(idExcluir);
                break;

        }
        System.out.println("deseja mais alguma coisa? \n1.Sim\n2.Não");
        int opcao2 = sc.nextInt();
        if (opcao2 == 1) {
            main(args);
        }else{
            System.out.println("encerrando programa...");
        }
    }
}
