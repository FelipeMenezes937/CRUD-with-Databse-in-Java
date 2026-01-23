import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroRepository {
    private Connection conexao;
    public CadastroRepository() {
        conexao = FabricaConexao.getConexao();
    }

    public void salvar(Cadastro cadastro) {
        String nome =  cadastro.getNome();
        Integer idade = cadastro.getIdade();
        try{
            String adionaDados = "INSERT INTO public.tab_cadastro (nome, idade) VALUES(?, ?);";
            PreparedStatement pst = conexao.prepareStatement(adionaDados);
            pst.setString(1, nome);
            pst.setInt(2, idade);

            pst.execute();
            System.out.println("usuário: " + nome + " | idade: " + idade + " | cadastro realizado!");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void alterar(Cadastro cadastro, int id) {
        String nome = cadastro.getNome();
        Integer idade = cadastro.getIdade();

        try{
            String adicionaDados = "UPDATE public.tab_cadastro SET nome=?, idade=? WHERE id=?;";
            PreparedStatement pst = conexao.prepareStatement(adicionaDados);
            pst.setString(1, nome);
            pst.setInt(2, idade);
            pst.setInt(3, id);

            pst.execute();
            System.out.println("id: " + id + " | usuário: " + nome + " | idade: " + idade + " | cadastro alterado");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void excluir(Integer id){
        try{
            String excluiDados = "DELETE FROM public.tab_cadastro WHERE id=?;";
            PreparedStatement pst = conexao.prepareStatement(excluiDados);
            pst.setInt(1, id);
            pst.execute();
            System.out.println("usuário de ID: " + id + " | removido com sucesso!");
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
    public List<Cadastro> listar(){
        List<Cadastro> lista = new ArrayList<>();
        try{
            String selecionaDados = "SELECT id, nome, idade FROM  public.tab_cadastro;";
            PreparedStatement pst = conexao.prepareStatement(selecionaDados);
            ResultSet resultado = pst.executeQuery();
            System.out.println(resultado);

                    while (resultado.next()) {
                        Integer id = resultado.getInt("id");

                        String nome = resultado.getString("nome");
                        Integer idade = resultado.getInt("idade");
                        Cadastro  cadastro = new Cadastro();

                        cadastro.setNome(nome);
                        cadastro.setIdade(idade);
                        cadastro.setId(id);

                        lista.add(cadastro);

                    }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
    public void buscar(){
        try{
            Scanner sc = new Scanner(System.in);
            System.out.println("digite um id para busca: ");
            int id = sc.nextInt();


            String queryBusca = "SELECT nome, idade FROM public.tab_cadastro WHERE id=?;";
            PreparedStatement pst = conexao.prepareStatement(queryBusca);
            pst.setInt(1, id);
            ResultSet resultado = pst.executeQuery();

            if (resultado.next()) {
            String nome =   resultado.getString("nome");
            int idade = resultado.getInt("idade");

            System.out.println("id buscado:  " + id + " | nome: " + nome + " | idade: " + idade);
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

}
