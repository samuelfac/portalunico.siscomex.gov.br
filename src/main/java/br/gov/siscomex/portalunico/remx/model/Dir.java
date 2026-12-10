package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Dir", propOrder =
        {"versaoDIR", "descricaoDIR", "peso", "volumes", "destinacaoComercial", "valorFreteBRL", "valorFreteUSD", "freteModoPagto", "valorTotalBRL", "valorTotalUSD", "valorTributavelBRL", "valorTributavelUSD", "valorIIBRL", "valorMultasBRL", "txCambioDtRegistro", "valorCBSBRL", "valorIBSEstadualBRL", "valorIBSMunicipalBRL", "informacoesComplementares", "destinatario", "remetente", "mercadorias"
        })

@XmlRootElement(name = "Dir")
public class Dir {

    @XmlElement(name = "versaoDIR")
    @ApiModelProperty(example = "1", value = "Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private Integer versaoDIR = null;

    @XmlElement(name = "descricaoDIR")
    @ApiModelProperty(example = "Declaração de importação", value = "Contém a descrição da remessa. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Contém a descrição da remessa. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String descricaoDIR = null;

    @XmlElement(name = "peso")
    @ApiModelProperty(example = "10.5", value = "Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.")
    @Valid
    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     **/
    private BigDecimal peso = null;

    @XmlElement(name = "volumes")
    @ApiModelProperty(example = "5", value = "Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private Integer volumes = null;

    @XmlElement(name = "destinacaoComercial")
    @ApiModelProperty(example = "S", value = "Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.")
    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.
     **/
    private String destinacaoComercial = null;

    @XmlElement(name = "valorFreteBRL")
    @ApiModelProperty(example = "100.0", value = "Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteBRL = null;

    @XmlElement(name = "valorFreteUSD")
    @ApiModelProperty(example = "20.0", value = "Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteUSD = null;

    @XmlElement(name = "freteModoPagto")
    @ApiModelProperty(example = "1", value = "Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.")
    /**
     * Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.
     **/
    private String freteModoPagto = null;

    @XmlElement(name = "valorTotalBRL")
    @ApiModelProperty(example = "1000.0", value = "Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalBRL = null;

    @XmlElement(name = "valorTotalUSD")
    @ApiModelProperty(example = "200.0", value = "Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalUSD = null;

    @XmlElement(name = "valorTributavelBRL")
    @ApiModelProperty(example = "900.0", value = "Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelBRL = null;

    @XmlElement(name = "valorTributavelUSD")
    @ApiModelProperty(example = "180.0", value = "Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelUSD = null;

    @XmlElement(name = "valorIIBRL")
    @ApiModelProperty(example = "150.0", value = "Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIIBRL = null;

    @XmlElement(name = "valorMultasBRL")
    @ApiModelProperty(example = "50.0", value = "Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorMultasBRL = null;

    @XmlElement(name = "txCambioDtRegistro")
    @ApiModelProperty(example = "5.0", value = "Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal txCambioDtRegistro = null;

    @XmlElement(name = "valorCBSBRL")
    @ApiModelProperty(example = "100.0", value = "Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSBRL = null;

    @XmlElement(name = "valorIBSEstadualBRL")
    @ApiModelProperty(example = "80.0", value = "Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSEstadualBRL = null;

    @XmlElement(name = "valorIBSMunicipalBRL")
    @ApiModelProperty(example = "60.0", value = "Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSMunicipalBRL = null;

    @XmlElement(name = "informacoesComplementares")
    @ApiModelProperty(value = "Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    @Valid
    /**
     * Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private List<InformacaoComplementar> informacoesComplementares = null;

    @XmlElement(name = "destinatario")
    @ApiModelProperty(value = "")
    @Valid
    private Destinatario destinatario = null;

    @XmlElement(name = "remetente")
    @ApiModelProperty(value = "")
    @Valid
    private Remetente remetente = null;

    @XmlElement(name = "mercadorias")
    @ApiModelProperty(value = "Lista de mercadorias.")
    @Valid
    /**
     * Lista de mercadorias.
     **/
    private List<Mercadoria> mercadorias = null;

    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     *
     * @return versaoDIR
     **/
    @JsonProperty("versaoDIR")
    public Integer getVersaoDIR() {
        return versaoDIR;
    }

    public void setVersaoDIR(Integer versaoDIR) {
        this.versaoDIR = versaoDIR;
    }

    public Dir versaoDIR(Integer versaoDIR) {
        this.versaoDIR = versaoDIR;
        return this;
    }

    /**
     * Contém a descrição da remessa. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return descricaoDIR
     **/
    @JsonProperty("descricaoDIR")
    public String getDescricaoDIR() {
        return descricaoDIR;
    }

    public void setDescricaoDIR(String descricaoDIR) {
        this.descricaoDIR = descricaoDIR;
    }

    public Dir descricaoDIR(String descricaoDIR) {
        this.descricaoDIR = descricaoDIR;
        return this;
    }

    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     *
     * @return peso
     **/
    @JsonProperty("peso")
    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public Dir peso(BigDecimal peso) {
        this.peso = peso;
        return this;
    }

    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
     *
     * @return volumes
     **/
    @JsonProperty("volumes")
    public Integer getVolumes() {
        return volumes;
    }

    public void setVolumes(Integer volumes) {
        this.volumes = volumes;
    }

    public Dir volumes(Integer volumes) {
        this.volumes = volumes;
        return this;
    }

    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – &#39;s&#39; e Não – &#39;n&#39;.
     *
     * @return destinacaoComercial
     **/
    @JsonProperty("destinacaoComercial")
    public String getDestinacaoComercial() {
        return destinacaoComercial;
    }

    public void setDestinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
    }

    public Dir destinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
        return this;
    }

    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteBRL
     **/
    @JsonProperty("valorFreteBRL")
    public BigDecimal getValorFreteBRL() {
        return valorFreteBRL;
    }

    public void setValorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
    }

    public Dir valorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
        return this;
    }

    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteUSD
     **/
    @JsonProperty("valorFreteUSD")
    public BigDecimal getValorFreteUSD() {
        return valorFreteUSD;
    }

    public void setValorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
    }

    public Dir valorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
        return this;
    }

    /**
     * Modo de pagamento do frete. Valores pré-definidos: &#39;PREPAID&#39; ou &#39;COLLECT&#39;.
     *
     * @return freteModoPagto
     **/
    @JsonProperty("freteModoPagto")
    public String getFreteModoPagto() {
        return freteModoPagto;
    }

    public void setFreteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
    }

    public Dir freteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
        return this;
    }

    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalBRL
     **/
    @JsonProperty("valorTotalBRL")
    public BigDecimal getValorTotalBRL() {
        return valorTotalBRL;
    }

    public void setValorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
    }

    public Dir valorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
        return this;
    }

    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalUSD
     **/
    @JsonProperty("valorTotalUSD")
    public BigDecimal getValorTotalUSD() {
        return valorTotalUSD;
    }

    public void setValorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
    }

    public Dir valorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
        return this;
    }

    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelBRL
     **/
    @JsonProperty("valorTributavelBRL")
    public BigDecimal getValorTributavelBRL() {
        return valorTributavelBRL;
    }

    public void setValorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
    }

    public Dir valorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
        return this;
    }

    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelUSD
     **/
    @JsonProperty("valorTributavelUSD")
    public BigDecimal getValorTributavelUSD() {
        return valorTributavelUSD;
    }

    public void setValorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
    }

    public Dir valorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
        return this;
    }

    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIIBRL
     **/
    @JsonProperty("valorIIBRL")
    public BigDecimal getValorIIBRL() {
        return valorIIBRL;
    }

