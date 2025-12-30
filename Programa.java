import java.util.Random;
import java.util.Scanner;

// Classe principal chamado Programa
public class Programa {

    // Criando a variável de leitura sc 
    // Criando a variável de rand para números aleatórios
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    
    static int vidaHeroi;
    static int vidaMonstro; 

    /*
    é o método obrigatório que inicia o programa Java, acessível globalmente, 
    que pode ser executado sem criar objetos, não retorna nada, pode receber 
    argumentos externos, e permite que funções como Thread.sleep() sejam usadas sem necessidade de tratamento interno de exceção.
    */
    public static void main(String[] args)  throws InterruptedException{

        // array do tipo String chamada falas que guarda a introdução do game
        String[] falas = {
            "Enredo -  A jornada de Hot Dog",
            "Passando...",
            "Vindo de onde os olhos não conseguem alcançar com um som alto passando pelas montanhas e vales, pelo rios e florestas. Todos no mundo puderam ouvir uma voz que parecia um estrondo, que dizia:",
            "Contemplem seu novo mestre, Glozium...",
            "Demonstrativus potentiaaam!!",
            "O terror recaiu sobre as pessoas e o mundo foi tomado por uma neblina que",
            "provocou todo tipo de mazela. Alguns morreram, outros tornaram-se monstros, animais",
            "sofreram mutações. Mas após a dissolução dessa terrível onde mortífera, era possível ver",
            "em meio a neblina o que pareciam estátuas em pé, onde o som foi mais intenso...",
            "Agora...",
            "A província de Hospitalis é conhecida por seus médicos mágicos poderosos, que",
            "foram capazes de erradicar uma doença terrível lançada pelo grande vilão Glozium.",
            "Infelizmente, os hospitalienses não conseguem lidar com todo o poder de Glozium",
            "sozinhos e, por isso, a província depende de guerreiros estrangeiros para ajudá-los a se",
            "defender. A famosa Zerum Glozium é a principal Guilda do reino,  seus ferreiros",
            "desenvolvem  armas para os guerreiros capazes de travar embates contra as forças de ",
            "Glozium. Esses guerreiros escolhidos são chamados de Analyticaes di Glozium",
            "Para reduzir os impactos do monstro imortal Glozium, que ressurge a cada ano, a",
            "província de Hospitalis realiza um grande ritual chamado Ciclum Receitatus Hospitalis",
            "Essse Ritual pode dar a guerreiro condiçoes de destruir Glozium, reduzindo seu poder a",
            "zero Mesmo que não seja destruído, ele é sempre enfraquecido e somente recobra seus poderes no próximo ano",
            "Para que o ritual se concretizem, o guerreiro escolhido deve partir em uma jornada",
            "visitando quatro locais para obter os itens necessários. E Hot Dog parte nessa jornada..."
        };

        //está chamando uma função e enviando o array como parâmetro.
        imprimirFalas(falas);

        mostrarMenu();

    }
    /*
    Percorre cada elemento do array falas 
    A cada iteração, a variável fala recebe uma das frases
    É a forma mais simples e segura de percorrer um array quando você só precisa dos valores.
    Thread.sleep faz suspender, dar uma pausa entre falas
    Se houver um erro durante a pausa, ele exibe, o Try Catch trata essa exceção
    */
    public static void imprimirFalas(String[] falas) {
        for (String fala : falas) {
            System.out.println(fala);
            try {
                Thread.sleep(800); // pausa entre as falas
            } catch (InterruptedException e) {
                System.out.println("Erro na pausa das falas.");
            }
        }
    }

    // MÉTODO PRINCIPAL DA BATALHA    
    // método da Fase 1

