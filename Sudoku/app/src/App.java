import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int tabuleiro[][] = new int[9][9];

        //número de jogadores com os nomes dos jogadores
        System.out.println("Digite o número de pessoas que vão jogar: ");
        int numeJogadores = sc.nextInt();
        String nomes[] = new String[numeJogadores];
        if(numeJogadores > 0){
            for(int cont = 0; cont < numeJogadores; cont++){
                System.out.println("Digite o nome do jogador(a): ");
                nomes[cont] = sc.next();
            }

            //game
            System.out.println(tabuleiro[0][0] + "|" + tabuleiro[1][0] + "|" + tabuleiro[2][0] + "   |   " + tabuleiro[3][0] + "|" + tabuleiro[4][0] + "|" + tabuleiro[5][0] + "   |   " + tabuleiro[6][0] + "|" + tabuleiro[7][0] + "|" + tabuleiro[8][0] + "\n" + tabuleiro[0][1] + "|" + tabuleiro[1][1] + "|" + tabuleiro[2][1] + "   |   " + tabuleiro[3][1] + "|" + tabuleiro[4][1] + "|" + tabuleiro[5][1] + "   |   " + tabuleiro[6][1] + "|" + tabuleiro[7][1] + "|" + tabuleiro[8][1] + "\n" + tabuleiro[0][2] + "|" + tabuleiro[1][2] + "|" + tabuleiro[2][2] + "   |   " + tabuleiro[3][2] + "|" + tabuleiro[4][2] + "|" + tabuleiro[5][2] + "   |   " + tabuleiro[6][2] + "|" + tabuleiro[7][2] + "|" + tabuleiro[8][2] + "\n" + "-----------------------------\n" + tabuleiro[0][3] + "|" + tabuleiro[1][3] + "|" + tabuleiro[2][3] + "   |   " + tabuleiro[3][3] + "|" + tabuleiro[4][3] + "|" + tabuleiro[5][3] + "   |   " + tabuleiro[6][3] + "|" + tabuleiro[7][3] + "|" + tabuleiro[8][3] + "\n" + tabuleiro[0][4] + "|" + tabuleiro[1][4] + "|" + tabuleiro[2][4] + "   |   " + tabuleiro[3][4] + "|" + tabuleiro[4][4] + "|" + tabuleiro[5][4] + "   |   " + tabuleiro[6][4] + "|" + tabuleiro[7][4] + "|" + tabuleiro[8][4] + "\n" + tabuleiro[0][5] + "|" + tabuleiro[1][5] + "|" + tabuleiro[2][5] + "   |   " + tabuleiro[3][5] + "|" + tabuleiro[4][5] + "|" + tabuleiro[5][5] + "   |   " + tabuleiro[6][5] + "|" + tabuleiro[7][5] + "|" + tabuleiro[8][5] + "\n" + "-----------------------------\n" + tabuleiro[0][6] + "|" + tabuleiro[1][6] + "|" + tabuleiro[2][6] + "   |   " + tabuleiro[3][6] + "|" + tabuleiro[4][6] + "|" + tabuleiro[5][6] + "   |   " + tabuleiro[6][6] + "|" + tabuleiro[7][6] + "|" + tabuleiro[8][6] + "\n" + tabuleiro[0][7] + "|" + tabuleiro[1][7] + "|" + tabuleiro[2][7] + "   |   " + tabuleiro[3][7] + "|" + tabuleiro[4][7] + "|" + tabuleiro[5][7] + "   |   " + tabuleiro[6][7] + "|" + tabuleiro[7][7] + "|" + tabuleiro[8][7] + "\n" + tabuleiro[0][8] + "|" + tabuleiro[1][8] + "|" + tabuleiro[2][8] + "   |   " + tabuleiro[3][8] + "|" + tabuleiro[4][8] + "|" + tabuleiro[5][8] + "   |   " + tabuleiro[6][8] + "|" + tabuleiro[7][8] + "|" + tabuleiro[8][8] + "\n");
            for(int numeDejogadores = 0; numeDejogadores < numeJogadores; numeDejogadores++){
                for(int cont = 0; cont < 9; cont++){
                    for(int cont1 = 0; cont1 < 9; cont1++){
                        System.out.println("Vez de " + nomes[numeDejogadores]);
                        System.out.println("Digite um número de 1 a 9: ");
                        int sdkNume = sc.nextInt();
                        if(sdkNume >= 1 && sdkNume <= 9){
                            tabuleiro[cont1][cont] = sdkNume;
                            System.out.println(nomes[numeDejogadores] + ": " + sdkNume);
                        } else{
                            System.out.println("Digite um numero possivel");
                            cont1--;
                        }
                        System.out.println(tabuleiro[0][0] + "|" + tabuleiro[1][0] + "|" + tabuleiro[2][0] + "   |   " + tabuleiro[3][0] + "|" + tabuleiro[4][0] + "|" + tabuleiro[5][0] + "   |   " + tabuleiro[6][0] + "|" + tabuleiro[7][0] + "|" + tabuleiro[8][0] + "\n" + tabuleiro[0][1] + "|" + tabuleiro[1][1] + "|" + tabuleiro[2][1] + "   |   " + tabuleiro[3][1] + "|" + tabuleiro[4][1] + "|" + tabuleiro[5][1] + "   |   " + tabuleiro[6][1] + "|" + tabuleiro[7][1] + "|" + tabuleiro[8][1] + "\n" + tabuleiro[0][2] + "|" + tabuleiro[1][2] + "|" + tabuleiro[2][2] + "   |   " + tabuleiro[3][2] + "|" + tabuleiro[4][2] + "|" + tabuleiro[5][2] + "   |   " + tabuleiro[6][2] + "|" + tabuleiro[7][2] + "|" + tabuleiro[8][2] + "\n" + "-----------------------------\n" + tabuleiro[0][3] + "|" + tabuleiro[1][3] + "|" + tabuleiro[2][3] + "   |   " + tabuleiro[3][3] + "|" + tabuleiro[4][3] + "|" + tabuleiro[5][3] + "   |   " + tabuleiro[6][3] + "|" + tabuleiro[7][3] + "|" + tabuleiro[8][3] + "\n" + tabuleiro[0][4] + "|" + tabuleiro[1][4] + "|" + tabuleiro[2][4] + "   |   " + tabuleiro[3][4] + "|" + tabuleiro[4][4] + "|" + tabuleiro[5][4] + "   |   " + tabuleiro[6][4] + "|" + tabuleiro[7][4] + "|" + tabuleiro[8][4] + "\n" + tabuleiro[0][5] + "|" + tabuleiro[1][5] + "|" + tabuleiro[2][5] + "   |   " + tabuleiro[3][5] + "|" + tabuleiro[4][5] + "|" + tabuleiro[5][5] + "   |   " + tabuleiro[6][5] + "|" + tabuleiro[7][5] + "|" + tabuleiro[8][5] + "\n" + "-----------------------------\n" + tabuleiro[0][6] + "|" + tabuleiro[1][6] + "|" + tabuleiro[2][6] + "   |   " + tabuleiro[3][6] + "|" + tabuleiro[4][6] + "|" + tabuleiro[5][6] + "   |   " + tabuleiro[6][6] + "|" + tabuleiro[7][6] + "|" + tabuleiro[8][6] + "\n" + tabuleiro[0][7] + "|" + tabuleiro[1][7] + "|" + tabuleiro[2][7] + "   |   " + tabuleiro[3][7] + "|" + tabuleiro[4][7] + "|" + tabuleiro[5][7] + "   |   " + tabuleiro[6][7] + "|" + tabuleiro[7][7] + "|" + tabuleiro[8][7] + "\n" + tabuleiro[0][8] + "|" + tabuleiro[1][8] + "|" + tabuleiro[2][8] + "   |   " + tabuleiro[3][8] + "|" + tabuleiro[4][8] + "|" + tabuleiro[5][8] + "   |   " + tabuleiro[6][8] + "|" + tabuleiro[7][8] + "|" + tabuleiro[8][8] + "\n");
                    }
                    //Verificando se esta correto
                    //linha
                    if(linha(tabuleiro) == 1){
                        System.out.println(nomes[numeDejogadores] + ": " + "Errado!!!");
                    } else if(coluna(tabuleiro) == 1){
                        System.out.println(nomes[numeDejogadores] + ": " + "Errado!!!");
                    } else if(gp3(tabuleiro) == 1){
                        System.out.println(nomes[numeDejogadores] + ": " + "Errado!!!");
                    } else{
                        System.out.println(nomes[numeDejogadores] + ": " + "Correto!!!");
                    }
                }      
            }
        }
    }
    public static int linha(int matriz[][]){
        int lineIgual[] = new int[9];
        int erro = 0;
        for(int cont = 0; cont < 9; cont++){
            lineIgual[cont] = matriz[cont][0];
        }
        Arrays.sort(lineIgual);
        for(int cont = 0; cont < 9; cont++){
            for(int cont1 = 0; cont1 < 9; cont1++){
                if(lineIgual[cont] == lineIgual[cont1]){
                    erro = 1;
                }
            }
        }
        return erro;
    }
    public static int coluna(int matriz[][]){
        int coluneIgual[] = new int[9];
        int erro = 0;
        for(int cont = 0; cont < 9; cont++){
            coluneIgual[cont] = matriz[0][cont];
        }
        Arrays.sort(coluneIgual);
        for(int cont = 0; cont < 9; cont++){
            for(int cont1 = 0; cont1 < 9; cont1++){
                if(coluneIgual[cont] == coluneIgual[cont1]){
                    erro = 1;
                }
            }
        }
        return erro;
    }
    public static int gp3(int matriz[][]){
        int erro = 0;
        int lineIgual[] = new int[3];
        int coluneIgual[] = new int[3];
        int local = 0;
        for(int cont = 0; cont > 9; cont++){
            switch(cont){
                case 0:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        lineIgual[cont1] = matriz[cont1][0];
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        coluneIgual[cont1] = matriz[0][cont1];
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 1:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        coluneIgual[cont1] = matriz[0][cont1];
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 2:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        coluneIgual[cont1] = matriz[0][cont1];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 3:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        lineIgual[cont1] = matriz[cont1][0];
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 4:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 5:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 6:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        lineIgual[cont1] = matriz[local][0];
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 7:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 3;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
                case 8:
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        lineIgual[cont1] = matriz[local][0];
                        local++;
                    }
                    Arrays.sort(lineIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(lineIgual[cont1] == lineIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        local = 6;
                        coluneIgual[cont1] = matriz[0][local];
                        local++;
                    }
                    Arrays.sort(coluneIgual);
                    for(int cont1 = 0; cont1 < 3; cont1++){
                        for(int cont2 = 0; cont2 < 3; cont2++){
                            if(coluneIgual[cont1] == coluneIgual[cont2]){
                                erro = 1;
                            }
                        }
                    }
                    break;
            }
        }
        return erro;
    }
}
