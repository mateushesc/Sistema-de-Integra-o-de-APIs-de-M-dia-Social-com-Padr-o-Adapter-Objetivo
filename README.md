======================================================
 PROJETO: SISTEMA UNIFICADO DE GERENCIAMENTO DE REDES SOCIAIS (JAVA)
======================================================

1. DESCRICAO DO PROJETO
----------------------
Este projeto implementa um Sistema de Gerenciamento de Midias Sociais que oferece uma interface unificada para interagir com diversas plataformas (Twitter, Instagram, LinkedIn, TikTok). O objetivo principal é isolar a complexidade das APIs de terceiros, permitindo que o cliente (GerenciadorMidiaSocial) publique conteudo e colete estatisticas de forma transparente, independentemente da rede social.

O projeto foi desenhado utilizando o padrao Adapter, complementado pelos padroes Factory e Strategy, para garantir alta flexibilidade, extensibilidade e baixo acoplamento.

2. ARQUITETURA E DESIGN PATTERNS
--------------------------------

2.1. PADRAO ADAPTER (Estrutural)
    - Proposito: Permite que classes com interfaces incompativeis trabalhem juntas.
    - Implementacao:
        - TARGET (Alvo): Interface PlataformaSocial (metodos publicar() e getEstatisticas()).
        - CLIENTE: Classe GerenciadorMidiaSocial.
        - ADAPTEE (Adaptado): Classes simuladas TwitterAPI, InstagramAPI, LinkedInAPI, TikTokAPI.
        - ADAPTER: Classes TwitterAdapter, InstagramAdapter, LinkedInAdapter, TikTokAdapter.
    - Funcao: Cada Adapter 'traduz' as chamadas unificadas da PlataformaSocial para os metodos especificos da sua respectiva API (ex: TikTokAdapter.publicar() chama TikTokAPI.uploadVideo()).

2.2. PADRAO FACTORY (Criacional)
    - Proposito: Centralizar e encapsular a logica de criacao de objetos.
    - Implementacao:
        - Classe PlataformaFactory: Responsavel por instanciar o Adapter correto com base no enum TipoPlataforma solicitado.
    - Funcao: O GerenciadorMidiaSocial nao precisa saber como criar um TwitterAdapter; ele apenas solicita um Adapter do tipo TWITTER a Factory.

2.3. PADRAO STRATEGY (Comportamental)
    - Proposito: Define uma familia de algoritmos, encapsula cada um deles e os torna intercambiaveis.
    - Implementacao:
        - CONTEXTO: Os Adapters (TwitterAdapter, InstagramAdapter, etc.).
        - INTERFACE STRATEGY: Interface FormatacaoStrategy (metodos validar() e formatarTexto()).
        - ESTRATEGIAS CONCRETAS: TwitterFormatacaoStrategy, InstagramFormatacaoStrategy, etc.
    - Funcao: Permite que cada Adapter use uma estrategia diferente para aplicar regras de formatacao e validacao (ex: limite de caracteres, obrigatoriedade de midia) antes de enviar o conteudo a API.

3. ESTRUTURA DE PASTAS (Padrao Maven)
-------------------------------------
O codigo-fonte esta organizado sob o diretorio 'src/main/java' com a seguinte hierarquia de pacotes:

/
|-- Main.java         (Classe de demonstracao)
|
|-- core/             (Interface alvo e Cliente)
|   |-- PlataformaSocial.java
|   |-- GerenciadorMidiaSocial.java
|
|-- model/            (Modelos de dados unificados)
|   |-- Publicacao.java
|   |-- Estatisticas.java
|
|-- factory/          (Fabrica de Adapters)
|   |-- PlataformaFactory.java
|
|-- strategy/         (Regras de formatacao e validacao)
|   |-- FormatacaoStrategy.java
|   |-- TwitterFormatacaoStrategy.java
|   |-- InstagramFormatacaoStrategy.java
|   |-- LinkedInFormatacaoStrategy.java
|   |-- TikTokFormatacaoStrategy.java
|
|-- adapters/         (Implementacoes do padrao Adapter)
    |-- TwitterAdapter.java
    |-- InstagramAdapter.java
    |-- LinkedInAdapter.java
    |-- TikTokAdapter.java
    |
    |-- api/          (APIs Simuladas / Adaptees)
        |-- TwitterAPI.java
        |-- InstagramAPI.java
        |-- LinkedInAPI.java
        |-- TikTokAPI.java

4. COMO EXECUTAR
----------------
1.  REQUISITOS: Java Development Kit (JDK) e Maven instalados.
2.  COMPILACAO (via terminal/linha de comando, no diretorio raiz do projeto):
    mvn clean install
3.  EXECUCAO:
    A classe principal para demonstracao e 'Main'.
    (Os comandos de execucao podem variar dependendo da IDE ou do JAR gerado).

======================================================