    public static void fase1() {

    System.out.println(" FASE 1 = FLORESTA DO ATENDIMENTUS ");
    
    String[] dialogo1 = {
        "Um lugar encantado, dizem que pessoas doentes ou com almas feridas podem ir a floresta para serem curadas",
        "A floresta parece mais sinistra que nunca, Hot Dog percorre lugares sombrios",
        "e neblinados enquanto fala com seu pai Sandubinha, que o instrui telepaticamente",
        "Hot Dog: Não se preocupe, Salsichinha. Eu estou com você.",
        "Sanbubinha - na floresta de Atendimentus, encontre o ser",
        "Processus ele irá te mostrar o monstro a ser enfrentado",
        "Porém, Hot Dog se perde na floresta, mas de repente seu cachorro fareja",
        "algo e começa a correr, o herói o segue pois confia totalmente em seu querido animal",
        "mergulhando nos arbustos de espinhos que rasgam a pele, eles correm até,",
        "um campo limpo e se deparam com algo terrível...",
        "Processus estava morto, caído aos pés de uma criatura humanoide com um",
        "olhar nojento e arrogante, como um demônio: ",
        "Hot Dog -  não há dúvidas, você é o inimigo, como você feriu o ",
        "Processus? não era para seu poder afetar seres mágicos do tipo dele!",
        "Monstro - não afeta diretamente, mas interfere no equilíbrio, eu",
        "impeço o atendimento das almas, eu sou Anti-authorizatus! e ",
        "mesmo que esses seres precisam passar pelo Ciclo de Hospitales",
        "HAHAHA que pena, esse já era, agora é a sua vez e depois matarei",
        "esse pirralho assustado nos arbustos, filho desse aqui", 
        "Hot Dog - não se preocupe jovem, irei me vingar pelo amigo de meu pai!",
    };

    imprimirFalas(dialogo1);
  
    batalhaFase1();     
    // se o herói perder o bloco de código do if será executado
    //O nextLine() aqui serve para consumir esse Enter sobrando.
    //Isso impede que as próximas leituras de texto pulem automaticamente sem esperar o usuário digitar.
    if (vidaHeroi <= 0) {
        System.out.println(" Você perdeu na Fase 1...");
    // o método jogarNovamente() ele é executado dentro da condição do if,
    // se verdadeiro ele executar menu
    //Se o herói morrer,
    //  perguntar se quer jogar de novo
    // se sim - vai para o menu
    // se não - termina o método e interrompe a fase 
    sc.nextLine(); // limpar buffer
    if (jogarNovamente()) {
        mostrarMenu();
    }
        return;
    }

    //Falas PÓS BATALHA 
    String[] falasPosBatalha = {
        "O corpo de Processuz se dissolve na neblina...",
        "Salsichinha late animado, abanando o rabo.",
        "Salsichinha: Você conseguiu! Esse ser era perigoso demais!",
        "Hot Dog: Só o começo... ainda há muito pela frente.",
        "Você encontra o item: 'Guia de Atendimentus'.",
        "Ele poderá ser útil mais tarde..."
    };

    imprimirFalas(falasPosBatalha);

    System.out.println(" FASE 1 CONCLUÍDA! Próxima fase desbloqueada!");
   

}
    // interação com usuário informando a vida do herói, monsto e o número de vezes sorteados 
    static void batalhaFase1 (){
        System.out.println("Batalha Iniciada");
        System.out.println("informe a vida do Herói: ");
        int vidaHeroiMax = sc.nextInt();
        int vidaHeroi = vidaHeroiMax;

        System.out.println("Vida atual do Herói" + vidaHeroiMax);
        System.out.print("Informe quantos números o Herói sorteia por rodada: ");
        int qtdHeroi = sc.nextInt();

        System.out.print("Informe a vida inicial do Monstro: ");
        int vidaMonstro = sc.nextInt();

        System.out.print("Informe quantos números o Monstro sorteia por rodada: ");
        int qtdMonstro = sc.nextInt();

            //  Números Secretos
            //Porque queremos um número entre 1 e vidaHeroi, e não entre 0 e vidaHeroi-1.
            int secretoHeroi = rand.nextInt(vidaHeroi) + 1;
            int secretoMonstro = rand.nextInt(vidaMonstro) + 1;

            System.out.println("\n===== BATALHA INICIADA =====");
            System.out.println("Número secreto do Herói: " + secretoHeroi);
            System.out.println("Número secreto do Monstro: " + secretoMonstro);

            // Loop da Batalha
            while (vidaHeroi > 0 && vidaMonstro > 0) {

                // RODADA DO HERÓI
                
                System.out.println("  Rodada do Herói ");
                int acertos = 0;

                for (int i = 0; i < qtdHeroi; i++) {
                    int sorteio = rand.nextInt(vidaMonstro) + 1;
                    System.out.println("Herói sorteou: [" + sorteio + "]");

                    if (sorteio == secretoMonstro) acertos = acertos + 1;
                }

                if (acertos > 0) {
                    int dano = secretoMonstro * acertos;
                    vidaMonstro = vidaMonstro - dano;
                    if (vidaMonstro < 0) vidaMonstro = 0;

                    System.out.println(" HERÓI acertou " + acertos +
                            " vezes! Dano = " + dano);
                } else {
                    System.out.println("Nenhum dano causado pelo Herói.");
                }
                /*Confirma se o jogador quer continuar lutando (pausa da rodada).
                Se ele desistir, o herói perde automaticamente.
                Mostra a vida atual do monstro.
                Se o monstro morrer, encerra a batalha.*/
                if (!pausaEntreRodadas()) {
                    vidaHeroi = 0;
                    break;
                }
                System.out.println("Vida do Monstro: " + vidaMonstro);

                if (vidaMonstro <= 0) break;

                // ---------------------------------------------------------
                // RODADA DO MONSTRO
                // ---------------------------------------------------------
                System.out.println("\n--- Rodada do Monstro ---");
                acertos = 0;

                for (int i = 0; i < qtdMonstro; i++) {
                    int sorteio = rand.nextInt(vidaHeroi) + 1;
                    System.out.println("Monstro sorteou: [" + sorteio + "]");

                    if (sorteio == secretoHeroi) acertos++;
                }

                if (acertos > 0) {
                    int dano = secretoHeroi * acertos;
                    vidaHeroi -= dano;
                    if (vidaHeroi < 0) vidaHeroi = 0;

                    System.out.println(" MONSTRO acertou " + acertos + " vezes! Dano = " + dano);
                } else {
                    System.out.println("Nenhum dano causado pelo Monstro.");
                }

                System.out.println("Vida do Herói: " + vidaHeroi);
                if (!pausaEntreRodadas()) {
                    vidaHeroi = 0;
                    break;
                }
            }

            // ==================== FIM DA BATALHA ====================
            System.out.println("\n===== FIM DA BATALHA =====");

            if (vidaHeroi > 0 && vidaMonstro <= 0) {
                System.out.println(" O Herói venceu a batalha! o filho de processus surge: muito obrigado tome o artefato Guia de atendimento " + " e vá para o próximo desafio, vou sepultar o meu pai");
                System.out.println("Guia de atendimento é um pergaminho,  o benefício dele é se escolhido na batalha, fortifica o personagem dando direito de sortear 2 números de uma só a cada ataque");
                // AUMENTA VIDA MÁXIMA DO HERÓI
                vidaHeroiMax += 5;
                System.out.println(" Vida máxima do Herói aumentou para: " + vidaHeroiMax);

            } else if (vidaHeroi <= 0 && vidaMonstro <= 0) {
                System.out.println("Empate!");
            } else {
                System.out.println("O Monstro venceu, o mostro matou o filho de processus e o mundo foi destruído por Glozium, uma fatalidade terrível... Fim de jogo!");
            }

    };
    
