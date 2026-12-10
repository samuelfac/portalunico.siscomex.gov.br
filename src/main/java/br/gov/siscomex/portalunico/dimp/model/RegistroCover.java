package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RegistroCover", propOrder =
        {"totalItem", "pagamentos", "dataBaseMultaMora", "confirmacaoAlertaErrosNaoImpeditivos", "confirmacaoErrosImpeditivos", "dadosPagamento"
        })

@XmlRootElement(name = "RegistroCover")
public class RegistroCover {

    @XmlElement(name = "totalItem", required = true)
    @ApiModelProperty(example = "3", required = true, value = "Número total de itens já enviados e salvos.<br>Formato: Inteiro, com até 5 dígitos<br>Valor mínimo: 0<br>Valor máximo: 99999")
    /**
     * Número total de itens já enviados e salvos.<br>Formato: Inteiro, com até 5 dígitos<br>Valor mínimo: 0<br>Valor máximo: 99999
     **/
    private Integer totalItem = null;

    @XmlElement(name = "pagamentos")
    @ApiModelProperty(value = "")
    @Valid
    private List<PagamentoRegistroCover> pagamentos = null;

    @XmlElement(name = "dataBaseMultaMora")
    @ApiModelProperty(example = "2021-05-25T15:53:18-0300", value = "Data base para cálculo de multa de mora (comum a todos os pagamentos).<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data base para cálculo de multa de mora (comum a todos os pagamentos).<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private String dataBaseMultaMora = null;


    @XmlType(name = "ConfirmacaoAlertaErrosNaoImpeditivosEnum")
    @XmlEnum(String.class)
    public enum ConfirmacaoAlertaErrosNaoImpeditivosEnum {

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO"),

        @XmlEnumValue("NA")
        @JsonProperty("NA")
        NA("NA");


        private final String value;

        ConfirmacaoAlertaErrosNaoImpeditivosEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static ConfirmacaoAlertaErrosNaoImpeditivosEnum fromValue(String v) {
            for (ConfirmacaoAlertaErrosNaoImpeditivosEnum b : ConfirmacaoAlertaErrosNaoImpeditivosEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to ConfirmacaoAlertaErrosNaoImpeditivosEnum");
        }
    }

    @XmlElement(name = "confirmacaoAlertaErrosNaoImpeditivos", required = true)
    @ApiModelProperty(example = "SIM", required = true, value = "Indica se a Duimp deve ser registrada mesmo com a existência de erros não impeditivos.<br>Domínio:")
    /**
     * Indica se a Duimp deve ser registrada mesmo com a existência de erros não impeditivos.<br>Domínio:
     **/
    private ConfirmacaoAlertaErrosNaoImpeditivosEnum confirmacaoAlertaErrosNaoImpeditivos = null;


    @XmlType(name = "ConfirmacaoErrosImpeditivosEnum")
    @XmlEnum(String.class)
    public enum ConfirmacaoErrosImpeditivosEnum {

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO"),

        @XmlEnumValue("NA")
        @JsonProperty("NA")
        NA("NA");


        private final String value;

        ConfirmacaoErrosImpeditivosEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static ConfirmacaoErrosImpeditivosEnum fromValue(String v) {
            for (ConfirmacaoErrosImpeditivosEnum b : ConfirmacaoErrosImpeditivosEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to ConfirmacaoErrosImpeditivosEnum");
        }
    }

    @XmlElement(name = "confirmacaoErrosImpeditivos")
    @ApiModelProperty(example = "SIM", value = "Indica se a Duimp deve ser registrada mesmo com a existência de erros impeditivos, que possam ser ignorados com a utilização de processo.<br>Domínio:")
    /**
     * Indica se a Duimp deve ser registrada mesmo com a existência de erros impeditivos, que possam ser ignorados com a utilização de processo.<br>Domínio:
     **/
    private ConfirmacaoErrosImpeditivosEnum confirmacaoErrosImpeditivos = null;

    @XmlElement(name = "dadosPagamento")
    @ApiModelProperty(value = "")
    @Valid
    private DadosPagamentoRegistroCover dadosPagamento = null;

    /**
     * Número total de itens já enviados e salvos.&lt;br&gt;Formato: Inteiro, com até 5 dígitos&lt;br&gt;Valor mínimo: 0&lt;br&gt;Valor máximo: 99999
     *
     * @return totalItem
     **/
    @JsonProperty("totalItem")
    @NotNull
    public Integer getTotalItem() {
        return totalItem;
    }

    public void setTotalItem(Integer totalItem) {
        this.totalItem = totalItem;
    }

    public RegistroCover totalItem(Integer totalItem) {
        this.totalItem = totalItem;
        return this;
    }

    /**
     * Get pagamentos
     *
     * @return pagamentos
     **/
    @JsonProperty("pagamentos")
    public List<PagamentoRegistroCover> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<PagamentoRegistroCover> pagamentos) {
        this.pagamentos = pagamentos;
    }

    public RegistroCover pagamentos(List<PagamentoRegistroCover> pagamentos) {
        this.pagamentos = pagamentos;
        return this;
    }

    public RegistroCover addPagamentosItem(PagamentoRegistroCover pagamentosItem) {
        this.pagamentos.add(pagamentosItem);
        return this;
    }

    /**
     * Data base para cálculo de multa de mora (comum a todos os pagamentos).&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataBaseMultaMora
     **/
    @JsonProperty("dataBaseMultaMora")
    public String getDataBaseMultaMora() {
        return dataBaseMultaMora;
    }

    public void setDataBaseMultaMora(String dataBaseMultaMora) {
        this.dataBaseMultaMora = dataBaseMultaMora;
    }

    public RegistroCover dataBaseMultaMora(String dataBaseMultaMora) {
        this.dataBaseMultaMora = dataBaseMultaMora;
        return this;
    }

    /**
     * Indica se a Duimp deve ser registrada mesmo com a existência de erros não impeditivos.&lt;br&gt;Domínio:
     *
     * @return confirmacaoAlertaErrosNaoImpeditivos
     **/
    @JsonProperty("confirmacaoAlertaErrosNaoImpeditivos")
    @NotNull
    public String getConfirmacaoAlertaErrosNaoImpeditivos() {
        if (confirmacaoAlertaErrosNaoImpeditivos == null) {
            return null;
        }
        return confirmacaoAlertaErrosNaoImpeditivos.value();
    }

    public void setConfirmacaoAlertaErrosNaoImpeditivos(ConfirmacaoAlertaErrosNaoImpeditivosEnum confirmacaoAlertaErrosNaoImpeditivos) {
        this.confirmacaoAlertaErrosNaoImpeditivos = confirmacaoAlertaErrosNaoImpeditivos;
    }

    public RegistroCover confirmacaoAlertaErrosNaoImpeditivos(ConfirmacaoAlertaErrosNaoImpeditivosEnum confirmacaoAlertaErrosNaoImpeditivos) {
        this.confirmacaoAlertaErrosNaoImpeditivos = confirmacaoAlertaErrosNaoImpeditivos;
        return this;
    }

    /**
     * Indica se a Duimp deve ser registrada mesmo com a existência de erros impeditivos, que possam ser ignorados com a utilização de processo.&lt;br&gt;Domínio:
     *
     * @return confirmacaoErrosImpeditivos
     **/
    @JsonProperty("confirmacaoErrosImpeditivos")
    public String getConfirmacaoErrosImpeditivos() {
        if (confirmacaoErrosImpeditivos == null) {
            return null;
        }
        return confirmacaoErrosImpeditivos.value();
    }

    public void setConfirmacaoErrosImpeditivos(ConfirmacaoErrosImpeditivosEnum confirmacaoErrosImpeditivos) {
        this.confirmacaoErrosImpeditivos = confirmacaoErrosImpeditivos;
    }

    public RegistroCover confirmacaoErrosImpeditivos(ConfirmacaoErrosImpeditivosEnum confirmacaoErrosImpeditivos) {
        this.confirmacaoErrosImpeditivos = confirmacaoErrosImpeditivos;
        return this;
    }

    /**
     * Get dadosPagamento
     *
     * @return dadosPagamento
     **/
    @JsonProperty("dadosPagamento")
    public DadosPagamentoRegistroCover getDadosPagamento() {
        return dadosPagamento;
    }

    public void setDadosPagamento(DadosPagamentoRegistroCover dadosPagamento) {
        this.dadosPagamento = dadosPagamento;
    }

    public RegistroCover dadosPagamento(DadosPagamentoRegistroCover dadosPagamento) {
        this.dadosPagamento = dadosPagamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RegistroCover {\n" +
                "    totalItem: " + toIndentedString(totalItem) + "\n" +
                "    pagamentos: " + toIndentedString(pagamentos) + "\n" +
                "    dataBaseMultaMora: " + toIndentedString(dataBaseMultaMora) + "\n" +
                "    confirmacaoAlertaErrosNaoImpeditivos: " + toIndentedString(confirmacaoAlertaErrosNaoImpeditivos) + "\n" +
                "    confirmacaoErrosImpeditivos: " + toIndentedString(confirmacaoErrosImpeditivos) + "\n" +
                "    dadosPagamento: " + toIndentedString(dadosPagamento) + "\n" +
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
