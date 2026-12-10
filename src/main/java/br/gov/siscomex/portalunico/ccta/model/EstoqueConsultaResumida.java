package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EstoqueConsultaResumida", propOrder =
        {"dataHoraSituacaoAtual", "identificacaoViagem", "pesoBrutoEstoque", "placa", "quantidadeVolumesEstoque", "recintoAduaneiro", "situacaoAtual", "situacaoCarregamento", "unidadeRfb"
        })

@XmlRootElement(name = "EstoqueConsultaResumida")
public class EstoqueConsultaResumida {

    @XmlElement(name = "dataHoraSituacaoAtual")
    @ApiModelProperty(example = "12/02/2021 21:21", value = "Data / Hora de atualização do registro na tabela de estoque. A cada momento em que o registro é alterado, esta data é atualizada.<br/> ")
    /**
     * Data / Hora de atualização do registro na tabela de estoque. A cada momento em que o registro é alterado, esta data é atualizada.<br/>
     **/
    private String dataHoraSituacaoAtual = null;

    @XmlElement(name = "identificacaoViagem")
    @ApiModelProperty(example = "XX099020200922MIA", value = "Número de identificação do manifesto<br/>Tamanho: 17")
    /**
     * Número de identificação do manifesto<br/>Tamanho: 17
     **/
    private String identificacaoViagem = null;

    @XmlElement(name = "pesoBrutoEstoque")
    @ApiModelProperty(example = "55.0", value = "Peso do volume transportado. Quando for granel, esse campo será nulo.<br/>Tamanho: 10,3<br/> Formato: Decimal, com até 3 casas decimais separadas por ponto. ")
    @Valid
    /**
     * Peso do volume transportado. Quando for granel, esse campo será nulo.<br/>Tamanho: 10,3<br/> Formato: Decimal, com até 3 casas decimais separadas por ponto.
     **/
    private BigDecimal pesoBrutoEstoque = null;

    @XmlElement(name = "placa")
    @ApiModelProperty(value = "Placa do veiculo que está carregando o estoque (Situação Carregada)")
    /**
     * Placa do veiculo que está carregando o estoque (Situação Carregada)
     **/
    private String placa = null;

    @XmlElement(name = "quantidadeVolumesEstoque")
    @ApiModelProperty(example = "780.348", value = "Quantidade total de volumes transportados. Quando for granel, aqui constará o peso do produto<br/>Tamanho: 10,3<br/> Formato: Decimal, com até 3 casas decimais separadas por ponto. ")
    @Valid
    /**
     * Quantidade total de volumes transportados. Quando for granel, aqui constará o peso do produto<br/>Tamanho: 10,3<br/> Formato: Decimal, com até 3 casas decimais separadas por ponto.
     **/
    private BigDecimal quantidadeVolumesEstoque = null;

    @XmlElement(name = "recintoAduaneiro")
    @ApiModelProperty(example = "8911101", value = "Código do Recinto Aduaneiro.<br/>Tamanho: 7<br/> Formato: inteiro com até 7 dígitos")
    /**
     * Código do Recinto Aduaneiro.<br/>Tamanho: 7<br/> Formato: inteiro com até 7 dígitos
     **/
    private String recintoAduaneiro = null;

    @XmlElement(name = "situacaoAtual")
    @ApiModelProperty(example = "Em área de transferência", value = "Descrição da situação do estoque da carga<br/> ")
    /**
     * Descrição da situação do estoque da carga<br/>
     **/
    private String situacaoAtual = null;


    @XmlType(name = "SituacaoCarregamentoEnum")
    @XmlEnum(String.class)
    public enum SituacaoCarregamentoEnum {

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N"),

        @XmlEnumValue("C")
        @JsonProperty("C")
        C("C"),

        @XmlEnumValue("D")
        @JsonProperty("D")
        D("D");


        private final String value;

        SituacaoCarregamentoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoCarregamentoEnum fromValue(String v) {
            for (SituacaoCarregamentoEnum b : SituacaoCarregamentoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoCarregamentoEnum");
        }
    }

    @XmlElement(name = "situacaoCarregamento")
    @ApiModelProperty(example = "N", value = "Indicador que relata a situação do carregamento. (N - Não se aplica, C - Carregada, D - Descarregada)")
    /**
     * Indicador que relata a situação do carregamento. (N - Não se aplica, C - Carregada, D - Descarregada)
     **/
    private SituacaoCarregamentoEnum situacaoCarregamento = null;

    @XmlElement(name = "unidadeRfb")
    @ApiModelProperty(example = "0817600", value = "Código da UL<br/> Tamanho: 7<br/> Formato: AAAAAAA")
    /**
     * Código da UL<br/> Tamanho: 7<br/> Formato: AAAAAAA
     **/
    private String unidadeRfb = null;

    /**
     * Data / Hora de atualização do registro na tabela de estoque. A cada momento em que o registro é alterado, esta data é atualizada.&lt;br/&gt;
     *
     * @return dataHoraSituacaoAtual
     **/
    @JsonProperty("dataHoraSituacaoAtual")
    public String getDataHoraSituacaoAtual() {
        return dataHoraSituacaoAtual;
    }

    public void setDataHoraSituacaoAtual(String dataHoraSituacaoAtual) {
        this.dataHoraSituacaoAtual = dataHoraSituacaoAtual;
    }

    public EstoqueConsultaResumida dataHoraSituacaoAtual(String dataHoraSituacaoAtual) {
        this.dataHoraSituacaoAtual = dataHoraSituacaoAtual;
        return this;
    }

    /**
     * Número de identificação do manifesto&lt;br/&gt;Tamanho: 17
     *
     * @return identificacaoViagem
     **/
    @JsonProperty("identificacaoViagem")
    public String getIdentificacaoViagem() {
        return identificacaoViagem;
    }