    public static void fase2() {

    System.out.println("FASE 2 = Cavernas de Faturamentus");
   
    String[] dialogo2 = {
        "Existe sempre um  preço a se pagar pela cura do corpo e da alma, após a",
        "floresta de atendimentus seu preço é calculado de acordo com o tipo de contrato",
        "divino que você tem...",        
        "Explorando a caverna com uma tocha, Hot Dog ouve sons metálicos ao longe...",
        "Numa área iluminada por minérios misteriosos, um enigma impede sua passagem.",
        "Três caminhos surgem e Hot Dog deve escolher um..."
    };

    for (String fala : dialogo2) {
    System.out.println(fala);
    try {
        Thread.sleep(900);
    } catch (InterruptedException e) {
        System.out.println("Erro na pausa das falas.");
    }

    System.out.println(" Enigma das 3 portas:");
    System.out.println("Escolha a porta:");
    System.out.println("1   Porta A Clinium Receitatus Hospitalis");
    System.out.println("2   Porta B Rio dos Curandeiros Eternos");
    System.out.println("3   Porta C Roda da Vida e da Cura");
    System.out.println("4  Porta Secreta");
    System.out.print(" Sua escolha: ");

    int porta = sc.nextInt();

    // Porta Correta (Porta A)
    
    if (porta == 1) {
        System.out.println(" Porta correta! Você passa sem sofrer dano.");

            
    System.out.println(" Um Ancião Faturador aparece!");
    System.out.println("Mas antes que possa reagir...");
    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        System.out.println("Erro na pausa.");
    }
    System.out.println("Glozium Administratus um golem criado por Glozium salta da escuridão!");
    System.out.println("Você é o herói desse ano? Não parece grande coisa...");
    try {
        Thread.sleep(900);
    } catch (InterruptedException e) {
        System.out.println("Erro na pausa.");
    }

    System.out.println("Mas sou muito de conversa... venha lutar, vamos ver se merece pagar ");

    // ========================== VALORES DA FASE ==========================
    int vidaMonstro = 6;
    int qtdSorteios = 2;

    System.out.print("\nInforme a vida atual do Herói: ");
    int vidaHeroiTemp = sc.nextInt();
    vidaHeroi = vidaHeroiTemp;

    // ARTEFATO FATURAMENTUS
    System.out.println(" Deseja equipar o artefato FATURAMENTUS nesta batalha?");
    System.out.println("Benefício: +4 sorteios por rodada (total 6)");
    System.out.println("Consequência: se errar, o monstro causa +2 de dano no próximo ataque.");
    System.out.print("Digite 1 para SIM ou 0 para NÃO: ");

    int usarArtefato = sc.nextInt();

    boolean artefatoAtivo = (usarArtefato == 1);
    boolean bonusDanoMonstro = false;

    if (artefatoAtivo) {
        qtdSorteios = 6;
        System.out.println(" Artefato FATURAMENTUS equipado!");
    }

    // -------- SORTEIO DOS NÚMEROS SECRETOS ----------
    int secretoHeroi = rand.nextInt(vidaHeroi) + 1;
    int secretoMonstro = rand.nextInt(vidaMonstro) + 1;

    System.out.println("\nNúmero secreto do Herói: " + secretoHeroi);
    System.out.println("Número secreto do Monstro: " + secretoMonstro);

    // ======================== LOOP DE BATALHA ============================
    while (vidaHeroi > 0 && vidaMonstro > 0) {

        // ---------------- RODADA DO HERÓI ----------------
        System.out.println(" RODADA DO HERÓI");
        int acertos = 0;

        for (int i = 0; i < qtdSorteios; i++) {
            int sorteio = rand.nextInt(vidaMonstro) + 1;
            System.out.println("Herói sorteou [" + sorteio + "]");
            if (sorteio == secretoMonstro) acertos++;
        }

        if (acertos > 0) {
            int dano = acertos * secretoMonstro;
            vidaMonstro -= dano;
            if (vidaMonstro < 0) vidaMonstro = 0;
            System.out.println(" Herói acertou " + acertos + " vezes causando " + dano + " de dano!");
            bonusDanoMonstro = false;
        } else {
            System.out.println(" Herói não causou dano...");
            if (artefatoAtivo) bonusDanoMonstro = true;
        }

        System.out.println("Vida do Monstro: " + vidaMonstro);

        if (vidaMonstro <= 0) break;
        if (!pausaEntreRodadas()) { vidaHeroi = 0; break; }

        // ---------------- RODADA DO MONSTRO ----------------
        System.out.println(" RODADA DO GLOZIUM ADMINISTRATUS");

        acertos = 0;
        for (int i = 0; i < 2; i++) {
            int sorteio = rand.nextInt(vidaHeroi) + 1;
            System.out.println("Monstro sorteou [" + sorteio + "]");
            if (sorteio == secretoHeroi) acertos++;
        }

        if (acertos > 0) {
            int dano = acertos * secretoHeroi;
            if (bonusDanoMonstro) dano += 2;

            vidaHeroi -= dano;
            if (vidaHeroi < 0) vidaHeroi = 0;

            System.out.println(" Monstro acertou " + acertos + " vezes causando " + dano + " de dano!");
        } else {
            System.out.println("Monstro errou o ataque!");
        }

        System.out.println("Vida do Herói: " + vidaHeroi);

        if (!pausaEntreRodadas()) { vidaHeroi = 0; break; }
    }

    // ======================== FINAL DA BATALHA =========================
    System.out.println("\n===== FIM DA BATALHA =====");

    if (vidaHeroi > 0 && vidaMonstro <= 0) {
        System.out.println(" Você derrotou Glozium Administratus!");
        System.out.println(" Você recebeu o artefato FATURAMENTUS!");

        try {
                Thread.sleep(900);
            } catch (InterruptedException e) {
                System.out.println("Erro na pausa.");
        }

    } else {
        System.out.println(" Você foi derrotado pelo administrador maligno...");
        System.out.println("O mundo foi destruído por Glozium... Fim de jogo!");
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa.");
        }

    }
    try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa.");
        }
    }
    // Porta B — leva dano

    else if (porta == 2) {
        System.out.println(" Porta errada!");
        System.out.println("Ao entrar, um jorro de água espiritual cai sobre você.");
        System.out.println(" Você perde 2 de vida!");
        System.out.print(" Informe a vida atual do Herói: ");
        int vidaHeroi = sc.nextInt();
        vidaHeroi = vidaHeroi - 2;
        System.out.println(" A vida de Herói atualmente é: " + vidaHeroi);

        
        System.out.println(" Vida de Herói: " + vidaHeroi);
        if (vidaHeroi < 0) vidaHeroi = 0;
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa.");
        }

    }
    // Porta C — tropeça e leva dano, mas o chefe fica mais forte
    else if (porta == 3) {
    
    System.out.println(" Porta errada!");
    System.out.println("Você tropeça em um totem e bate o rosto!");
    System.out.println(" Ao seguir pela porta C, você desperta um poder antigo...");
    System.out.println(" O Glozium Administratus sente sua presença e fica mais forte!");
    System.out.println(" O chefe ganha +6 de vida!");
    System.out.println("Vida de monstro é ");
    int vidaMonstro = sc.nextInt();
    vidaMonstro = vidaMonstro +  6; // total = 12
    System.out.println("A vida do monstro tem agora "+ vidaMonstro);
  
    }
        if (vidaHeroi < 0) vidaHeroi = 0;
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa.");
        }

    }

    System.out.println(" Você segue adiante para a próxima câmara...");
    //faz a thread principal do programa parar temporariamente
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa.");
        }

    sc.nextLine();
        if (jogarNovamente()) {
            mostrarMenu();
        }   
    
}


    public static void fase3()  {

 
    System.out.println(" FASE 3 = Vila da Transmissão");
   

    // Falas da história
    String[] falas = {
        "Uma vila mágica que recebe cobranças vindas das cavernas de Faturamentus.",
        "os moradores entregam mensagens na Torre",
        "Hot Dog é bem recebido em sua chegada à Vila da Transmissão...",
        "Ele é convidado para um jantar ritualístico com comidas típicas.",
        "Enquanto Salsichanna saboreava um delicioso bife de calango, os moradores",
        "contavam a Hot Dog que o monstro a ser enfrentado é um ser que se enterra",
        "Para derrotá-lo ou atacá-lo, ele deverá usar a 'Bomba Mágica e usar sua espada'... mas cuidado!",
        "Worm da Transmissão surge!",
        "Você Já usei sua alma... fui amigo do querido desses terras e transmitia as mensagens a torre após seu falecimento",
        "Mas sua arma tem me causado dor, e agora lutarei contra você!"
        ,"Mas Glozium me tornou seu escravo, sou obrigado a", 
        "lutar com toda fúria. Assim como foi antes, livre-me do sofrimento...",
        "Hot Dog - Você tamém está preso a um destino que não escolheu, vou te libertar!"
    };

    // Exibe fal falas com pausa entre elas
    for (String fala : falas) {
    System.out.println(fala);
    try {
        Thread.sleep(900);
    } catch (InterruptedException e) {
        System.out.println("Erro na pausa das falas.");
    }
}

    /*for (String fala : falas) {
        System.out.println(fala);
        Thread.sleep(900);
    }
    */
    System.out.println("INÍCIO DA BATALHA");
    
    
    // Solicitar vidas e parâmetros
    System.out.print("\nInforme a vida atual do Herói: ");
    int vidaHeroiMax = sc.nextInt();
    int vidaHeroi = vidaHeroiMax;

    System.out.print("Informe a vida do Worm (monstro): ");
    int vidaMonstro = sc.nextInt();

    int qtdSorteios = 3; // conforme imagem do enunciado

    sc.nextLine(); // limpar buffer

    // Sorteio dos números secretos
    int secretoHeroi = rand.nextInt(vidaHeroi) + 1;
    int secretoMonstro = rand.nextInt(vidaMonstro) + 1;

    System.out.println("Número secreto do Herói: " + secretoHeroi);
    System.out.println("Número secreto do Worm: " + secretoMonstro);

    // ======================== LOOP DE BATALHA =========================
    while (vidaHeroi > 0 && vidaMonstro > 0) {

        // -----------------------------------------
        // Rodada do Herói
        // -----------------------------------------
        System.out.println(" Rodada do Herói");
        int acertos = 0;

        for (int i = 0; i < qtdSorteios; i++) {
            int sorteio = rand.nextInt(vidaMonstro) + 1;
            System.out.println("Herói sorteou [" + sorteio + "]");

            if (sorteio == secretoMonstro) acertos++;
        }

        if (acertos > 0) {
            int dano = secretoMonstro * acertos;
            vidaMonstro -= dano;
            if (vidaMonstro < 0) vidaMonstro = 0;

            System.out.println(" Herói acertou " + acertos + " vezes! Causando " + dano + " de dano!");
        } else {
            System.out.println("Herói não causou dano.");
        }

        System.out.println("Vida do Worm: " + vidaMonstro);

        // Pausa após rodada
        if (!pausaEntreRodadas()) {
            vidaHeroi = 0;
            break;
        }

        if (vidaMonstro <= 0) break;

        // -----------------------------------------
        // Rodada do Worm
        // -----------------------------------------
        System.out.println(" Rodada do Worm");
        acertos = 0;

        for (int i = 0; i < qtdSorteios; i++) {
            int sorteio = rand.nextInt(vidaHeroi) + 1;
            System.out.println("Worm sorteou [" + sorteio + "]");

            if (sorteio == secretoHeroi) acertos++;
        }

        if (acertos > 0) {
            int dano = secretoHeroi * acertos;
            vidaHeroi -= dano;
            if (vidaHeroi < 0) vidaHeroi = 0;

            System.out.println(" Worm acertou " + acertos + " vezes e causou " + dano + " de dano!");
        } else {
            System.out.println("Worm não causou dano.");
        }

        System.out.println("Vida do Herói: " + vidaHeroi);

        if (!pausaEntreRodadas()) {
            vidaHeroi = 0;
            break;
        }
    }

    // ======================== FINAL DA BATALHA =========================
    System.out.println("\n===== FIM DA BATALHA =====");

    if (vidaHeroi > 0 && vidaMonstro <= 0) {
        System.out.println(" O Herói venceu Worm! ");

        String[] finalVitoria = {
            
            "Worm - muito obrigado, todo herói evitava essa batalha",
            " e seguia para torre, agora sou livre! Sinto muito, herói... que minha alma siga livre...",
            "Os moradores agradecem!",
            "Você recebe o artefato: 📘 'Azah Transmissor'.",
            "Nova missão desbloqueada!",
            "Azah de Transmissão é dar skill de voo para o personagem permitindo",
            "que ele voe até a torre de contas a receber"
        };

        
    for (String fala : finalVitoria) {
        System.out.println(fala);
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa das falas.");
        }
    }


        /*for (String fala : finalVitoria) {
            System.out.println(fala);
            Thread.sleep(900);
        }
        */
    } else {
        String[] finalDerrota = {
            " Worm derrotou você...",
            "O monstro destruiu o herói e o mundo foi destruído por Glozium...",
            "Uma fatalidade terrível... Fim de jogo!"
        };

    for (String fala : finalDerrota) {
        System.out.println(fala);
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println("Erro na pausa das falas.");
        }
    }
        sc.nextLine();
        if (jogarNovamente()) {
            mostrarMenu();
        }


        /*
        for (String fala : finalDerrota) {
            System.out.println(fala);
            Thread.sleep(900);
        }
        */
    }
}

    public static void fase4() {

    System.out.println("===== FASE 4 – Torres de Contas a Receber =====\n");

    String[] historia = {
        "A terrível torre é onde seres mágicos recebem o pagamento por seu árduo trabalho.",
        "Dizem que a ruína perto da torre era a cidade mais próxima do 'Grito',",
        "terra natal dos Analyticaes di Glosium.",
        "Hot Dog chega ao primeiro andar da torre.",
        "Seu mascote sente uma energia mágica mortífera vindo do topo...",
        "Sem dúvidas, Glozium estava lá.",
        "De repente, a parede se abre e dela sai o penúltimo monstro.",
        "Uma estátua viva na forma do pai de Hot Dog quando jovem.",
        "Sandubinha Reverse: 'Então você chegou até aqui... Sou a estátua do último herói.'",
        "'Você é forte, mas será que consegue derrotar um herói lendário?'"
    };

    for (String fala : historia) {
        System.out.println(fala);
        try { Thread.sleep(900); } catch (InterruptedException e) {}
    }

    System.out.println("\n===== INÍCIO DA BATALHA =====\n");

    // ------------------------------
    // PARÂMETROS DO MONSTRO E HERÓI
    // ------------------------------
    System.out.print("Informe a vida atual do Herói: ");
    int vidaHeroi = sc.nextInt();

    int vidaMonstro = 30; // definido no enunciado
    int sorteiosHeroi = 8; // definido no enunciado

    sc.nextLine();

    // Números secretos
    int secretoHeroi = rand.nextInt(vidaHeroi) + 1;
    int secretoMonstro = rand.nextInt(vidaMonstro) + 1;

    System.out.println("Número secreto do Herói: " + secretoHeroi);
    System.out.println("Número secreto do Sandubinha Reverse: " + secretoMonstro);

    // Guarda o dano do herói para o monstro copiar
    int ultimoDanoHeroi = 0;

    //----------------------------------
    // LOOP DA BATALHA
    //----------------------------------
    while (vidaHeroi > 0 && vidaMonstro > 0) {

        // -----------------------------------------
        // RODADA DO HERÓI
        // -----------------------------------------
        System.out.println("\n--- Rodada do Herói ---");
        int acertos = 0;

        for (int i = 0; i < sorteiosHeroi; i++) {
            int sorteio = rand.nextInt(vidaMonstro) + 1;
            System.out.println("Herói sorteou [" + sorteio + "]");
            if (sorteio == secretoMonstro) acertos++;
        }

        if (acertos > 0) {
            int dano = acertos * secretoMonstro;
            vidaMonstro -= dano;
            if (vidaMonstro < 0) vidaMonstro = 0;

            System.out.println("Herói acertou " + acertos + " vezes! Causou " + dano + " de dano!");
            ultimoDanoHeroi = dano; // monstro vai copiar na rodada dele
        } else {
            System.out.println("Herói não causou dano.");
            ultimoDanoHeroi = 0;
        }

        System.out.println("Vida de Sandubinha Reverse: " + vidaMonstro);

        if (vidaMonstro <= 0) break;

        if (!pausaEntreRodadas()) {
            vidaHeroi = 0;
            break;
        }

        // -----------------------------------------
        // RODADA DO MONSTRO (COPIA O ATAQUE DO HERÓI)
        // -----------------------------------------
        System.out.println("\n--- Rodada de Sandubinha Reverse ---");

        if (ultimoDanoHeroi > 0) {
            System.out.println("Sandubinha Reverse copia exatamente o ataque do herói!");
            System.out.println("Ele causa " + ultimoDanoHeroi + " de dano!");

            vidaHeroi -= ultimoDanoHeroi;
            if (vidaHeroi < 0) vidaHeroi = 0;

        } else {
            System.out.println("Herói não atacou — Sandubinha Reverse não tem ataque para copiar.");
            System.out.println("Nenhum dano é causado ao herói.");
        }

        System.out.println("Vida do Herói: " + vidaHeroi);

        if (!pausaEntreRodadas()) {
            vidaHeroi = 0;
            break;
        }
    }

    // ---------------------------------------------------------
    //                    FIM DA BATALHA
    // ---------------------------------------------------------
    System.out.println("\n===== FIM DA BATALHA =====\n");

    // --------------------
    // HERÓI VENCEU
    // --------------------
    if (vidaHeroi > 0 && vidaMonstro <= 0) {

        String[] finalVitoria = {
            "Sandubinha Reverse: '... Você venceu...'",
            "Hot Dog: 'É assustador olhar para essa estátua despedaçada e ver a forma do meu pai.'",
            "Você obteve o artefato: 'Colar da Estátua Sagrada'!",
            "Esse item será usado como material na forja da espada ZG.",
            "O Colar da Estátua Sagrada, quando equipado,",
            "fortalece o herói permitindo sortear +10 números por rodada.",
            "Mas há um preço: o herói perde 3 de vida sempre que usar o colar."
        };

        for (String fala : finalVitoria) {
            System.out.println(fala);
            try { Thread.sleep(900); } catch (InterruptedException e) {}
        }

        System.out.println("\nMissão concluída!\n");

    }
    // --------------------
    // HERÓI PERDEU
    // --------------------
    else {

        String[] finalDerrota = {
            "Sandubinha Reverse: 'A vitória é minha!'",
            "O mundo foi destruído por Glozium...",
            "Uma fatalidade terrível...",
            "Fim de jogo!"
        };

        for (String fala : finalDerrota) {
            System.out.println(fala);
            try { Thread.sleep(900); } catch (InterruptedException e) {}
        }

        if (jogarNovamente()) {
            mostrarMenu();
        }
    }
}


    // ============================================================
    // MENU DE AÇÕES
    // ============================================================

    public static void mostrarMenu() {

        int opcao;


        do {
            System.out.println("\n==============================");
            System.out.println("       MENU DO JOGO ");
            System.out.println("==============================");
            System.out.println("1 - Iniciar Fase 1 ");
            System.out.println("2 - Iniciar Fase 2");
            System.out.println("3 - Iniciar fase 3");  
            System.out.println("4 - Iniciar fase 4");  
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");


            opcao = sc.nextInt();
            sc.nextLine(); // limpar ENTER

            switch (opcao) {
                case 1:
                    fase1();
                    
                    break;

                case 2:
                    fase2();
                    break;

                case 3:
                    fase3();
                    break;

                case 4:
                    fase4();
                    return;

                 case 5:
                    System.out.println("Saindo do jogo... Até a próxima!");
                    return;

                default:
                    System.out.println("Opção inválida. Tente novamente!");
                    continue;

                
            }        

        } while (opcao != 3);
    
    }

    // ============================================================
    // RODADA DO MONSTRO
    // ============================================================
       public static void rodadaDoMonstro() {
        System.out.println("\n--- VEZ DO MONSTRO ---");

        // Mesmo no ataque do monstro o jogador pode desistir
        System.out.print("Digite 0 para desistir ou ENTER para continuar: ");
        String entrada = sc.nextLine(); // consome buffer
        entrada = sc.nextLine();

        if (entrada.equals("0")) {
            System.out.println(" Você desistiu da batalha...");
            vidaHeroi = 0;
            return;
        }
        
    }
    /*
    pausaEntreRodadas() é um método que, cria uma pausa entre um turno e outro da batalha,
    permite que o jogador continue ou desista, retorna true para continuar e false para desistir.
    Em alguns momentos do código, você usa nextInt().
    Após nextInt(), o Scanner deixa um ENTER pendente no buffer. 
    Sem limpar o buffer, o próximo nextLine() iria ler esse ENTER antigo, e não a nova entrada do usuário
    */
    public static boolean pausaEntreRodadas() {
        System.out.println("\nDigite ENTER para continuar ou digite 0 para desistir da batalha.");
        System.out.print("> ");

        sc.nextLine(); // limpar buffer
        String entrada = sc.nextLine();

        if (entrada.equals("0")) {
            System.out.println(" Você desistiu da batalha!");
            return false;
        }

        return true;
    }

    public static boolean jogarNovamente() {

    while (true) {
        System.out.println("Deseja jogar novamente?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        System.out.print("> ");

        String opcao = sc.nextLine();

        if (opcao.equals("1")) {
            System.out.println(" Reiniciando o jogo...");
            return true;   // volta ao menu
        }

        if (opcao.equals("2")) {
            System.out.println(" saindo da fase");
            return false;  // não volta ao menu, apenas termina fase
        }

        System.out.println("Opção inválida, tente novamente.");
    }
}

}
