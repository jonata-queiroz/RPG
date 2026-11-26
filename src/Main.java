import java.util.Scanner;

        public class Main {
            public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                ArvorePersonagens arvore = new ArvorePersonagens();

                int opcao;

                do {
                    System.out.println("\n===== MENU RPG =====");
                    System.out.println("1 - Cadastrar");
                    System.out.println("2 - Buscar");
                    System.out.println("3 - Listar");
                    System.out.println("4 - Excluir");
                    System.out.println("5 - Buscar por nível");
                    System.out.println("6 - Percursos");
                    System.out.println("0 - Sair");
                    System.out.print("Escolha: ");

                    opcao = sc.nextInt();
                    sc.nextLine();

                    switch (opcao) {

                        case 1:
                            System.out.print("ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Nome: ");
                            String nome = sc.nextLine();

                            System.out.print("Nivel: ");
                            int nivel = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Classe: ");
                            String classe = sc.nextLine();

                            Personagem p = new Personagem(id, nome, nivel, classe);
                            arvore.inserir(p);

                            System.out.println("Personagem cadastrado!");
                            break;

                        case 2:
                            System.out.print("Digite o ID: ");
                            id = sc.nextInt();

                            Personagem encontrado = arvore.buscar(id);

                            if (encontrado != null) {
                                System.out.println(encontrado);
                            } else {
                                System.out.println("Personagem não encontrado.");
                            }
                            break;

                        case 3:
                            arvore.listarPersonagens();
                            break;

                        case 4:
                            System.out.print("Digite o ID para excluir: ");
                            id = sc.nextInt();

                            if (arvore.buscar(id) != null) {
                                arvore.excluir(id);
                            } else {
                                System.out.println("Personagem não encontrado.");
                            }
                            break;

                        case 5:
                            System.out.print("Digite o nivel: ");
                            nivel = sc.nextInt();

                            arvore.buscarPorNivel(nivel);
                            break;

                        case 6:
                            arvore.percursos();
                            break;

                        case 0:
                            System.out.println("Saindo...");
                            break;

                        default:
                            System.out.println("Opcao invalida!");
                    }

                } while (opcao != 0);

                sc.close();
            }
        }