    public void setIdentificacaoViagem(String identificacaoViagem) {
        this.identificacaoViagem = identificacaoViagem;
    }

    public EstoqueConsultaResumida identificacaoViagem(String identificacaoViagem) {
        this.identificacaoViagem = identificacaoViagem;
        return this;
    }

    /**
     * Peso do volume transportado. Quando for granel, esse campo será nulo.&lt;br/&gt;Tamanho: 10,3&lt;br/&gt; Formato: Decimal, com até 3 casas decimais separadas por ponto.
     *
     * @return pesoBrutoEstoque
     **/
    @JsonProperty("pesoBrutoEstoque")
    public BigDecimal getPesoBrutoEstoque() {
        return pesoBrutoEstoque;
    }

    public void setPesoBrutoEstoque(BigDecimal pesoBrutoEstoque) {
        this.pesoBrutoEstoque = pesoBrutoEstoque;
    }

    public EstoqueConsultaResumida pesoBrutoEstoque(BigDecimal pesoBrutoEstoque) {
        this.pesoBrutoEstoque = pesoBrutoEstoque;
        return this;
    }

    /**
     * Placa do veiculo que está carregando o estoque (Situação Carregada)
     *
     * @return placa
     **/
    @JsonProperty("placa")
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public EstoqueConsultaResumida placa(String placa) {
        this.placa = placa;
        return this;
    }

    /**
     * Quantidade total de volumes transportados. Quando for granel, aqui constará o peso do produto&lt;br/&gt;Tamanho: 10,3&lt;br/&gt; Formato: Decimal, com até 3 casas decimais separadas por ponto.
     *
     * @return quantidadeVolumesEstoque
     **/
    @JsonProperty("quantidadeVolumesEstoque")
    public BigDecimal getQuantidadeVolumesEstoque() {
        return quantidadeVolumesEstoque;
    }

    public void setQuantidadeVolumesEstoque(BigDecimal quantidadeVolumesEstoque) {
        this.quantidadeVolumesEstoque = quantidadeVolumesEstoque;
    }

    public EstoqueConsultaResumida quantidadeVolumesEstoque(BigDecimal quantidadeVolumesEstoque) {
        this.quantidadeVolumesEstoque = quantidadeVolumesEstoque;
        return this;
    }

    /**
     * Código do Recinto Aduaneiro.&lt;br/&gt;Tamanho: 7&lt;br/&gt; Formato: inteiro com até 7 dígitos
     *
     * @return recintoAduaneiro
     **/
    @JsonProperty("recintoAduaneiro")
    public String getRecintoAduaneiro() {
        return recintoAduaneiro;
    }

    public void setRecintoAduaneiro(String recintoAduaneiro) {
        this.recintoAduaneiro = recintoAduaneiro;
    }

    public EstoqueConsultaResumida recintoAduaneiro(String recintoAduaneiro) {
        this.recintoAduaneiro = recintoAduaneiro;
        return this;
    }

    /**
     * Descrição da situação do estoque da carga&lt;br/&gt;
     *
     * @return situacaoAtual
     **/
    @JsonProperty("situacaoAtual")
    public String getSituacaoAtual() {
        return situacaoAtual;
    }

    public void setSituacaoAtual(String situacaoAtual) {
        this.situacaoAtual = situacaoAtual;
    }

    public EstoqueConsultaResumida situacaoAtual(String situacaoAtual) {
        this.situacaoAtual = situacaoAtual;
        return this;
    }

    /**
     * Indicador que relata a situação do carregamento. (N - Não se aplica, C - Carregada, D - Descarregada)
     *
     * @return situacaoCarregamento
     **/
    @JsonProperty("situacaoCarregamento")
    public String getSituacaoCarregamento() {
        if (situacaoCarregamento == null) {
            return null;
        }
        return situacaoCarregamento.value();
    }

    public void setSituacaoCarregamento(SituacaoCarregamentoEnum situacaoCarregamento) {
        this.situacaoCarregamento = situacaoCarregamento;
    }

    public EstoqueConsultaResumida situacaoCarregamento(SituacaoCarregamentoEnum situacaoCarregamento) {
        this.situacaoCarregamento = situacaoCarregamento;
        return this;
    }

    /**
     * Código da UL&lt;br/&gt; Tamanho: 7&lt;br/&gt; Formato: AAAAAAA
     *
     * @return unidadeRfb
     **/
    @JsonProperty("unidadeRfb")
    public String getUnidadeRfb() {
        return unidadeRfb;
    }

    public void setUnidadeRfb(String unidadeRfb) {
        this.unidadeRfb = unidadeRfb;
    }

    public EstoqueConsultaResumida unidadeRfb(String unidadeRfb) {
        this.unidadeRfb = unidadeRfb;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EstoqueConsultaResumida {\n" +
                "    dataHoraSituacaoAtual: " + toIndentedString(dataHoraSituacaoAtual) + "\n" +
                "    identificacaoViagem: " + toIndentedString(identificacaoViagem) + "\n" +
                "    pesoBrutoEstoque: " + toIndentedString(pesoBrutoEstoque) + "\n" +
                "    placa: " + toIndentedString(placa) + "\n" +
                "    quantidadeVolumesEstoque: " + toIndentedString(quantidadeVolumesEstoque) + "\n" +
                "    recintoAduaneiro: " + toIndentedString(recintoAduaneiro) + "\n" +
                "    situacaoAtual: " + toIndentedString(situacaoAtual) + "\n" +
                "    situacaoCarregamento: " + toIndentedString(situacaoCarregamento) + "\n" +
                "    unidadeRfb: " + toIndentedString(unidadeRfb) + "\n" +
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
