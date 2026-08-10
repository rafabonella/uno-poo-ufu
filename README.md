# Jogo de Cartas UNO - POO

Este projeto é a implementação completa e jogável do clássico jogo de cartas UNO, desenvolvido como Trabalho Final da disciplina de Programação Orientada a Objetos.

O sistema possui uma Interface Gráfica (GUI) construída nativamente "na mão" utilizando a biblioteca **Java Swing**, sem o uso de plugins de geração de tela.

## 🎮 Modos de Jogo

O jogo foi projetado para suportar o polimorfismo de baralhos, permitindo que a partida ocorra em dois modos distintos com o mínimo de acoplamento possível:

* **Modo Oficial (Baralho UNO):** Utiliza as 108 cartas originais do UNO (Cores: Vermelho, Amarelo, Verde, Azul; Ações: Pular, Inverter, +2, Coringa, Coringa +4).
* **Modo Convencional (Baralho Comum):** Simula o jogo de UNO utilizando um baralho tradicional de 54 cartas (incluindo 2 Coringas), aplicando uma regra de conversão estrita de naipes e figuras.

## 🔀 Mapeamento do Modo Convencional

Ao escolher o Modo Convencional, a interface gráfica se adapta para exibir fundo branco e a cor de fonte adequada (vermelho ou preto), respeitando as seguintes regras de conversão:

### Cores -> Naipes
* **Vermelho** = ♥ Copas
* **Amarelo** = ♦ Ouros
* **Verde** = ♣ Paus
* **Azul** = ♠ Espadas

### Ações -> Figuras
* **Valete (J)** = Pular
* **Dama (Q)** = Inverter
* **Rei (K)** = Compra 2 (+2)
* **Joker Preto** = Coringa (Muda o naipe)
* **Joker Vermelho** = Coringa +4 (Muda o naipe e o próximo compra 4)

## 🏗️ Arquitetura e POO

O projeto foi estruturado seguindo boas práticas de engenharia de software e separação de responsabilidades para evitar a criação de uma "Classe Deus":

* **Modelo (`modelo.base`, `modelo.cartas`, `modelo.baralhos`):** Contém as regras de negócio, controle de turnos, validação de jogadas e o estado das entidades (Jogador, MotorJogo).
* **Visão (`gui.InterfaceGraficaSwing`):** Responsável unicamente pela renderização da interface e captura de interações do usuário.
* **Controle (`gui.ControleFluxo`):** Intermedia a comunicação entre a interface gráfica e o motor do jogo, gerenciando pop-ups, trocas de turno e penalidades.

**Herança e Polimorfismo:**
A estrutura central do jogo evita o uso de `if/else` longos para determinar os efeitos das cartas. O método `aplicarEfeito(MotorJogo jogo)` é implementado de forma polimórfica pelas subclasses genéricas `CartaNumero` e `CartaAcao`, garantindo que o motor do jogo funcione independentemente de qual baralho concreto (`BaralhoUnoOficial` ou `BaralhoConvencional`) foi injetado na partida.

## ⚙️ Regras Implementadas
- 2 a 10 jogadores.
- Distribuição inicial de 7 cartas por jogador.
- Validação estrita por cor/naipe, número ou ação.
- Sistema de compra e descarte interativo.
- Regra de "Gritar UNO": Exige que o jogador aperte o botão "UNO!" ao ficar com apenas uma carta, sob pena de comprar 2 cartas caso efetue a jogada sem o aviso.
- Fim de partida automático quando um jogador esvaziar a mão.

## ▶️ Como Executar
1. Importe o projeto na sua IDE de preferência (ex: IntelliJ IDEA, Eclipse).
2. Localize o arquivo `src/Main.java`.
3. Execute o método `main`.
4. Siga as instruções nos diálogos iniciais para definir o número de jogadores, os nomes e escolher o modo do baralho.