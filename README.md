🧭1. Padrão Strategy (Formas de Pagamento)
O Problema que Resolve
Sem o Strategy, uma classe de negócio como CarrinhoDeCompras precisaria de uma estrutura condicional gigante para tratar cada forma de pagamento. Toda vez que uma nova forma fosse criada (Ex: adicionar pagamento em Dinheiro), o código existente teria de ser modificado, violando o princípio de design de que o código testado deve estar fechado para alterações.

Como foi Resolvido
A classe CarrinhoDeCompras não conhece nenhuma implementação real de pagamento. Ela depende exclusivamente da interface EstrategiaPagamento. Na classe MainStrategy, o utilizador escolhe a opção no terminal e a estratégia correspondente é injetada no carrinho dinamicamente via polimorfismo.

Como Testar o Fluxo
Execute a classe MainStrategy.java. A consola exibirá o valor fixo de R$ 200,00 e solicitará o método de pagamento:

PIX: Gera o log simulando o QR Code.

Cartão de Crédito: Solicita dinamicamente o Nome do Titular, Número do Cartão e o código de segurança (CVC).

Dinheiro: Simula o recebimento físico e a abertura da gaveta do caixa.

🎛️ 2. Padrão Command (Controle Remoto Universal)
O Problema que Resolve
Evita o acoplamento forte entre o objeto que dispara um evento (ex: um botão de um comando ou de uma interface gráfica) e o objeto que realmente executa a ação (ex: uma Lâmpada ou um Motor). O botão disparador não precisa saber os métodos internos e específicos do recetor.

Como foi Resolvido
Transformamos a ação de ligar ou desligar num objeto independente que implementa a interface Comando. O ControleRemoto possui apenas um atributo genérico do tipo Comando e um método único pressionarBotao(). Ao mudar o comando guardado no controlo, o mesmo botão físico realiza ações completamente diferentes.

Como Testar o Fluxo
Execute a classe MainCommand.java. A consola entrará num loop contínuo (while) simulando as ações de uma pessoa com o comando na mão:

A opção 1 configura o comando com a ação de Ligar a Luz e dispara o botão.

A opção 2 configura o mesmo comando com a ação de Desligar a Luz e dispara o botão.

A opção 3 quebra o loop, finaliza o programa e desliga o sistema.

📊 Diferenças Cruciais entre os Padrões (Para Defesa no Trabalho)
Ao apresentar e defender o projeto perante o professor, lembre-se da distinção conceitual:

Strategy foca no COMO: O contexto sabe a ação macro que vai executar (Pagar), mas altera de forma transparente o algoritmo que realiza a tarefa.

Command foca no O QUÊ e QUANDO: O invocador (Controle) não sabe o que a ação faz internamente. Ele apenas empacota a solicitação num objeto para ser disparada por um gatilho qualquer, permitindo também facilidades como filas de processamento e histórico de ações (Undo/Redo).

🚀 Como Executar o Projeto
Certifique-se de ter o Java JDK instalado (versão 8 ou superior).

Abra o projeto no seu IDE de preferência (IntelliJ IDEA ou Eclipse).

Aguarde a indexação do projeto.

Para testar o primeiro padrão, execute o ficheiro: src/strategy/MainStrategy.java.

Para testar o segundo padrão, execute o ficheiro: src/command/MainCommand.java.
