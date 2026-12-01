Sistema acadêmico de locação de veículos em Java e foco na integração de padrões de projeto.

## Padrões de Projeto Utilizados

### Criacionais
- **Singleton:** instâncias únicas para os estados de reserva (`ReservaPendente`, `ReservaConfirmada`, `ReservaCancelada`) e locação (`LocacaoAtiva`, `LocacaoEncerrada`).
- **Factory Method:** `GeradorContrato` instancia `ContratoDigital` ou `ContratoFisico` dinamicamente via `Class.forName`.
- **Prototype:** `Veiculo` implementa `Cloneable` para clonar veículos da frota exigindo uma nova placa.
- **Builder:** `ReservaBuilder` constrói instâncias de `Reserva` passo a passo com validações.

### Estruturais
- **Facade:** `App` centraliza o fluxo principal (cadastros, reservas, retiradas e devoluções).
- **Decorator:** `TarifaDecorator` (`AdicionalSeguro`, `AdicionalGps`, `AdicionalCadeiraBebe`) adiciona opcionais sobre qualquer `CalculoTarifa`.
- **Flyweight:** `CategoriaFactory` reutiliza instâncias compartilhadas de `Categoria` em memória.

### Comportamentais
- **Strategy:** `CalculoTarifa` (`TarifaDiariaComum`, `TarifaSemanalComDesconto`) define a regra de cálculo da reserva.
- **State:** `EstadoReserva` e `EstadoLocacao` controlam as transições válidas de `Reserva` e `Locacao`.
- **Template Method:** `Contrato` define a estrutura fixa de geração do contrato com gancho abstrato para cláusulas específicas.
- **Observer:** `Cliente` (`Observer`) recebe notificações automáticas de `Reserva` e `Locacao` (`Observable`).
- **Memento:** `Reserva` armazena o histórico de `EstadoReserva` e permite restaurar estados anteriores.
