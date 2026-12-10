package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "RespostaApiItens", propOrder =
        {"internalCode", "message", "identificacao", "multiStatus", "links"
        })

@XmlRootElement(name = "RespostaApiItens")
public class RespostaApiItens {

    @XmlElement(name = "internal-code")
    @ApiModelProperty(example = "DIMP-ER0001", value = "Código Interno da resposta. Não precisa ser manipulado pelo client. Utilize-o apenas para fornecer informações ao Portal em caso de problemas")
    /**
     * Código Interno da resposta. Não precisa ser manipulado pelo client. Utilize-o apenas para fornecer informações ao Portal em caso de problemas
     **/
    private String internalCode = null;

    @XmlElement(name = "message")
    @ApiModelProperty(example = "Mensagem de exemplo.", value = "Mensagem de resposta do resultado da operação.")
    /**
     * Mensagem de resposta do resultado da operação.
     **/
    private String message = null;

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "")
    @Valid
    private IdentificacaoDuimpRespostaApi identificacao = null;

    @XmlElement(name = "multiStatus")
    @ApiModelProperty(value = "Lista que conterá o status individual de cada item da Duimp submetido pelos métodos PUT e POST. <br>Cada elemento desta lista possuí um atributo 'code' informando o código da resposta para um item específico.<br>Este atributo poderá ter o valor 200 ou 201 em caso de sucesso (dependendo da operação) ou um código diferente em caso de erro")
    @Valid
    /**
     * Lista que conterá o status individual de cada item da Duimp submetido pelos métodos PUT e POST. <br>Cada elemento desta lista possuí um atributo 'code' informando o código da resposta para um item específico.<br>Este atributo poderá ter o valor 200 ou 201 em caso de sucesso (dependendo da operação) ou um código diferente em caso de erro
     **/
    private List<RespostaApiMultiStatus> multiStatus = null;

    @XmlElement(name = "links")
    @ApiModelProperty(value = "Operações disponíveis sobre o recurso.<br>Lista devolvida apenas quando a operação realizada sobre um recurso permite a realização de operações relacionadas.")
    @Valid
    /**
     * Operações disponíveis sobre o recurso.<br>Lista devolvida apenas quando a operação realizada sobre um recurso permite a realização de operações relacionadas.
     **/
    private List<LinkCover> links = null;

    /**
     * Código Interno da resposta. Não precisa ser manipulado pelo client. Utilize-o apenas para fornecer informações ao Portal em caso de problemas
     *
     * @return internalCode
     **/
    @JsonProperty("internal-code")
    public String getInternalCode() {
        return internalCode;
    }

    public void setInternalCode(String internalCode) {
        this.internalCode = internalCode;
    }

    public RespostaApiItens internalCode(String internalCode) {
        this.internalCode = internalCode;
        return this;
    }

    /**
     * Mensagem de resposta do resultado da operação.
     *
     * @return message
     **/
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public RespostaApiItens message(String message) {
        this.message = message;
        return this;
    }

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public IdentificacaoDuimpRespostaApi getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(IdentificacaoDuimpRespostaApi identificacao) {
        this.identificacao = identificacao;
    }

    public RespostaApiItens identificacao(IdentificacaoDuimpRespostaApi identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Lista que conterá o status individual de cada item da Duimp submetido pelos métodos PUT e POST. &lt;br&gt;Cada elemento desta lista possuí um atributo &#39;code&#39; informando o código da resposta para um item específico.&lt;br&gt;Este atributo poderá ter o valor 200 ou 201 em caso de sucesso (dependendo da operação) ou um código diferente em caso de erro
     *
     * @return multiStatus
     **/
    @JsonProperty("multiStatus")
    public List<RespostaApiMultiStatus> getMultiStatus() {
        return multiStatus;
    }

    public void setMultiStatus(List<RespostaApiMultiStatus> multiStatus) {
        this.multiStatus = multiStatus;
    }

    public RespostaApiItens multiStatus(List<RespostaApiMultiStatus> multiStatus) {
        this.multiStatus = multiStatus;
        return this;
    }

    public RespostaApiItens addMultiStatusItem(RespostaApiMultiStatus multiStatusItem) {
        this.multiStatus.add(multiStatusItem);
        return this;
    }

    /**
     * Operações disponíveis sobre o recurso.&lt;br&gt;Lista devolvida apenas quando a operação realizada sobre um recurso permite a realização de operações relacionadas.
     *
     * @return links
     **/
    @JsonProperty("links")
    public List<LinkCover> getLinks() {
        return links;
    }

    public void setLinks(List<LinkCover> links) {
        this.links = links;
    }

    public RespostaApiItens links(List<LinkCover> links) {
        this.links = links;
        return this;
    }

    public RespostaApiItens addLinksItem(LinkCover linksItem) {
        this.links.add(linksItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RespostaApiItens {\n" +
                "    internalCode: " + toIndentedString(internalCode) + "\n" +
                "    message: " + toIndentedString(message) + "\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    multiStatus: " + toIndentedString(multiStatus) + "\n" +
                "    links: " + toIndentedString(links) + "\n" +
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
