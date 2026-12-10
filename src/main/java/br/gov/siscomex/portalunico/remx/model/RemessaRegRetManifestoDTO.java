package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RemessaRegRetManifestoDTO", propOrder =
        {"numeroRemessa", "numeroMaster", "valorTotal", "moedaValorTotal", "descricao", "peso", "frete", "moedaFrete", "freteModoPagto", "volumes", "remetente", "destinatario"
        })

@XmlRootElement(name = "RemessaRegRetManifestoDTO")
public class RemessaRegRetManifestoDTO {

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroMaster", required = true)
    @ApiModelProperty(required = true, value = "Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).")
    /**
     * Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).
     **/
    private String numeroMaster = null;

    @XmlElement(name = "valorTotal", required = true)
    @ApiModelProperty(required = true, value = "Valor total da remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de '0.00' caso o valor total das mercadorias da remessa seja igual a '0.00'.")
    @Valid
    /**
     * Valor total da remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de '0.00' caso o valor total das mercadorias da remessa seja igual a '0.00'.
     **/
    private BigDecimal valorTotal = null;

    @XmlElement(name = "moedaValorTotal", required = true)
    @ApiModelProperty(required = true, value = "Código da moeda do valor total. Valores de acordo com a tabela de domínio. O código de moeda contido na estrutura deve ter exatamente 3 dígitos.")
    /**
     * Código da moeda do valor total. Valores de acordo com a tabela de domínio. O código de moeda contido na estrutura deve ter exatamente 3 dígitos.
     **/
    private String moedaValorTotal = null;

    @XmlElement(name = "descricao", required = true)
    @ApiModelProperty(required = true, value = "Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String descricao = null;

    @XmlElement(name = "peso", required = true)
    @ApiModelProperty(required = true, value = "Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.")
    @Valid
    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     **/
    private BigDecimal peso = null;

    @XmlElement(name = "frete", required = true)
    @ApiModelProperty(required = true, value = "Valor do frete a ser cobrado sobre a remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de '0.00' caso o valor do frete da remessa seja igual a '0.00'.")
    @Valid
    /**
     * Valor do frete a ser cobrado sobre a remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de '0.00' caso o valor do frete da remessa seja igual a '0.00'.
     **/
    private BigDecimal frete = null;

    @XmlElement(name = "moedaFrete", required = true)
    @ApiModelProperty(required = true, value = "Código da moeda referente ao valor do frete. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.")
    /**
     * Código da moeda referente ao valor do frete. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     **/
    private String moedaFrete = null;

    @XmlElement(name = "freteModoPagto", required = true)
    @ApiModelProperty(required = true, value = "Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.")
    /**
     * Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.
     **/
    private String freteModoPagto = null;

    @XmlElement(name = "volumes", required = true)
    @ApiModelProperty(required = true, value = "Quantidade de volumes da remessa manifestada. Máximo de 4 caracteres numéricos (de 0 a 9999).")
    /**
     * Quantidade de volumes da remessa manifestada. Máximo de 4 caracteres numéricos (de 0 a 9999).
     **/
    private Integer volumes = null;

    @XmlElement(name = "remetente", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private RemetenteRegRetManifestoDTO remetente = null;

    @XmlElement(name = "destinatario", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private DestinatarioRegRetManifestoDTO destinatario = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    @NotNull
    @Size(min = 1)
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public RemessaRegRetManifestoDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).
     *
     * @return numeroMaster
     **/
    @JsonProperty("numeroMaster")
    @NotNull
    @Size(min = 11, max = 29)
    public String getNumeroMaster() {
        return numeroMaster;
    }

    public void setNumeroMaster(String numeroMaster) {
        this.numeroMaster = numeroMaster;
    }

    public RemessaRegRetManifestoDTO numeroMaster(String numeroMaster) {
        this.numeroMaster = numeroMaster;
        return this;
    }

    /**
     * Valor total da remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de &#39;0.00&#39; caso o valor total das mercadorias da remessa seja igual a &#39;0.00&#39;.
     * minimum: 0
     *
     * @return valorTotal
     **/
    @JsonProperty("valorTotal")
    @NotNull
    @DecimalMin("0")
    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public RemessaRegRetManifestoDTO valorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
        return this;
    }

    /**
     * Código da moeda do valor total. Valores de acordo com a tabela de domínio. O código de moeda contido na estrutura deve ter exatamente 3 dígitos.
     *
     * @return moedaValorTotal
     **/
    @JsonProperty("moedaValorTotal")
    @NotNull
    @Size(min = 1)
    public String getMoedaValorTotal() {
        return moedaValorTotal;
    }

    public void setMoedaValorTotal(String moedaValorTotal) {
        this.moedaValorTotal = moedaValorTotal;
    }

    public RemessaRegRetManifestoDTO moedaValorTotal(String moedaValorTotal) {
        this.moedaValorTotal = moedaValorTotal;
        return this;
    }

    /**
     * Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    @NotNull
    @Size(min = 1)
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public RemessaRegRetManifestoDTO descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     *
     * @return peso
     **/
    @JsonProperty("peso")
    @NotNull
    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public RemessaRegRetManifestoDTO peso(BigDecimal peso) {
        this.peso = peso;
        return this;
    }

    /**
     * Valor do frete a ser cobrado sobre a remessa. Número fracionário com 2 dígitos após o ponto. Para este campo, é permitido o envio de &#39;0.00&#39; caso o valor do frete da remessa seja igual a &#39;0.00&#39;.
     *
     * @return frete
     **/
    @JsonProperty("frete")
    @NotNull
    public BigDecimal getFrete() {
        return frete;
    }

    public void setFrete(BigDecimal frete) {
        this.frete = frete;
    }

    public RemessaRegRetManifestoDTO frete(BigDecimal frete) {
        this.frete = frete;
        return this;
    }

    /**
     * Código da moeda referente ao valor do frete. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     *
     * @return moedaFrete
     **/
    @JsonProperty("moedaFrete")
    @NotNull
    @Size(min = 1)
    public String getMoedaFrete() {
        return moedaFrete;
    }

    public void setMoedaFrete(String moedaFrete) {
        this.moedaFrete = moedaFrete;
    }

    public RemessaRegRetManifestoDTO moedaFrete(String moedaFrete) {
        this.moedaFrete = moedaFrete;
        return this;
    }

    /**
     * Modo de pagamento do frete. Valores pré-definidos: &#39;PREPAID&#39; ou &#39;COLLECT&#39;.
     *
     * @return freteModoPagto
     **/
    @JsonProperty("freteModoPagto")
    @NotNull
    @Size(min = 1)
    public String getFreteModoPagto() {
        return freteModoPagto;
    }

    public void setFreteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
    }

