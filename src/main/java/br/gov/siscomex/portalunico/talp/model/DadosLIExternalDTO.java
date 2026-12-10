package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosLIExternalDTO", propOrder =
        {"dadosGeraisLI", "dadosBasicos", "fornecedor", "mercadoria", "negociacao", "relacaoAnuencias"
        })

@XmlRootElement(name = "DadosLIExternalDTO")
public class DadosLIExternalDTO {

    @XmlElement(name = "dadosGeraisLI")
    @ApiModelProperty(value = "")
    @Valid
    private DadosGeraisLIExternalDTO dadosGeraisLI = null;

    @XmlElement(name = "dadosBasicos")
    @ApiModelProperty(value = "")
    @Valid
    private DadosBasicosExternalDTO dadosBasicos = null;

    @XmlElement(name = "fornecedor")
    @ApiModelProperty(value = "")
    @Valid
    private FornecedorExternalDTO fornecedor = null;

    @XmlElement(name = "mercadoria")
    @ApiModelProperty(value = "")
    @Valid
    private MercadoriaExternalDTO mercadoria = null;

    @XmlElement(name = "negociacao")
    @ApiModelProperty(value = "")
    @Valid
    private NegociacaoExternalDTO negociacao = null;

    @XmlElement(name = "relacaoAnuencias")
    @ApiModelProperty(value = "")
    @Valid
    private List<AnuenciaExternalDTO> relacaoAnuencias = null;

    /**
     * Get dadosGeraisLI
     *
     * @return dadosGeraisLI
     **/
    @JsonProperty("dadosGeraisLI")
    public DadosGeraisLIExternalDTO getDadosGeraisLI() {
        return dadosGeraisLI;
    }

    public void setDadosGeraisLI(DadosGeraisLIExternalDTO dadosGeraisLI) {
        this.dadosGeraisLI = dadosGeraisLI;
    }

    public DadosLIExternalDTO dadosGeraisLI(DadosGeraisLIExternalDTO dadosGeraisLI) {
        this.dadosGeraisLI = dadosGeraisLI;
        return this;
    }

    /**
     * Get dadosBasicos
     *
     * @return dadosBasicos
     **/
    @JsonProperty("dadosBasicos")
    public DadosBasicosExternalDTO getDadosBasicos() {
        return dadosBasicos;
    }

    public void setDadosBasicos(DadosBasicosExternalDTO dadosBasicos) {
        this.dadosBasicos = dadosBasicos;
    }

    public DadosLIExternalDTO dadosBasicos(DadosBasicosExternalDTO dadosBasicos) {
        this.dadosBasicos = dadosBasicos;
        return this;
    }

    /**
     * Get fornecedor
     *
     * @return fornecedor
     **/
    @JsonProperty("fornecedor")
    public FornecedorExternalDTO getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(FornecedorExternalDTO fornecedor) {
        this.fornecedor = fornecedor;
    }

    public DadosLIExternalDTO fornecedor(FornecedorExternalDTO fornecedor) {
        this.fornecedor = fornecedor;
        return this;
    }

    /**
     * Get mercadoria
     *
     * @return mercadoria
     **/
    @JsonProperty("mercadoria")
    public MercadoriaExternalDTO getMercadoria() {
        return mercadoria;
    }

    public void setMercadoria(MercadoriaExternalDTO mercadoria) {
        this.mercadoria = mercadoria;
    }

    public DadosLIExternalDTO mercadoria(MercadoriaExternalDTO mercadoria) {
        this.mercadoria = mercadoria;
        return this;
    }

    /**
     * Get negociacao
     *
     * @return negociacao
     **/
    @JsonProperty("negociacao")
    public NegociacaoExternalDTO getNegociacao() {
        return negociacao;
    }

    public void setNegociacao(NegociacaoExternalDTO negociacao) {
        this.negociacao = negociacao;
    }

    public DadosLIExternalDTO negociacao(NegociacaoExternalDTO negociacao) {
        this.negociacao = negociacao;
        return this;
    }

    /**
     * Get relacaoAnuencias
     *
     * @return relacaoAnuencias
     **/
    @JsonProperty("relacaoAnuencias")
    public List<AnuenciaExternalDTO> getRelacaoAnuencias() {
        return relacaoAnuencias;
    }

    public void setRelacaoAnuencias(List<AnuenciaExternalDTO> relacaoAnuencias) {
        this.relacaoAnuencias = relacaoAnuencias;
    }

    public DadosLIExternalDTO relacaoAnuencias(List<AnuenciaExternalDTO> relacaoAnuencias) {
        this.relacaoAnuencias = relacaoAnuencias;
        return this;
    }

    public DadosLIExternalDTO addRelacaoAnuenciasItem(AnuenciaExternalDTO relacaoAnuenciasItem) {
        this.relacaoAnuencias.add(relacaoAnuenciasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosLIExternalDTO {\n" +
                "    dadosGeraisLI: " + toIndentedString(dadosGeraisLI) + "\n" +
                "    dadosBasicos: " + toIndentedString(dadosBasicos) + "\n" +
                "    fornecedor: " + toIndentedString(fornecedor) + "\n" +
                "    mercadoria: " + toIndentedString(mercadoria) + "\n" +
                "    negociacao: " + toIndentedString(negociacao) + "\n" +
                "    relacaoAnuencias: " + toIndentedString(relacaoAnuencias) + "\n" +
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
