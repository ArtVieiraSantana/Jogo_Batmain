# ⚔️ Arena de Batalha — POO em Java

> Projeto acadêmico de **Análise e Desenvolvimento de Sistemas** — 3º Período  
> Desenvolvido como estudo prático de **Programação Orientada a Objetos**

---

## 📖 Sobre o projeto

Arena de Batalha é um jogo de combate por turnos no terminal. Um **jogador** enfrenta um **inimigo** em rodadas alternadas até que um dos dois seja derrotado.

O projeto foi construído para colocar em prática os conceitos de POO aprendidos em aula, evoluindo de uma base simples para uma arquitetura com **interfaces**, **herança** e **polimorfismo**.

---

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Classe abstrata** | `Criatura`, `Inimigo`, `Arma` |
| **Herança** | `Inimigo → Malignus / Coringadas` · `Criatura → Jogador` |
| **Polimorfismo** | `fazAtaque()` e `tomaDano()` se comportam diferente em cada classe |
| **Encapsulamento** | Atributos `private` com `get` / `set` em todas as classes |
| **Interface** | `Defensavel` · `Atacavel` |

---

## 🗂️ Estrutura de classes

```
Criatura  (abstract)
├── Jogador          → implements Atacavel
└── Inimigo          (abstract) → implements Atacavel
    ├── Malignus
    └── Coringadas

Defensavel  (interface)
├── Escudo           → redução fixa de dano
└── Esquiva          → chance de desviar o ataque

Atacavel  (interface)
├── Jogador          → escolha interativa de arma
└── Inimigo          → ataque com valor fixo

Arma  (abstract)     → base para armas futuras
```

---

## 🔌 Interfaces

### `Defensavel`
Define o contrato para qualquer coisa que possa reduzir dano.

```java
public interface Defensavel {
    int calcularDefesa(int danoOriginal);
}
```

**Implementações:**
- `Escudo` — subtrai uma redução fixa do dano recebido
- `Esquiva` — tem X% de chance de anular o dano completamente

### `Atacavel`
Define o contrato para qualquer coisa que possa causar dano.

```java
public interface Atacavel {
    int calcularAtaque();
}
```

**Implementações:**
- `Jogador` — pede ao usuário para escolher a arma a cada rodada
- `Inimigo` — retorna um valor fixo de ataque

---

## 👾 Personagens

### Jogador
- **Vida:** 1000
- **Faca:** 100 de dano, acerto garantido
- **Pistola:** 200 de dano, 50% de chance de acertar

### Malignus
- **Vida:** 1000 · **Ataque:** 50
- **Defesa:** Escudo com redução de 10

### Coringadas *(boss)*
- **Vida:** 500 · **Ataque:** 150
- **Defesa:** Esquiva com 30% de chance de desviar

---

## ▶️ Como executar

**Pré-requisito:** Java JDK 11 ou superior instalado.

```bash
# 1. Compile todos os arquivos
javac *.java

# 2. Execute o programa
java Main
```

---

## 🚀 Possíveis evoluções futuras

- Criar subclasses de `Arma` (ex: `Faca`, `Pistola`) usando a estrutura já preparada
- Adicionar um inventário de armas para o `Jogador`
- Criar novos tipos de defesa implementando `Defensavel` (ex: `Armadura`, `Amuleto`)
- Implementar um sistema de níveis e experiência
- Adicionar múltiplos inimigos por batalha

---

## 👨‍💻 Autor

Projeto desenvolvido como exercício acadêmico de POO — ADS 3º Período — por Arthur Vieira.