    public void setValorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
    }

    public Dir valorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
        return this;
    }

    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorMultasBRL
     **/
    @JsonProperty("valorMultasBRL")
    public BigDecimal getValorMultasBRL() {
        return valorMultasBRL;
    }

    public void setValorMultasBRL(BigDecimal valorMultasBRL) {
        this.valorMultasBRL = valorMultasBRL;
    }

    public Dir valorMultasBRL(BigDecimal valorMultasBRL) {
        this.valorMultasBRL = valorMultasBRL;
        return this;
    }

    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     *
     * @return txCambioDtRegistro
     **/
    @JsonProperty("txCambioDtRegistro")
    public BigDecimal getTxCambioDtRegistro() {
        return txCambioDtRegistro;
    }

    public void setTxCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
    }

    public Dir txCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
        return this;
    }

    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBSBRL
     **/
    @JsonProperty("valorCBSBRL")
    public BigDecimal getValorCBSBRL() {
        return valorCBSBRL;
    }

    public void setValorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
    }

    public Dir valorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
        return this;
    }

    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSEstadualBRL
     **/
    @JsonProperty("valorIBSEstadualBRL")
    public BigDecimal getValorIBSEstadualBRL() {
        return valorIBSEstadualBRL;
    }

    public void setValorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
    }

    public Dir valorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
        return this;
    }

    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSMunicipalBRL
     **/
    @JsonProperty("valorIBSMunicipalBRL")
    public BigDecimal getValorIBSMunicipalBRL() {
        return valorIBSMunicipalBRL;
    }

    public void setValorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
    }

    public Dir valorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
        return this;
    }

    /**
     * Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return informacoesComplementares
     **/
    @JsonProperty("informacoesComplementares")
    public List<InformacaoComplementar> getInformacoesComplementares() {
        return informacoesComplementares;
    }

    public void setInformacoesComplementares(List<InformacaoComplementar> informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
    }

    public Dir informacoesComplementares(List<InformacaoComplementar> informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
        return this;
    }

    public Dir addInformacoesComplementaresItem(InformacaoComplementar informacoesComplementaresItem) {
        this.informacoesComplementares.add(informacoesComplementaresItem);
        return this;
    }

    /**
     * Get destinatario
     *
     * @return destinatario
     **/
    @JsonProperty("destinatario")
    public Destinatario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Destinatario destinatario) {
        this.destinatario = destinatario;
    }

    public Dir destinatario(Destinatario destinatario) {
        this.destinatario = destinatario;
        return this;
    }

    /**
     * Get remetente
     *
     * @return remetente
     **/
    @JsonProperty("remetente")
    public Remetente getRemetente() {
        return remetente;
    }

    public void setRemetente(Remetente remetente) {
        this.remetente = remetente;
    }

    public Dir remetente(Remetente remetente) {
        this.remetente = remetente;
        return this;
    }

    /**
     * Lista de mercadorias.
     *
     * @return mercadorias
     **/
    @JsonProperty("mercadorias")
    public List<Mercadoria> getMercadorias() {
        return mercadorias;
    }

    public void setMercadorias(List<Mercadoria> mercadorias) {
        this.mercadorias = mercadorias;
    }

    public Dir mercadorias(List<Mercadoria> mercadorias) {
        this.mercadorias = mercadorias;
        return this;
    }

    public Dir addMercadoriasItem(Mercadoria mercadoriasItem) {
        this.mercadorias.add(mercadoriasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Dir {\n" +
                "    versaoDIR: " + toIndentedString(versaoDIR) + "\n" +
                "    descricaoDIR: " + toIndentedString(descricaoDIR) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
                "    destinacaoComercial: " + toIndentedString(destinacaoComercial) + "\n" +
                "    valorFreteBRL: " + toIndentedString(valorFreteBRL) + "\n" +
                "    valorFreteUSD: " + toIndentedString(valorFreteUSD) + "\n" +
                "    freteModoPagto: " + toIndentedString(freteModoPagto) + "\n" +
                "    valorTotalBRL: " + toIndentedString(valorTotalBRL) + "\n" +
                "    valorTotalUSD: " + toIndentedString(valorTotalUSD) + "\n" +
                "    valorTributavelBRL: " + toIndentedString(valorTributavelBRL) + "\n" +
                "    valorTributavelUSD: " + toIndentedString(valorTributavelUSD) + "\n" +
                "    valorIIBRL: " + toIndentedString(valorIIBRL) + "\n" +
                "    valorMultasBRL: " + toIndentedString(valorMultasBRL) + "\n" +
                "    txCambioDtRegistro: " + toIndentedString(txCambioDtRegistro) + "\n" +
                "    valorCBSBRL: " + toIndentedString(valorCBSBRL) + "\n" +
                "    valorIBSEstadualBRL: " + toIndentedString(valorIBSEstadualBRL) + "\n" +
                "    valorIBSMunicipalBRL: " + toIndentedString(valorIBSMunicipalBRL) + "\n" +
                "    informacoesComplementares: " + toIndentedString(informacoesComplementares) + "\n" +
                "    destinatario: " + toIndentedString(destinatario) + "\n" +
                "    remetente: " + toIndentedString(remetente) + "\n" +
                "    mercadorias: " + toIndentedString(mercadorias) + "\n" +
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
