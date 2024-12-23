[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/rUa5vdmg)

# LDTS_G0205 - Real Jump

## 1. Introdução

Este projeto consistiu no desenvolvimento de um jogo de plataforma 2D, em **JAVA**, que recorre à framework **Lanterna** para criar a interface gráfica. O principal objetivo do jogo é proporcionar uma boa experiência ao jogador, suportada por diversas funcionalidades que serão detalhadas ao longo deste documento. O projeto adota princípios de programação orientada a objetos, com destaque para a utilização do padrão de design **MVC**(Model-View-Controller), de forma a estruturar o código de maneira modular e de facilitar a sua manutenção. Este projeto foi desenvolvido pelos alunos João Pedro Sousa (up202304607@up.pt), Gonçalo de Carvalho (up202304562@up.pt) e Tomás Ferreira (up202305823@up.pt)  . 

---

## 2. Desenvolvimento

### 2.1 Funcionalidades Implementadas ###

1. **Movimento do jogador:** O jogador pode mover-se livremente no mapa através das setas, com velocidade variável. Toda esta movimentação do jogador encontra-se sujeita à física establecida na arena de jogo, através da representação de forças como gravidade e atrito.
2. **Colisões:** Sistema de colisões entre o jogador e outros elementos do mapa(inimigos, elementos fixos e coletáveis).
3. **Sistema de Coletáveis:** O sistema de coletáveis permite ao jogador coletar 3 tipos de objetos, **coins**, **shields** e uma **flag**. Cada um tem uma função diferente e acrescentando atributos de forma dinâmica ao jogador, como mais vidas.
4. **Pontuação e Vidas:** Cada moeda recolhida aumenta a pontuação, enquanto as colisões com inimigos reduzem as vidas disponiveis (-1). A colisão com armadilhas mata o jogador imediatamente.
4. **Estados do Jogo:** Implementação do padrão **State**, permitindo alternar entre o menu principal, o menu de vitória, o menu de morte e o jogo.
5. **Sprites:** Sprites em formato PNG são lidos pixel a pixel e exibidos na interface  gráfica via **Lanterna**.
6. **Animações:** Inclusão de animações como corrida e salto. Estas são dinamicamente trocadas durante a movimentação do personagem através da implementação de estados do jogador como jumping state e running state.
9. **Níveis Dinâmicos:** Implementação de mapas com diferentes níveis de complexidade.

As funcionalidades implementadas garantem uma base sólida para o jogo, permitindo a movimentação, iteração com o ambiente e transições de estado bem definidas.

---

## **2.2 Mockups** ##

### Menus ###
![img.png](README_IMG/Menu1.png)
![img.png](README_IMG/Menu2.png)
![img.png](README_IMG/Menu3.png)
![img.png](README_IMG/Menu4.png)

### Demonstração de Gameplay ###
![img.gif](README_IMG/1ºnivel.gif)
![img.gif](README_IMG/2ºnivel.gif)
![img.gif](README_IMG/3ºnivel.gif)

---

### **2.3 Modelo de Arquitetura (MVC)** ###

O projeto segue o padrão de design MVC(Model-View-Controller), que divide o código em três camadas principais.  

A camada **Model** é responsável por gerir os dados e a lógica do jogo. Nela, classes como `Arena` coordenam os elementos do mapa e as suas interações. Outras classes, como `Player`, `Enemy`, `Coin` e `Walls`, representam os diferentes elementos que compõem o jogo. Além disso, a lógica de posicionamento e colisões é gerida pelas classes `CollisionBox` e `Position`, que asseguram o funcionamento correto das interações no mapa.  

A camada **View** tem como objetivo preparar os elementos do **Model** para serem exibidos na interface gráfica. As classes, como `GameView`, `PlayerView`, `WallView` e `CoinView`, são responsáveis por decidir como é que os elementos serão apresentados no ecrã.

Por fim, a camada **Controller** gere as interações do utilizador e coordena a comunicação entre o **Model** e a **View**. Exemplos incluem `GameController`, `PlayerController` e `EnemyController`, que processam as entradas do jogador e controlam o comportamento geral do jogo, como os movimentos.  

