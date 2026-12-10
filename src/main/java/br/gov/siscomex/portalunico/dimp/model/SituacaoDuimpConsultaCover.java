package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SituacaoDuimpConsultaCover", propOrder =
        {"situacaoDuimp", "dataDesembaraco", "situacaoAnaliseRetificacao", "situacaoLicenciamento", "situacaoConferenciaAduaneira", "situacaoConferenciaAnuente"
        })

@XmlRootElement(name = "SituacaoDuimpConsultaCover")
/**
 * Tipos de situações e controles da declaração única de importação.
 **/
@ApiModel(description = "Tipos de situações e controles da declaração única de importação.")
public class SituacaoDuimpConsultaCover {


    @XmlType(name = "SituacaoDuimpEnum")
    @XmlEnum(String.class)
    public enum SituacaoDuimpEnum {

        @XmlEnumValue("EM_ELABORACAO")
        @JsonProperty("EM_ELABORACAO")
        EM_ELABORACAO("EM_ELABORACAO"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_VINCULACAO_CARGA")
        @JsonProperty("ELABORADA_AGUARDANDO_VINCULACAO_CARGA")
        ELABORADA_AGUARDANDO_VINCULACAO_CARGA("ELABORADA_AGUARDANDO_VINCULACAO_CARGA"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_PCCE")
        @JsonProperty("ELABORADA_AGUARDANDO_PCCE")
        ELABORADA_AGUARDANDO_PCCE("ELABORADA_AGUARDANDO_PCCE"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_DESVINCULACAO_CARGA")
        @JsonProperty("ELABORADA_AGUARDANDO_DESVINCULACAO_CARGA")
        ELABORADA_AGUARDANDO_DESVINCULACAO_CARGA("ELABORADA_AGUARDANDO_DESVINCULACAO_CARGA"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_PROCESSAMENTO_DRAWBACK")
        @JsonProperty("ELABORADA_AGUARDANDO_PROCESSAMENTO_DRAWBACK")
        ELABORADA_AGUARDANDO_PROCESSAMENTO_DRAWBACK("ELABORADA_AGUARDANDO_PROCESSAMENTO_DRAWBACK"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK")
        @JsonProperty("ELABORADA_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK")
        ELABORADA_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK("ELABORADA_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_CRIACAO_ESTOQUE")
        @JsonProperty("ELABORADA_AGUARDANDO_CRIACAO_ESTOQUE")
        ELABORADA_AGUARDANDO_CRIACAO_ESTOQUE("ELABORADA_AGUARDANDO_CRIACAO_ESTOQUE"),

        @XmlEnumValue("ELABORADA_AGUARDANDO_EXCLUSAO_ESTOQUE")
        @JsonProperty("ELABORADA_AGUARDANDO_EXCLUSAO_ESTOQUE")
        ELABORADA_AGUARDANDO_EXCLUSAO_ESTOQUE("ELABORADA_AGUARDANDO_EXCLUSAO_ESTOQUE"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_EM_ELABORACAO")
        @JsonProperty("SOLICITACAO_RETIFICACAO_EM_ELABORACAO")
        SOLICITACAO_RETIFICACAO_EM_ELABORACAO("SOLICITACAO_RETIFICACAO_EM_ELABORACAO"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_VINCULACAO_CARGA_NOVA")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_VINCULACAO_CARGA_NOVA")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_VINCULACAO_CARGA_NOVA("SOLICITACAO_RETIFICACAO_AGUARDANDO_VINCULACAO_CARGA_NOVA"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_ANTIGA")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_ANTIGA")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_ANTIGA("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_ANTIGA"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_PAGAMENTO")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_PAGAMENTO")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_PAGAMENTO("SOLICITACAO_RETIFICACAO_AGUARDANDO_PAGAMENTO"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_NOVA")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_NOVA")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_NOVA("SOLICITACAO_RETIFICACAO_AGUARDANDO_DESVINCULACAO_CARGA_NOVA"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_PROCESSAMENTO_DRAWBACK")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_PROCESSAMENTO_DRAWBACK")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_PROCESSAMENTO_DRAWBACK("SOLICITACAO_RETIFICACAO_AGUARDANDO_PROCESSAMENTO_DRAWBACK"),

        @XmlEnumValue("SOLICITACAO_RETIFICACAO_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK")
        @JsonProperty("SOLICITACAO_RETIFICACAO_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK")
        SOLICITACAO_RETIFICACAO_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK("SOLICITACAO_RETIFICACAO_AGUARDANDO_ROLLBACK_PROCESSAMENTO_DRAWBACK"),

        @XmlEnumValue("REGISTRADA_AGUARDANDO_CANAL")
        @JsonProperty("REGISTRADA_AGUARDANDO_CANAL")
        REGISTRADA_AGUARDANDO_CANAL("REGISTRADA_AGUARDANDO_CANAL"),

        @XmlEnumValue("EM_CONFERENCIA_SELECIONADA")
        @JsonProperty("EM_CONFERENCIA_SELECIONADA")
        EM_CONFERENCIA_SELECIONADA("EM_CONFERENCIA_SELECIONADA"),

        @XmlEnumValue("DESEMBARACADA_AGUARDANDO_PENDENCIA")
        @JsonProperty("DESEMBARACADA_AGUARDANDO_PENDENCIA")
        DESEMBARACADA_AGUARDANDO_PENDENCIA("DESEMBARACADA_AGUARDANDO_PENDENCIA"),

        @XmlEnumValue("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA")
        @JsonProperty("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA")
        DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA"),

        @XmlEnumValue("DESEMBARACADA_CARGA_ENTREGUE")
        @JsonProperty("DESEMBARACADA_CARGA_ENTREGUE")
        DESEMBARACADA_CARGA_ENTREGUE("DESEMBARACADA_CARGA_ENTREGUE"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        @JsonProperty("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA")
        @JsonProperty("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA")
        ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_CARGA_ENTREGUE")
        @JsonProperty("ENTREGA_ANTECIPADA_CARGA_ENTREGUE")
        ENTREGA_ANTECIPADA_CARGA_ENTREGUE("ENTREGA_ANTECIPADA_CARGA_ENTREGUE"),

        @XmlEnumValue("CANCELADA_PELA_ADUANA")
        @JsonProperty("CANCELADA_PELA_ADUANA")
        CANCELADA_PELA_ADUANA("CANCELADA_PELA_ADUANA"),

        @XmlEnumValue("CANCELADA_POR_APURACAO")
        @JsonProperty("CANCELADA_POR_APURACAO")
        CANCELADA_POR_APURACAO("CANCELADA_POR_APURACAO");


        private final String value;

        SituacaoDuimpEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoDuimpEnum fromValue(String v) {
            for (SituacaoDuimpEnum b : SituacaoDuimpEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoDuimpEnum");
        }
    }

    @XmlElement(name = "situacaoDuimp")
    @ApiModelProperty(example = "REGISTRADA_AGUARDANDO_CANAL", value = "Situação da versão vigente da Duimp.<br>Domínio:")
    /**
     * Situação da versão vigente da Duimp.<br>Domínio:
     **/
    private SituacaoDuimpEnum situacaoDuimp = null;

    @XmlElement(name = "dataDesembaraco")
    @ApiModelProperty(value = "Data e hora do desembaraço.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data e hora do desembaraço.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private OffsetDateTime dataDesembaraco = null;


    @XmlType(name = "SituacaoAnaliseRetificacaoEnum")
    @XmlEnum(String.class)
    public enum SituacaoAnaliseRetificacaoEnum {

        @XmlEnumValue("NA")
        @JsonProperty("NA")
        NA("NA"),

        @XmlEnumValue("PENDENTE_AGUARDANDO_ANALISE_RISCO")
        @JsonProperty("PENDENTE_AGUARDANDO_ANALISE_RISCO")
        PENDENTE_AGUARDANDO_ANALISE_RISCO("PENDENTE_AGUARDANDO_ANALISE_RISCO"),

        @XmlEnumValue("PENDENTE_AGUARDANDO_ANALISE_MANUAL")
        @JsonProperty("PENDENTE_AGUARDANDO_ANALISE_MANUAL")
        PENDENTE_AGUARDANDO_ANALISE_MANUAL("PENDENTE_AGUARDANDO_ANALISE_MANUAL"),

        @XmlEnumValue("DEFERIDA")
        @JsonProperty("DEFERIDA")
        DEFERIDA("DEFERIDA"),

        @XmlEnumValue("DEFERIDA_COM_EXIGENCIA")
        @JsonProperty("DEFERIDA_COM_EXIGENCIA")
        DEFERIDA_COM_EXIGENCIA("DEFERIDA_COM_EXIGENCIA"),

        @XmlEnumValue("SEM_ANALISE")
        @JsonProperty("SEM_ANALISE")
        SEM_ANALISE("SEM_ANALISE"),

        @XmlEnumValue("SEM_ANALISE_POR_CANCELAMENTO")
        @JsonProperty("SEM_ANALISE_POR_CANCELAMENTO")
        SEM_ANALISE_POR_CANCELAMENTO("SEM_ANALISE_POR_CANCELAMENTO"),

        @XmlEnumValue("DEFERIDA_AUTOMATICAMENTE")
        @JsonProperty("DEFERIDA_AUTOMATICAMENTE")
        DEFERIDA_AUTOMATICAMENTE("DEFERIDA_AUTOMATICAMENTE");


        private final String value;

        SituacaoAnaliseRetificacaoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoAnaliseRetificacaoEnum fromValue(String v) {
            for (SituacaoAnaliseRetificacaoEnum b : SituacaoAnaliseRetificacaoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoAnaliseRetificacaoEnum");
        }
    }

    @XmlElement(name = "situacaoAnaliseRetificacao")
    @ApiModelProperty(value = "Situação da versão vigente da Duimp.<br>Domínio:")
    /**
     * Situação da versão vigente da Duimp.<br>Domínio:
     **/
    private SituacaoAnaliseRetificacaoEnum situacaoAnaliseRetificacao = null;


    @XmlType(name = "SituacaoLicenciamentoEnum")
    @XmlEnum(String.class)
    public enum SituacaoLicenciamentoEnum {

        @XmlEnumValue("DISPENSADO")
        @JsonProperty("DISPENSADO")
        DISPENSADO("DISPENSADO"),

        @XmlEnumValue("DEFERIDO")
        @JsonProperty("DEFERIDO")
        DEFERIDO("DEFERIDO"),

        @XmlEnumValue("PENDENTE")
        @JsonProperty("PENDENTE")
        PENDENTE("PENDENTE"),

        @XmlEnumValue("IMPEDIDO")
        @JsonProperty("IMPEDIDO")
        IMPEDIDO("IMPEDIDO");


        private final String value;

        SituacaoLicenciamentoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoLicenciamentoEnum fromValue(String v) {
            for (SituacaoLicenciamentoEnum b : SituacaoLicenciamentoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoLicenciamentoEnum");
        }
    }

    @XmlElement(name = "situacaoLicenciamento")
    @ApiModelProperty(example = "DISPENSADO", value = "Tipos de situações do licenciamento.<br>Domínio:")
    /**
     * Tipos de situações do licenciamento.<br>Domínio:
     **/
    private SituacaoLicenciamentoEnum situacaoLicenciamento = null;

    @XmlElement(name = "situacaoConferenciaAduaneira")
    @ApiModelProperty(value = "")
    @Valid
    private List<SituacaoConferenciaAduaneiraCover> situacaoConferenciaAduaneira = null;

    @XmlElement(name = "situacaoConferenciaAnuente")
    @ApiModelProperty(value = "")
    @Valid
    private List<SituacaoConferenciaAnuenteCover> situacaoConferenciaAnuente = null;

    /**
     * Situação da versão vigente da Duimp.&lt;br&gt;Domínio:
     *
     * @return situacaoDuimp
     **/
    @JsonProperty("situacaoDuimp")
    public String getSituacaoDuimp() {
        if (situacaoDuimp == null) {
            return null;
        }
        return situacaoDuimp.value();
    }

    public void setSituacaoDuimp(SituacaoDuimpEnum situacaoDuimp) {
        this.situacaoDuimp = situacaoDuimp;
    }

    public SituacaoDuimpConsultaCover situacaoDuimp(SituacaoDuimpEnum situacaoDuimp) {
        this.situacaoDuimp = situacaoDuimp;
        return this;
    }

    /**
     * Data e hora do desembaraço.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataDesembaraco
     **/
    @JsonProperty("dataDesembaraco")
    public OffsetDateTime getDataDesembaraco() {
        return dataDesembaraco;
    }

    public void setDataDesembaraco(OffsetDateTime dataDesembaraco) {
        this.dataDesembaraco = dataDesembaraco;
    }

    public SituacaoDuimpConsultaCover dataDesembaraco(OffsetDateTime dataDesembaraco) {
        this.dataDesembaraco = dataDesembaraco;
        return this;
    }

    /**
     * Situação da versão vigente da Duimp.&lt;br&gt;Domínio:
     *
     * @return situacaoAnaliseRetificacao
     **/
    @JsonProperty("situacaoAnaliseRetificacao")
    public String getSituacaoAnaliseRetificacao() {
        if (situacaoAnaliseRetificacao == null) {
            return null;
        }
        return situacaoAnaliseRetificacao.value();
    }

    public void setSituacaoAnaliseRetificacao(SituacaoAnaliseRetificacaoEnum situacaoAnaliseRetificacao) {
        this.situacaoAnaliseRetificacao = situacaoAnaliseRetificacao;
    }

    public SituacaoDuimpConsultaCover situacaoAnaliseRetificacao(SituacaoAnaliseRetificacaoEnum situacaoAnaliseRetificacao) {
        this.situacaoAnaliseRetificacao = situacaoAnaliseRetificacao;
        return this;
    }

    /**
     * Tipos de situações do licenciamento.&lt;br&gt;Domínio:
     *
     * @return situacaoLicenciamento
     **/
    @JsonProperty("situacaoLicenciamento")
    public String getSituacaoLicenciamento() {
        if (situacaoLicenciamento == null) {
            return null;
        }
        return situacaoLicenciamento.value();
    }

    public void setSituacaoLicenciamento(SituacaoLicenciamentoEnum situacaoLicenciamento) {
        this.situacaoLicenciamento = situacaoLicenciamento;
    }

    public SituacaoDuimpConsultaCover situacaoLicenciamento(SituacaoLicenciamentoEnum situacaoLicenciamento) {
        this.situacaoLicenciamento = situacaoLicenciamento;
        return this;
    }

    /**
     * Get situacaoConferenciaAduaneira
     *
     * @return situacaoConferenciaAduaneira
     **/
    @JsonProperty("situacaoConferenciaAduaneira")
    public List<SituacaoConferenciaAduaneiraCover> getSituacaoConferenciaAduaneira() {
        return situacaoConferenciaAduaneira;
    }

    public void setSituacaoConferenciaAduaneira(List<SituacaoConferenciaAduaneiraCover> situacaoConferenciaAduaneira) {
        this.situacaoConferenciaAduaneira = situacaoConferenciaAduaneira;
    }

    public SituacaoDuimpConsultaCover situacaoConferenciaAduaneira(List<SituacaoConferenciaAduaneiraCover> situacaoConferenciaAduaneira) {
        this.situacaoConferenciaAduaneira = situacaoConferenciaAduaneira;
        return this;
    }

    public SituacaoDuimpConsultaCover addSituacaoConferenciaAduaneiraItem(SituacaoConferenciaAduaneiraCover situacaoConferenciaAduaneiraItem) {
        this.situacaoConferenciaAduaneira.add(situacaoConferenciaAduaneiraItem);
        return this;
    }

    /**
     * Get situacaoConferenciaAnuente
     *
     * @return situacaoConferenciaAnuente
     **/
    @JsonProperty("situacaoConferenciaAnuente")
    public List<SituacaoConferenciaAnuenteCover> getSituacaoConferenciaAnuente() {
        return situacaoConferenciaAnuente;
    }

    public void setSituacaoConferenciaAnuente(List<SituacaoConferenciaAnuenteCover> situacaoConferenciaAnuente) {
        this.situacaoConferenciaAnuente = situacaoConferenciaAnuente;
    }

    public SituacaoDuimpConsultaCover situacaoConferenciaAnuente(List<SituacaoConferenciaAnuenteCover> situacaoConferenciaAnuente) {
        this.situacaoConferenciaAnuente = situacaoConferenciaAnuente;
        return this;
    }

    public SituacaoDuimpConsultaCover addSituacaoConferenciaAnuenteItem(SituacaoConferenciaAnuenteCover situacaoConferenciaAnuenteItem) {
        this.situacaoConferenciaAnuente.add(situacaoConferenciaAnuenteItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SituacaoDuimpConsultaCover {\n" +
                "    situacaoDuimp: " + toIndentedString(situacaoDuimp) + "\n" +
                "    dataDesembaraco: " + toIndentedString(dataDesembaraco) + "\n" +
                "    situacaoAnaliseRetificacao: " + toIndentedString(situacaoAnaliseRetificacao) + "\n" +
                "    situacaoLicenciamento: " + toIndentedString(situacaoLicenciamento) + "\n" +
                "    situacaoConferenciaAduaneira: " + toIndentedString(situacaoConferenciaAduaneira) + "\n" +
                "    situacaoConferenciaAnuente: " + toIndentedString(situacaoConferenciaAnuente) + "\n" +
                "}";
        return sb;
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private static String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
