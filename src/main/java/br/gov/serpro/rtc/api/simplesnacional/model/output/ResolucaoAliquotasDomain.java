package br.gov.serpro.rtc.api.simplesnacional.model.output;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * Bloco {@code resolucaoAliquotas} da resposta do endpoint não assistido: o
 * cabeçalho da linha de alíquotas usada ({@link ResolucaoAliquotasNaoAssistidoDomain}:
 * {@code fatorR} e {@code indSublimite}), a resolução de cada item
 * ({@link ResolucaoAliquotaItemDomain}) e os avisos da operação.
 *
 * <p>Ausente no endpoint clássico e quando o regime é {@code SOMENTE_RECEITA}.
 *
 */
@Schema(description = "Resolução das alíquotas efetivas por item",
        oneOf = { ResolucaoAliquotasNaoAssistidoDomain.class })
public sealed interface ResolucaoAliquotasDomain
        permits ResolucaoAliquotasNaoAssistidoDomain {

    /** Resolução de cada item, na ordem dos itens de entrada. */
    List<ResolucaoAliquotaItemDomain> itens();

    /** Avisos da operação, que não bloqueiam o cálculo. */
    List<String> avisos();
}