Esta estrutura modular permite que cada componente seja desenvolvido e testado de forma independente, garantindo maior flexibilidade e facilidade para futuras expansões.

---

### **2.4 Design Patterns Utilizados**

Durante o desenvolvimento do projeto surgiram diversas dificuldades que tivemos de superar, para tal recorremos à implementação de diversos **Design Patterns** de forma a conseguir melhorar a compreensão, eficiência e modularidade do nosso código.
#### **State Pattern (Padrão de Estado)**
- **Localização:** Implementado na transição entre `MenuState` e outros estados do jogo dentro do método `step()` da classe `ArenaController`.
- **Benefícios:** Permite que o jogo alterne entre diferentes comportamentos (menus, jogo ativo) sem modificar o código do controlador principal, delegando a lógica para classes específicas como `MenuState`.

#### **Controller Pattern (Padrão de Controlador)**
- **Localização:** Classes como `ArenaController`, `PlayerController` e `EnemyController`.
- **Benefícios:** Centralizam a lógica de controlo e interação do jogador e dos inimigos, isolando a lógica do jogo do **Model** e da interface gráfica.

#### **Composition Over Inheritance (Composição em vez de Herança)**
- **Localização:** A classe `Element` utiliza composição para associar `CollisionBox` e `Position`.
- **Benefícios:** Em vez de herdar de uma classe base genérica, `Element` compõe-se de diferentes objetos, tornando-a mais flexível e reutilizável.

#### **Strategy Pattern (Padrão de Estratégia)**
- **Localização:** A separação entre `PlayerController` e `EnemyController` indica que diferentes estratégias podem ser usadas para gerir jogadores e inimigos.
- **Benefícios:** Permite implementar diferentes lógicas de controlo sem afetar o restante do código.

---

### **Implementação dos Princípios SOLID**

#### **S - Single Responsibility Principle (Princípio da Responsabilidade Única)**
- **Localização:** A separação entre `PlayerController`, `EnemyController` e `ArenaController` reflete a aplicação deste princípio.
- **Explicação:** Cada classe tem uma responsabilidade bem definida. Por exemplo, `PlayerController` gere o jogador, enquanto `EnemyController` gere os inimigos.

#### **O - Open/Closed Principle (Princípio Aberto/Fechado)**
- **Localização:** `GameController` é uma classe genérica que pode ser estendida (como em `ArenaController`) para adicionar funcionalidades sem modificar o seu código base.
- **Explicação:** A arquitetura permite a expansão do comportamento do controlador sem alterar classes existentes.

#### **L - Liskov Substitution Principle (Princípio da Substituição de Liskov)**
- **Localização:** A classe `ArenaController` herda de `GameController` e mantém o comportamento esperado do método `step()`.
- **Explicação:** Objetos de classes derivadas (`ArenaController`) podem substituir objetos da classe base (`GameController`) sem quebrar o programa.

#### **D - Dependency Inversion Principle (Princípio da Inversão de Dependência)**
- **Localização:** A aplicação muda os estados (`MenuState`, `ArenaState`) no método `step()`.
- **Explicação:** O controlador (`ArenaController`) depende de abstrações (`MenuState` e `Menu`) em vez de implementações concretas, permitindo maior flexibilidade.

---

## **3. Testes** 
![img_1.png](README_IMG/coverage.png)
![img_1.png](README_IMG/pitest.png)
---

## **4. UML**
![uml.png](README_IMG/UML2.png)

---

## **5. Autoavaliação**

Acreditamos que todos tivemos o mesmo nível de empenho na realização do projeto, conseguindo trabalhar bem em grupo mantendo a organização e a delegação de tarefas bem definidas.

**-João Sousa: 33%**

**-Gonçalo de Carvalho: 33%**

**-Tomás Ferreira: 33%**

## **6. Bibliografia**

Durante a realização do projeto, tivemos necessidade de consultar diversas fontes de informação de forma a conseguimos ter um olhar mais amplo, sobre métodos e formas de implementar diferentes funcionalidades.

https://github.com/Process-ing/feup-ldts

https://github.com/arestivo/hero-solid/

https://github.com/CarlosMealha/FEUP-LDTS-GAME