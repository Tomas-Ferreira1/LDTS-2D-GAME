[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/rUa5vdmg)

# Jogo de Plataforma 2D

## 1. Introdução
Este projeto consiste no desenvolvimento de um jogo de plataforma 2D, em **JAVA**, que recorre à framework **Lanterna** para criar a interface gráfica. O principal objetivo do jogo é proporcionar uma boa experiência ao jogador, suportada por diversas funcionalidades que serão detalhadas ao longo deste documento. O projeto adota princípios de programação orientada a objetos, com destaque para a utilização do padrão de design **MVC**(Model-View-Controller), de forma a estruturar o código de maneira modular e de facilitar a sua manutenção.   

## 2. Desenvolvimento 

Nesta secção, detalhamos as funcionalidades implementadas...

### 2.1 Funcionalidades ###

O jogo já se encontra com várias funcionalidades implementadas e outras que estão planeadas para desenvolvimento futuro. Estas funcionalidades são detalhadas abaixo, organizadas em dois grupos. 

#### Funcionalidades implementadas ####
1. **Movimento do jogador:** O jogador pode mover-se livremente no mapa com as setas.
2. **Colisões:** Sistema de colisões entre o jogador e outros elementos do mapa(ex: paredes, moedas e inimigos).
3. **Pontuação e Vidas:** Cada moeda recolhida aumenta a pontuação, enquanto as colisões com inimigos reduzem as vidas disponiveis.
4. **Estados do Jogo:** Implementação do padrão **State**, permitindo alternar entre o menu principal e o jogo.

#### Funcionalidades Planeadas ####
1. **Animações:** Incluir animações, como o jogador a correr, moedas a girar e os inimigos a movimentarem-se de forma mais fluída.
2. **Física:** Adicionar física realista para movimentos, incluindo gravidade para os saltos.
3. **Mapas em movimento:** Criar a sensação de progressão com o mapa a deslizar lateralmente.
4. **Níveis Dinâmicos:** Adicionar mapas de diferentes níveis de complexidade.


# #
# #
# #
# #
# #
# #
1.Descrição:

O modelo em desenvolvimento é um jogo de plataforma 2D, projetado para oferecer uma experiência interativa e envolvente ao jogador. O objetivo geral do projeto é criar um ambiente virtual desafiador e divertido, onde os jogadores possam explorar cenários dinâmicos, superar obstáculos e progredir através de níveis com dificuldade crescente.

Relativamente ás Funcionalidades Do Jogo vamos abordar: Movimentação Do Personagem(controle total do personagem com comandos de andar, correr e pular), Sistema De Níveis(múltiplos níveis com dificuldade progressiva com cenários variados), Obstáculos(inimigos variados), Colécionaveis(moedas e power-ups que o jogador pode coletar), Sistema De Vida(vidas limitadas) e por fim Menu de Jogo(tela inicial com opções de iniciar, sair e instruções do jogo).

Relativamente aos Mockups Do Jogo vamos abordar: Tela Inicial(representa o menu principal do jogo, com opções de iniciar, sair e instruções do jogo), Tela De Gameplay(Exibe o personagem principal em um ambiente de plataforma com obstáculos e coletáveis visíveis, barra de vida localizada na parte superior direito e contador de moedas na parte superior esquerda) e Tela De Nível Completo(mostra uma mensagem de "Nível concluído).


2.Desenvolvimento:

O jogo foi implementado usando como intepretador de código o IntelliJ IDEA Community Edition com funcionalidades implementadas pelo Gradle.

Modelo Do Jogo(Lógica e Mecânicas):

- Movimentação do Personagem: O modelo do personagem foi programdo para responder a comandos do utilizador como andar e pular. As entradas são capturadas por um sistema de controle que adapta o comportamento do personagem de acordo com o teclado.
- Sistema de Níveis: O jogo é composto por dois níveis, um facil e um dificil.
- Colecionáveis: Moedas e power-ups são distribuidos nos níveis, e o modelo foi configurado para que o jogador possa coletá-los para ganhar habilidades extras, como acumulação de mais pontos de vida.
- Mecânica de vida: O jogador tem número limitado de vidas que diminui ao entrar em contato com os inimigos. Quando a vida do jogador chega a zero, o jogo reinicia o nível atual.

Interface Do utilizador(View):

A interface do utilizador foi projetada para fornecer ao jogador informações claras sobre o status do jogo. Para isso, foram implementadas as seguintes telas

- Tela Inicial: Apresenta opções de navegação como iniciar ou sair do jogo. A interação com a interface é feita por meio de botões que respodem a cliques ou pressionamento de teclas.
- Tela De Jogo: Durante a gameplay a interface exibe o número de vidas que neste caso conciste com o número de corações adquiridos e o contador de moedas no canto superior da tela. Um design minimalista foi adotado para que os elementos essenciais não inteferissem na visibilidade do ambiente de jogo.
- Tela De Nível completo: Ao completar um nivel, a interface apresenta uma tela de "Nível concluido" e o número de moedas coletadas.

3.Decomentação:

Durante o desenvolvimento deste projeto, diversas decisões de design e padrões arquiteturais foram adotados para garantir a eficiência, manutenibilidade e escalabilidade do sistema. A seguir, são detalhados alguns dos principais problemas enfrentados, escolhas realizadas, os padrões adotados e suas consequências.

- Desafios Encontrados: Um dos principais desafios no desenvolvimento foi a organização do código de forma que fosse fácil de entender e modificar por diferentes desenvolvedores ao longo do tempo. A complexidade do sistema exigia uma estrutura modularizada, de fácil extensão e teste.
- Escolhas de Padrões de Projeto: Adotamos o padrão MVC para separar as responsabilidades do sistema e melhorar a organização do código. O Model é responsável pela lógica de negócios e acesso a dados, a View exibe as informações ao utilizador, e o Controller gerencia as interações entre o Model e a View.
- Diagrama UML:Para ilustrar as escolhas e como os componentes interagem no sistema, foram criados diagramas UML que detalham a estrutura do código e a comunicação entre os elementos.

