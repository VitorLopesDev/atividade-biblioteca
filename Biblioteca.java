import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    ArrayList<Livro> livros;
    ArrayList<Autor> autores;
    ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        autores = new ArrayList<>();
        emprestimos = new ArrayList<>();

        Autor autor1 = new Autor(1, "George Orwell");
        Autor autor2 = new Autor(2, "Machado de Assis");
        Autor autor3 = new Autor(3, "J.K. Rowling");
        Autor autor4 = new Autor(4, "Antoine de Saint-Exupéry");
        Autor autor5 = new Autor(5, "J.R.R. Tolkien");
        
        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);
        autores.add(autor4);
        autores.add(autor5);

        livros.add(new Livro(1, "1984", autor1));
        livros.add(new Livro(2, "A Revolução dos Bichos", autor1));
        livros.add(new Livro(3, "Dom Casmurro", autor2));
        livros.add(new Livro(4, "Memórias Póstumas de Brás Cubas", autor2));
        livros.add(new Livro(5, "Harry Potter e a Pedra Filosofal", autor3));
        livros.add(new Livro(6, "O Pequeno Príncipe", autor4));
        livros.add(new Livro(7, "O Senhor dos Anéis", autor5));
    }

    public void listarLivrosDisponiveis() {
        System.out.println("\n=== LIVROS DISPONÍVEIS ===");
        boolean temDisponivel = false;
        
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.disponivel) {
                System.out.println("ID: " + livro.id + " | Título: " + livro.titulo + " | Autor: " + livro.autor.nome);
                temDisponivel = true;
            }
        }
        
        if (!temDisponivel) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public Livro buscarLivroPorId(int id) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).id == id) {
                return livros.get(i);
            }
        }
        return null;
    }

    public void realizarEmprestimo(int idLivro, String nomeUsuario) {
        Livro livro = buscarLivroPorId(idLivro);
        
        if (livro == null) {
            System.out.println("\nLivro não encontrado!");
            return;
        }
        
        if (!livro.disponivel) {
            System.out.println("\nEste livro não está disponível para empréstimo.");
            return;
        }

        livro.disponivel = false;

        Emprestimo emprestimo = new Emprestimo(livro, nomeUsuario);
        emprestimos.add(emprestimo);

        System.out.println("\n=== EMPRÉSTIMO REALIZADO COM SUCESSO! ===");
        System.out.println("Livro: " + livro.titulo);
        System.out.println("Autor: " + livro.autor.nome);
        System.out.println("Usuário: " + nomeUsuario);
        System.out.println("Aproveite a leitura!");
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println(" BEM-VINDO À BIBLIOTECA MUNICIPAL ");
        
        while (continuar) {
            System.out.println("\nDeseja ver os livros disponíveis? (SIM/NAO)");
            System.out.print("Resposta: ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            
            if (resposta.equals("NAO") || resposta.equals("NÃO")) {
                // Lógica para NÃO
                System.out.println("\nObrigado por visitar a biblioteca!");
                System.out.println("Volte sempre! 📚");
                continuar = false;
                
            } else if (resposta.equals("SIM")) {
                // Lógica para SIM
                listarLivrosDisponiveis();
                
                System.out.print("\nDigite o ID do livro que deseja emprestar (ou 0 para voltar): ");
                int idLivro = scanner.nextInt();
                scanner.nextLine();
                
                if (idLivro == 0) {
                    continue;
                }
                
                System.out.print("Digite seu nome: ");
                String nomeUsuario = scanner.nextLine();
                
                realizarEmprestimo(idLivro, nomeUsuario);
                
            } else {
                System.out.println("\nResposta inválida! Por favor, digite SIM ou NAO.");
            }
        }
        
        scanner.close();
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.iniciar();
    }
}
