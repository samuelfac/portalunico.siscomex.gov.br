package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RemessaRegRetLoteDIRDTO", propOrder =
        {"numeroRemessa", "numeroMaster", "descricao", "peso", "frete", "moedaFrete", "destinacaoComercial", "freteModoPagto", "volumes", "infoCompl", "infoFiscalizacao", "remessaConforme", "remetente", "destinatario", "mercadorias"
        })

@XmlRootElement(name = "RemessaRegRetLoteDIRDTO")
public class RemessaRegRetLoteDIRDTO {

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

    @XmlElement(name = "destinacaoComercial", required = true)
    @ApiModelProperty(required = true, value = "Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.")
    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.
     **/
    private String destinacaoComercial = null;

    @XmlElement(name = "freteModoPagto", required = true)
    @ApiModelProperty(required = true, value = "Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.")
    /**
     * Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.
     **/
    private String freteModoPagto = null;

    @XmlElement(name = "volumes", required = true)
    @ApiModelProperty(required = true, value = "Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private Integer volumes = null;

    @XmlElement(name = "infoCompl")
    @ApiModelProperty(value = "Informações complementares referentes à remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Informações complementares referentes à remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String infoCompl = null;

    @XmlElement(name = "infoFiscalizacao")
    @ApiModelProperty(value = "Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String infoFiscalizacao = null;

    @XmlElement(name = "remessaConforme")
    @ApiModelProperty(value = "")
    @Valid
    private RemessaConformeRegRetLoteDIRDTO remessaConforme = null;

    @XmlElement(name = "remetente", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private RemetentePessoaRegRetLoteDIRDTO remetente = null;

    @XmlElement(name = "destinatario", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private DestinatarioPessoaRegRetLoteDIRDTO destinatario = null;

    @XmlElement(name = "mercadorias", required = true)
    @ApiModelProperty(required = true, value = "Lista de mercadorias.")
    @Valid
    /**
     * Lista de mercadorias.
     **/
    private List<MercadoriaRegRetLoteDIRDTO> mercadorias = new ArrayList<>();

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

    public RemessaRegRetLoteDIRDTO numeroRemessa(String numeroRemessa) {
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

    public RemessaRegRetLoteDIRDTO numeroMaster(String numeroMaster) {
        this.numeroMaster = numeroMaster;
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

    public RemessaRegRetLoteDIRDTO descricao(String descricao) {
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

    public RemessaRegRetLoteDIRDTO peso(BigDecimal peso) {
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

    public RemessaRegRetLoteDIRDTO frete(BigDecimal frete) {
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

    public RemessaRegRetLoteDIRDTO moedaFrete(String moedaFrete) {
        this.moedaFrete = moedaFrete;
        return this;
    }

    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – &#39;s&#39; e Não – &#39;n&#39;.
     *
     * @return destinacaoComercial
     **/
    @JsonProperty("destinacaoComercial")
    @NotNull
    @Size(min = 1)
    public String getDestinacaoComercial() {
        return destinacaoComercial;
    }

    public void setDestinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
    }

    public RemessaRegRetLoteDIRDTO destinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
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

    public RemessaRegRetLoteDIRDTO freteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
        return this;
    }

    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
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

    public RemessaRegRetLoteDIRDTO volumes(Integer volumes) {
        this.volumes = volumes;
        return this;
    }

    /**
     * Informações complementares referentes à remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return infoCompl
     **/
    @JsonProperty("infoCompl")
    @Size(min = 1, max = 4000)
    public String getInfoCompl() {
        return infoCompl;
    }

    public void setInfoCompl(String infoCompl) {
        this.infoCompl = infoCompl;
    }

    public RemessaRegRetLoteDIRDTO infoCompl(String infoCompl) {
        this.infoCompl = infoCompl;
        return this;
    }

    /**
     * Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return infoFiscalizacao
     **/
    @JsonProperty("infoFiscalizacao")
    @Size(min = 1, max = 500)
    public String getInfoFiscalizacao() {
        return infoFiscalizacao;
    }

    public void setInfoFiscalizacao(String infoFiscalizacao) {
        this.infoFiscalizacao = infoFiscalizacao;
    }

    public RemessaRegRetLoteDIRDTO infoFiscalizacao(String infoFiscalizacao) {
        this.infoFiscalizacao = infoFiscalizacao;
        return this;
    }

    /**
     * Get remessaConforme
     *
     * @return remessaConforme
     **/
    @JsonProperty("remessaConforme")
    public RemessaConformeRegRetLoteDIRDTO getRemessaConforme() {
        return remessaConforme;
    }

    public void setRemessaConforme(RemessaConformeRegRetLoteDIRDTO remessaConforme) {
        this.remessaConforme = remessaConforme;
    }

    public RemessaRegRetLoteDIRDTO remessaConforme(RemessaConformeRegRetLoteDIRDTO remessaConforme) {
        this.remessaConforme = remessaConforme;
        return this;
    }

    /**
     * Get remetente
     *
     * @return remetente
     **/
    @JsonProperty("remetente")
    @NotNull
    public RemetentePessoaRegRetLoteDIRDTO getRemetente() {
        return remetente;
    }

    public void setRemetente(RemetentePessoaRegRetLoteDIRDTO remetente) {
        this.remetente = remetente;
    }

    public RemessaRegRetLoteDIRDTO remetente(RemetentePessoaRegRetLoteDIRDTO remetente) {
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
    public DestinatarioPessoaRegRetLoteDIRDTO getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(DestinatarioPessoaRegRetLoteDIRDTO destinatario) {
        this.destinatario = destinatario;
    }

    public RemessaRegRetLoteDIRDTO destinatario(DestinatarioPessoaRegRetLoteDIRDTO destinatario) {
        this.destinatario = destinatario;
        return this;
    }

    /**
     * Lista de mercadorias.
     *
     * @return mercadorias
     **/
    @JsonProperty("mercadorias")
    @NotNull
    public List<MercadoriaRegRetLoteDIRDTO> getMercadorias() {
        return mercadorias;
    }

    public void setMercadorias(List<MercadoriaRegRetLoteDIRDTO> mercadorias) {
        this.mercadorias = mercadorias;
    }

    public RemessaRegRetLoteDIRDTO mercadorias(List<MercadoriaRegRetLoteDIRDTO> mercadorias) {
        this.mercadorias = mercadorias;
        return this;
    }

    public RemessaRegRetLoteDIRDTO addMercadoriasItem(MercadoriaRegRetLoteDIRDTO mercadoriasItem) {
        this.mercadorias.add(mercadoriasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RemessaRegRetLoteDIRDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroMaster: " + toIndentedString(numeroMaster) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    frete: " + toIndentedString(frete) + "\n" +
                "    moedaFrete: " + toIndentedString(moedaFrete) + "\n" +
                "    destinacaoComercial: " + toIndentedString(destinacaoComercial) + "\n" +
                "    freteModoPagto: " + toIndentedString(freteModoPagto) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
                "    infoCompl: " + toIndentedString(infoCompl) + "\n" +
                "    infoFiscalizacao: " + toIndentedString(infoFiscalizacao) + "\n" +
                "    remessaConforme: " + toIndentedString(remessaConforme) + "\n" +
                "    remetente: " + toIndentedString(remetente) + "\n" +
                "    destinatario: " + toIndentedString(destinatario) + "\n" +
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
