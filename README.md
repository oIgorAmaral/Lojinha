Lojinha Online - Simulação de Sistema Monolítico
Este repositório contém os artefatos desenvolvidos para a atividade de modelagem e simulação de um sistema de lojinha online, baseado em um Diagrama N0.

Estrutura do Projeto
O repositório é composto pelos artefatos visuais e pelo código-fonte da simulação:

Diagrama de Atividades: Arquivo Digramas de Atividades.jpeg na raiz do projeto.

Diagrama Entidade-Relacionamento (DER): Arquivo Diagrama Entidade-Relacionamento.jpeg na raiz do projeto.

Código-fonte Java: Estruturado a partir da pasta src/main/java, subdividido em:

model/: Contém as entidades de dados do sistema (Cliente, Produto, Pedido, ItemPedido).

service/: Contém as regras de negócio e integrações (LojaMonolito, ServicoPagamentoExterno).

Main.java: Classe principal responsável por instanciar a aplicação e executar a simulação funcional.

Principais Decisões Arquiteturais
A aplicação foi desenvolvida utilizando o paradigma de Orientação a Objetos em Java, refletindo uma arquitetura cliente-servidor monolítica. As principais decisões incluem:

Monolito: Todas as responsabilidades (gerenciamento de clientes, catálogo, pedidos e comunicação de pagamento) estão centralizadas em uma única aplicação backend.

Simulação em Memória: Como exigido, não há uso de banco de dados real. Os clientes e produtos são instanciados e mantidos estaticamente em memória dentro da classe LojaMonolito.

Ausência de Interface Gráfica: A aplicação funciona via console, focando apenas na lógica da API e no fluxo de chamadas simuladas na classe Main.

Aplicação do Padrão Singleton
Onde foi aplicado:
Na classe ServicoPagamentoExterno, localizada no pacote service.

Como foi aplicado:
A classe foi implementada com um construtor privado, impedindo sua instanciação externa direta. Ela possui um atributo estático privado do seu próprio tipo (instancia) e um método público estático getInstance(). Esse método verifica se a instância já existe; se não, ele a cria. Em seguida, retorna a única instância disponível para toda a aplicação.

Justificativa:
O padrão Singleton foi utilizado neste contexto para garantir que exista estritamente uma única instância gerenciando a comunicação com o serviço financeiro externo durante todo o ciclo de vida da aplicação. Isso centraliza o processamento dos pagamentos, fornecendo um ponto global de acesso e evitando o consumo desnecessário de memória e recursos de rede que ocorreria caso uma nova conexão fosse criada para cada pedido finalizado.
