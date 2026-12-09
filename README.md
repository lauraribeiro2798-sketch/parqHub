*ParQhub- Laura Maria Eduarda Ribeiro- RA:12525131025
* *Refatoração de Código e Qualidade (SonarQube):*
  * Substituição de injeção de dependência via atributo (@Autowired em campos) por injeção via construtor (AdminManageSlotController).
  * Redução da complexidade cognitiva de métodos e extração de constantes para evitar literais duplicados.
  * Ajustes de boas práticas em datas/horários (ZoneId) e remoção de recursos de depuração em produção.
* *Correção de Bugs e Configuração:*
  * Ajustes nas configurações de banco de dados (application.properties e db.sql) e dependências (pom.xml).
* *Testes Automatizados:*
  * Criação e atualização de testes unitários para validação das regras de negócio (ParkingLotServiceTest e PaymentProcessingServiceTest)
