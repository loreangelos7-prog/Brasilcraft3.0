# BrasilCraft 0.3.0 (em desenvolvimento rumo à 1.0)

## Mudanças na 0.3.0
Nove comidas com ícone, receita e tradução (ingredientes vanilla provisórios). O açaí dá velocidade por 30 s. **Ainda não compiladas.**

## Mudanças na 0.2.1
- Mesa, banco, caixa d'água e poste: colisão acompanha o modelo.
- Capivara: regra de spawn em superfície registrada.
- Tradução em inglês corrigida.
- Tags de ferramenta de mineração.
- `tools/validar.py` e teste de servidor no GitHub Actions.

**Ainda não compilado nem testado no jogo. Não há JAR.**

Novo: capivara (modelo, textura, andar, comportamento, ovo gerador; ainda sem sons) e 4 objetos 3D: mesa de bar, banco, caixa d'água e poste. Receitas em `data/brasilcraft/recipe`.

**Estado:** ainda não compilado nem testado no jogo.

## Compilar pelo GitHub (sem instalar nada)
1. Crie um repositório e envie o conteúdo desta pasta, incluindo a pasta oculta `.github`.
2. Abra a aba **Actions** e espere "Compilar BrasilCraft" terminar.
3. Baixe o artefato `brasilcraft-jar`. Se falhar, copie o erro do log.

## Compilar no PC
Com JDK 21 e Gradle 9.2.1: `gradle build`. O jar fica em `build/libs/`.

## Instalar
Minecraft 1.21.11 + Fabric Loader + Fabric API na pasta `mods`, junto do jar.

## Receitas (ingredientes vanilla provisórios até existirem as frutas)
| Bebida | Receita |
|---|---|
| Guaraná | garrafa de vidro + sugar + cocoa_beans |
| Suco de Maracujá | garrafa de vidro + sugar + glow_berries |
| Suco de Caju | garrafa de vidro + sugar + apple |
| Suco de Acerola | garrafa de vidro + sugar + sweet_berries |
| Caldo de Cana | garrafa de vidro + sugar_cane + sugar_cane |
| Água de Coco | garrafa de vidro + melon_slice |

## Roteiro
- [ ] 1. Base e inicialização (código escrito, falta compilar e testar; bebidas adiantadas da etapa 5)
- [ ] 2. Biomas e vegetação
- [ ] 3. Vilas e estabelecimentos
- [ ] 4. Mobs, NPCs, fauna e folclore
- [ ] 5. Comidas, itens e equipamentos
- [ ] 6. Armas, veículos e economia
- [ ] 7. Sons, animações, interface e Enciclopédia
- [ ] 8. Otimização e testes
- [ ] 9. Entrega final

## O que falta para a 1.0
Seis biomas; vilas e estruturas; os demais animais (e os sons e animações extras da capivara); folclore e eventos; enciclopédia; estabelecimentos; equipamentos e armas fictícias; veículos; NPCs e economia; sons; menus, configurações e perfis gráficos; testes com cliente, Sodium e Iris.