    public RemessaRegRetManifestoDTO freteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
        return this;
    }

    /**
     * Quantidade de volumes da remessa manifestada. Máximo de 4 caracteres numéricos (de 0 a 9999).
     *
     * @return volumes
     **/
    @JsonProperty("volumes")
    @NotNull
    public Integer getVolumes() {
        return volumes;
    }

    public void setVolumes(Integer volumes) {
        this.volumes = volumes;
    }

    public RemessaRegRetManifestoDTO volumes(Integer volumes) {
        this.volumes = volumes;
        return this;
    }

    /**
     * Get remetente
     *
     * @return remetente
     **/
    @JsonProperty("remetente")
    @NotNull
    public RemetenteRegRetManifestoDTO getRemetente() {
        return remetente;
    }

    public void setRemetente(RemetenteRegRetManifestoDTO remetente) {
        this.remetente = remetente;
    }

    public RemessaRegRetManifestoDTO remetente(RemetenteRegRetManifestoDTO remetente) {
        this.remetente = remetente;
        return this;
    }

    /**
     * Get destinatario
     *
     * @return destinatario
     **/
    @JsonProperty("destinatario")
    @NotNull
    public DestinatarioRegRetManifestoDTO getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(DestinatarioRegRetManifestoDTO destinatario) {
        this.destinatario = destinatario;
    }

    public RemessaRegRetManifestoDTO destinatario(DestinatarioRegRetManifestoDTO destinatario) {
        this.destinatario = destinatario;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RemessaRegRetManifestoDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroMaster: " + toIndentedString(numeroMaster) + "\n" +
                "    valorTotal: " + toIndentedString(valorTotal) + "\n" +
                "    moedaValorTotal: " + toIndentedString(moedaValorTotal) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    frete: " + toIndentedString(frete) + "\n" +
                "    moedaFrete: " + toIndentedString(moedaFrete) + "\n" +
                "    freteModoPagto: " + toIndentedString(freteModoPagto) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
                "    remetente: " + toIndentedString(remetente) + "\n" +
                "    destinatario: " + toIndentedString(destinatario) + "\n" +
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
