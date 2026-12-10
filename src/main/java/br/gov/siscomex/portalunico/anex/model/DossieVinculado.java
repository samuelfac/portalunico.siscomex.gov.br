package br.gov.siscomex.portalunico.anex.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DossieVinculado", propOrder =
        {"cpfVinculacao", "dataHoraVinculacao", "numeroDossie", "vinculadoPor"
        })

@XmlRootElement(name = "DossieVinculado")
/**
 * Dossiê vinculado ao dossiê.
 **/
@ApiModel(description = "Dossiê vinculado ao dossiê.")
public class DossieVinculado {

    @XmlElement(name = "cpfVinculacao", required = true)
    @ApiModelProperty(example = "77777777777", required = true, value = "CPF do usuário que vinculou o dossiê sem formatação.<br/>Tamanho: 11")
    /**
     * CPF do usuário que vinculou o dossiê sem formatação.<br/>Tamanho: 11
     **/
    private String cpfVinculacao = null;

    @XmlElement(name = "dataHoraVinculacao")
    @ApiModelProperty(value = "Data/hora da vinculação do  dossiê à operação.<br/>Formato ISO 8601: yyyy-MM-dd'T'HH:mm:ss.SSSz")
    /**
     * Data/hora da vinculação do  dossiê à operação.<br/>Formato ISO 8601: yyyy-MM-dd'T'HH:mm:ss.SSSz
     **/
    private OffsetDateTime dataHoraVinculacao = null;

    @XmlElement(name = "numeroDossie", required = true)
    @ApiModelProperty(example = "201900012345678", required = true, value = "Número do dossiê.<br/>Tamanho: 15<br/>Formato: NNNNNNNNNNNNNNN")
    /**
     * Número do dossiê.<br/>Tamanho: 15<br/>Formato: NNNNNNNNNNNNNNN
     **/
    private String numeroDossie = null;

    @XmlElement(name = "vinculadoPor", required = true)
    @ApiModelProperty(example = "Representante Legal", required = true, value = "Tipo de usuário/órgão que vinculou o dossiê.<br/>Tamanho máximo: 30<br/>Pode assumir um dos seguintes valores:<br/>'Representante Legal', 'Administração Pública' ou a sigla de um órgão (ex: 'RECEITA').<br/><br/>As siglas válidas dos órgãos anuentes podem ser obtidas nos serviços:<ul><li>/api/ext/tipos-documentos-dossie/{numeroDossie}</li><li>/api/ext/tipos-documentos-operacao/{tipoOperacao}</li></ul>")
    /**
     * Tipo de usuário/órgão que vinculou o dossiê.<br/>Tamanho máximo: 30<br/>Pode assumir um dos seguintes valores:<br/>'Representante Legal', 'Administração Pública' ou a sigla de um órgão (ex: 'RECEITA').<br/><br/>As siglas válidas dos órgãos anuentes podem ser obtidas nos serviços:<ul><li>/api/ext/tipos-documentos-dossie/{numeroDossie}</li><li>/api/ext/tipos-documentos-operacao/{tipoOperacao}</li></ul>
     **/
    private String vinculadoPor = null;

    /**
     * CPF do usuário que vinculou o dossiê sem formatação.&lt;br/&gt;Tamanho: 11
     *
     * @return cpfVinculacao
     **/
    @JsonProperty("cpfVinculacao")
    @NotNull
    public String getCpfVinculacao() {
        return cpfVinculacao;
    }

    public void setCpfVinculacao(String cpfVinculacao) {
        this.cpfVinculacao = cpfVinculacao;
    }

    public DossieVinculado cpfVinculacao(String cpfVinculacao) {
        this.cpfVinculacao = cpfVinculacao;
        return this;
    }

    /**
     * Data/hora da vinculação do  dossiê à operação.&lt;br/&gt;Formato ISO 8601: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSz
     *
     * @return dataHoraVinculacao
     **/
    @JsonProperty("dataHoraVinculacao")
    public OffsetDateTime getDataHoraVinculacao() {
        return dataHoraVinculacao;
    }

    public void setDataHoraVinculacao(OffsetDateTime dataHoraVinculacao) {
        this.dataHoraVinculacao = dataHoraVinculacao;
    }

    public DossieVinculado dataHoraVinculacao(OffsetDateTime dataHoraVinculacao) {
        this.dataHoraVinculacao = dataHoraVinculacao;
        return this;
    }

    /**
     * Número do dossiê.&lt;br/&gt;Tamanho: 15&lt;br/&gt;Formato: NNNNNNNNNNNNNNN
     *
     * @return numeroDossie
     **/
    @JsonProperty("numeroDossie")
    @NotNull
    public String getNumeroDossie() {
        return numeroDossie;
    }

    public void setNumeroDossie(String numeroDossie) {
        this.numeroDossie = numeroDossie;
    }

    public DossieVinculado numeroDossie(String numeroDossie) {
        this.numeroDossie = numeroDossie;
        return this;
    }

    /**
     * Tipo de usuário/órgão que vinculou o dossiê.&lt;br/&gt;Tamanho máximo: 30&lt;br/&gt;Pode assumir um dos seguintes valores:&lt;br/&gt;&#39;Representante Legal&#39;, &#39;Administração Pública&#39; ou a sigla de um órgão (ex: &#39;RECEITA&#39;).&lt;br/&gt;&lt;br/&gt;As siglas válidas dos órgãos anuentes podem ser obtidas nos serviços:&lt;ul&gt;&lt;li&gt;/api/ext/tipos-documentos-dossie/{numeroDossie}&lt;/li&gt;&lt;li&gt;/api/ext/tipos-documentos-operacao/{tipoOperacao}&lt;/li&gt;&lt;/ul&gt;
     *
     * @return vinculadoPor
     **/
    @JsonProperty("vinculadoPor")
    @NotNull
    public String getVinculadoPor() {
        return vinculadoPor;
    }

    public void setVinculadoPor(String vinculadoPor) {
        this.vinculadoPor = vinculadoPor;
    }

    public DossieVinculado vinculadoPor(String vinculadoPor) {
        this.vinculadoPor = vinculadoPor;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DossieVinculado {\n" +
                "    cpfVinculacao: " + toIndentedString(cpfVinculacao) + "\n" +
                "    dataHoraVinculacao: " + toIndentedString(dataHoraVinculacao) + "\n" +
                "    numeroDossie: " + toIndentedString(numeroDossie) + "\n" +
                "    vinculadoPor: " + toIndentedString(vinculadoPor) + "\n" +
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
