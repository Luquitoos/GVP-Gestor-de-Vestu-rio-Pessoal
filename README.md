# GVP — Gestor de Vestuário Pessoal

Aplicação Java (Swing) para organizar e visualizar seu armário de forma simples e prática. Cadastre peças, monte looks, acompanhe usos, lavagens, empréstimos e visualize estatísticas. Os dados são persistidos localmente em arquivos.

## Objetivo
Facilitar a gestão do seu vestuário pessoal com um catálogo visual e recursos que automatizam o registro do dia a dia.

## Funcionalidades
- Cadastro de peças: camisas, calças, shorts, saias, vestidos, casacos, calçados, acessórios e roupas íntimas. Cada item pode ter imagem associada.
- Registro de uso: anote quando e em quais ocasiões cada peça foi utilizada.
- Looks personalizados: crie combinações (looks), registre ocasiões, períodos e datas de uso.
- Gerenciamento de lavagens: acompanhe lavagens com descrições e histórico.
- Controle de empréstimos: registre a quem emprestou, a data e há quantos dias a peça está fora.
- Estatísticas visuais: gráficos de uso, lavagens, empréstimos e looks.
- Persistência de dados: todas as informações salvas em arquivos locais, de forma simples e acessível.

## Tecnologias
- Java (Módulos Java, `module-info.java`)
- Swing (java.desktop)
- Sem dependências externas

## Requisitos
- JDK 11+ (recomendado 17+)
- Sistema operacional com ambiente gráfico (Windows/macOS/Linux)

## Como executar
Importante: execute os comandos a partir da raiz do repositório para que a pasta `dados/` seja encontrada corretamente.

### Opção 1 — IDE (Eclipse/IntelliJ/NetBeans)
1. Importe o projeto como Projeto Java.
2. Certifique-se de que o módulo está nomeado como `Vestuario` (arquivo `src/module-info.java`).
3. Defina a classe principal: `aplicacao.Main`.
4. Rode a aplicação.

### Opção 2 — Linha de comando (compilação modular)
Crie uma pasta de saída (ex.: `out`) e compile todos os `.java` do módulo.

- Linux/macOS (bash/zsh):
```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac --release 11 -d out @sources.txt
java --module-path out --module Vestuario/aplicacao.Main
```

- Windows (PowerShell):
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java --module-path out --module Vestuario/aplicacao.Main
```

- Windows (Prompt de Comando - cmd):
```cmd
mkdir out
for /r src %f in (*.java) do @echo %f >> sources.txt
javac -d out @sources.txt
java --module-path out --module Vestuario/aplicacao.Main
```

Observações:
- O módulo é detectado pelo `src/module-info.java` (nome: `Vestuario`).
- A aplicação inicia pela classe `aplicacao.Main` e abre a interface Swing.

## Estrutura do projeto
```
.
├─ src/
│  ├─ aplicacao/
│  │  └─ Main.java                 # Ponto de entrada
│  ├─ GUI/
│  │  ├─ MetodosComponentesLayout/ # Janela principal e componentes
│  │  ├─ Dialogo/                  # Diálogos (adicionar/editar item, empréstimo etc.)
│  │  └─ Painels/                  # Telas: Catálogo, Itens, Lavagem, Looks, Empréstimos, Estatísticas
│  ├─ Sistema/
│  │  ├─ Gestores/                 # Regras: vestuário, looks, lavagens, estatísticas
│  │  ├─ Persistencia/             # Salvar/carregar dados (arquivos .dat)
│  │  ├─ Interfaces/               # Contratos (lavável, emprestável)
│  │  ├─ ConceitosVerbos/          # Entidades de domínio (Lavagem, Look, Utilização)
│  │  └─ vestimentas/              # Tipos de peças (Camisa, Calça, Saia, Sapato etc.)
│  └─ module-info.java             # Módulo Java (requires java.desktop)
├─ dados/                          # Persistência local: *.dat (criada automaticamente)
├─ bin/                            # Artefatos de build (usado por IDEs)
└─ README.md
```

## Uso rápido
1. Abra a aplicação.
2. Vá até o catálogo/itens e cadastre suas peças (adicione imagem, tipo e detalhes).
3. Monte looks combinando peças e registre ocasiões e datas.
4. Registre usos das peças e dos looks.
5. Controle lavagens e seus detalhes.
6. Use o módulo de empréstimos para não esquecer quem está com cada peça.
7. Acompanhe estatísticas nas telas dedicadas.

## Persistência de dados
- Os dados são salvos na pasta `dados/` (criada automaticamente na primeira execução).
- Arquivos comuns: `itens.dat`, `looks.dat`, `lavagens.dat`, `config.dat`.
- Para backup simples, copie a pasta `dados/` para outro local.
- Para reiniciar do zero, apague o conteúdo de `dados/` (você perderá os registros).

## Notas
- Execute a aplicação a partir da raiz do repositório para garantir a leitura/escrita correta em `dados/`.
- O projeto não depende de bibliotecas externas; apenas do módulo padrão `java.desktop` para a interface Swing.

---
GVP — Gestor de Vestuário Pessoal. Organize seu armário com praticidade, visualize, analise e mantenha tudo sob controle.