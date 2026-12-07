// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.model;

// Enum: conjunto fechado de valores aceitos; mantenha SQL e JSON consistentes.
public enum StatusReserva {
    AGENDADA,
    CANCELADA,
    CONCLUIDA
}
