package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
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
@XmlType(name = "CampoFormulario", propOrder =
        {"codigo", "nome", "unidadeMedida", "tipo", "validacao", "condicaoPreenchimento", "codigoAtributoPai", "subatributos", "codigosCamposFiltro", "orientacao", "exemplo", "nomeIdentificadorAtributo"
        })

@XmlRootElement(name = "CampoFormulario")
/**
 * Definição da estrutura de um campo de um LPCO. Quando o campo for do tipo INDICACAO_IMPORTACAO_TERCEIROS, EXPORTADOR_ESTRANGEIRO, EXPORTADOR_E_FABRICANTE_DO_PRODUTO, FABRICANTE_PRODUTOR, FUNDAMENTO_LEGAL ou ATRIBUTO_COMPOSTO, consultar o DTO \"ReferenciaValorComposto\" na sessão \"Models\" ao final desta documentação.
 **/
@ApiModel(description = "Definição da estrutura de um campo de um LPCO. Quando o campo for do tipo INDICACAO_IMPORTACAO_TERCEIROS, EXPORTADOR_ESTRANGEIRO, EXPORTADOR_E_FABRICANTE_DO_PRODUTO, FABRICANTE_PRODUTOR, FUNDAMENTO_LEGAL ou ATRIBUTO_COMPOSTO, consultar o DTO \"ReferenciaValorComposto\" na sessão \"Models\" ao final desta documentação.")
public class CampoFormulario {

    @XmlElement(name = "codigo", required = true)
    @ApiModelProperty(example = "PAIS_DESTINO", required = true, value = "Código do campo ou atributo do NCM<BR>Tamanho máximo: 40<br>Formato: Valores do domínio OU código de atributo no formato ATT_NNNNNNNNN<br>Lei de formação: O código do campo pode ser um dos tipos padrão pré-definidos no domínio ou um código de um atributo do Cadastro de Atributos<br>Domínio: PAIS_DESTINO<br>PAIS_IMPORTADOR<br>SITUACAO_ESPECIAL<br>TRATAMENTO_PRIORITARIO<br>NCM<br>ENQUADRAMENTO_OPERACAO<br>URF_EMBARQUE<br>URF_DESPACHO<br>RECINTO_EMBARQUE<br>RECINTO_DESPACHO<br>CONDICAO_VENDA<br>VIA_ESPECIAL_TRANSPORTE<br>MOEDA<br>MOTIVO_DISPENSA_NF<br>IMPORTADOR<br>CHAVE_ACESSO_NFE<br>QTDE_COMERCIALIZADA<br>QTDE_ESTATISTICA<br>VMLE<br>CODIGO_PRODUTO<br>CPF_CNPJ_EXPORTADOR<br>CPF_CNPJ_DECLARANTE<br>ENDERECO_IMPORTADOR<br>PESO_LIQUIDO_TOTAL<br>NUMERO_CONTEINER<br>NUMERO_LACRE<br>CNPJ_TRANSPORTADOR<br>NOME_TRANSPORTADOR_ESTRANGEIRO<br>TIPOS_EMBALAGEM<br>NOME_CONSIGNATARIO<br>ENDERECO_CONSIGNATARIO<br>VALOR_FINANCIADO<br>VALOR_CONDICAO_VENDA<br>FORMA_EXPORTACAO<br>PAIS_ORIGEM<br>PAIS_AQUISICAO<br>PAIS_PROCEDENCIA<br>CPF_CNPJ_IMPORTADOR<br>CODIGO_NALADI<br>CODIGO_FUNDAMENTO<br>CONDICAO_MERCADORIA<br>EXPORTADOR_E_FABRICANTE_DO_PRODUTO<br>CRONOGRAMA_EMBARQUE<br>CRONOGRAMA_FATURAMENTO<br>RUC<br>NUMERO_CONHECIMENTO<br>PAIS_CONSIGNATARIO<br>TIPO_EMBALAGEM_LISTA<br>TIPO_IMPORTADOR_DUIMP<br>INDICACAO_IMPORTACAO_TERCEIROS<br>MOEDA_NEGOCIADA_DUIMP<br>FABRICANTE_PRODUTOR<br>EXPORTADOR_ESTRANGEIRO<br>UNIDADE_LOCALIZACAO_CARGA<br>UNIDADE_ENTRADA_DESCARGA<br>VIA_TRANSPORTE<br>TIPO_EMBALAGEM_ITEM_CARGA<br>VALOR_UNITARIO_CONDICAO_VENDA<br>LOCAL_EMBARQUE<br>FUNDAMENTO_LEGAL<br>COBERTURA_CAMBIAL")
    /**
     * Código do campo ou atributo do NCM<BR>Tamanho máximo: 40<br>Formato: Valores do domínio OU código de atributo no formato ATT_NNNNNNNNN<br>Lei de formação: O código do campo pode ser um dos tipos padrão pré-definidos no domínio ou um código de um atributo do Cadastro de Atributos<br>Domínio: PAIS_DESTINO<br>PAIS_IMPORTADOR<br>SITUACAO_ESPECIAL<br>TRATAMENTO_PRIORITARIO<br>NCM<br>ENQUADRAMENTO_OPERACAO<br>URF_EMBARQUE<br>URF_DESPACHO<br>RECINTO_EMBARQUE<br>RECINTO_DESPACHO<br>CONDICAO_VENDA<br>VIA_ESPECIAL_TRANSPORTE<br>MOEDA<br>MOTIVO_DISPENSA_NF<br>IMPORTADOR<br>CHAVE_ACESSO_NFE<br>QTDE_COMERCIALIZADA<br>QTDE_ESTATISTICA<br>VMLE<br>CODIGO_PRODUTO<br>CPF_CNPJ_EXPORTADOR<br>CPF_CNPJ_DECLARANTE<br>ENDERECO_IMPORTADOR<br>PESO_LIQUIDO_TOTAL<br>NUMERO_CONTEINER<br>NUMERO_LACRE<br>CNPJ_TRANSPORTADOR<br>NOME_TRANSPORTADOR_ESTRANGEIRO<br>TIPOS_EMBALAGEM<br>NOME_CONSIGNATARIO<br>ENDERECO_CONSIGNATARIO<br>VALOR_FINANCIADO<br>VALOR_CONDICAO_VENDA<br>FORMA_EXPORTACAO<br>PAIS_ORIGEM<br>PAIS_AQUISICAO<br>PAIS_PROCEDENCIA<br>CPF_CNPJ_IMPORTADOR<br>CODIGO_NALADI<br>CODIGO_FUNDAMENTO<br>CONDICAO_MERCADORIA<br>EXPORTADOR_E_FABRICANTE_DO_PRODUTO<br>CRONOGRAMA_EMBARQUE<br>CRONOGRAMA_FATURAMENTO<br>RUC<br>NUMERO_CONHECIMENTO<br>PAIS_CONSIGNATARIO<br>TIPO_EMBALAGEM_LISTA<br>TIPO_IMPORTADOR_DUIMP<br>INDICACAO_IMPORTACAO_TERCEIROS<br>MOEDA_NEGOCIADA_DUIMP<br>FABRICANTE_PRODUTOR<br>EXPORTADOR_ESTRANGEIRO<br>UNIDADE_LOCALIZACAO_CARGA<br>UNIDADE_ENTRADA_DESCARGA<br>VIA_TRANSPORTE<br>TIPO_EMBALAGEM_ITEM_CARGA<br>VALOR_UNITARIO_CONDICAO_VENDA<br>LOCAL_EMBARQUE<br>FUNDAMENTO_LEGAL<br>COBERTURA_CAMBIAL
     **/
    private String codigo = null;

    @XmlElement(name = "nome", required = true)
    @ApiModelProperty(example = "País de destino", required = true, value = "Nome descritivo do campo<br>Tamanho mínimo: 1 <br>Tamanho máximo: 40")
    /**
     * Nome descritivo do campo<br>Tamanho mínimo: 1 <br>Tamanho máximo: 40
     **/
    private String nome = null;

    @XmlElement(name = "unidadeMedida")
    @ApiModelProperty(example = "KG", value = "Unidade de medida que será retornada para os campos QTDE_ESTATISTICA e QTDE_COMERCIALIZADA e deverá ser informada para QTDE_COMERCIALIZADA<br>Tamanho mínimo: 0<br>Tamanho máximo: 60")
    /**
     * Unidade de medida que será retornada para os campos QTDE_ESTATISTICA e QTDE_COMERCIALIZADA e deverá ser informada para QTDE_COMERCIALIZADA<br>Tamanho mínimo: 0<br>Tamanho máximo: 60
     **/
    private String unidadeMedida = null;


    @XmlType(name = "TipoEnum")
    @XmlEnum(String.class)
    public enum TipoEnum {

        @XmlEnumValue("BOOLEANO")
        @JsonProperty("BOOLEANO")
        BOOLEANO("BOOLEANO"),

        @XmlEnumValue("DATA")
        @JsonProperty("DATA")
        DATA("DATA"),

        @XmlEnumValue("DATA_HORA")
        @JsonProperty("DATA_HORA")
        DATA_HORA("DATA_HORA"),

        @XmlEnumValue("NUMERO_INTEIRO")
        @JsonProperty("NUMERO_INTEIRO")
        NUMERO_INTEIRO("NUMERO_INTEIRO"),

        @XmlEnumValue("NUMERO_REAL")
        @JsonProperty("NUMERO_REAL")
        NUMERO_REAL("NUMERO_REAL"),

        @XmlEnumValue("TEXTO")
        @JsonProperty("TEXTO")
        TEXTO("TEXTO"),

        @XmlEnumValue("LISTA")
        @JsonProperty("LISTA")
        LISTA("LISTA"),

        @XmlEnumValue("CRONOGRAMA")
        @JsonProperty("CRONOGRAMA")
        CRONOGRAMA("CRONOGRAMA"),

        @XmlEnumValue("RUC")
        @JsonProperty("RUC")
        RUC("RUC"),

        @XmlEnumValue("OPERADOR_ESTRANGEIRO")
        @JsonProperty("OPERADOR_ESTRANGEIRO")
        OPERADOR_ESTRANGEIRO("OPERADOR_ESTRANGEIRO"),

        @XmlEnumValue("FABRICANTE")
        @JsonProperty("FABRICANTE")
        FABRICANTE("FABRICANTE"),

        @XmlEnumValue("IMPORTACAO_TERCEIROS")
        @JsonProperty("IMPORTACAO_TERCEIROS")
        IMPORTACAO_TERCEIROS("IMPORTACAO_TERCEIROS"),

        @XmlEnumValue("VALOR_COM_UNIDADE_MEDIDA")
        @JsonProperty("VALOR_COM_UNIDADE_MEDIDA")
        VALOR_COM_UNIDADE_MEDIDA("VALOR_COM_UNIDADE_MEDIDA"),

        @XmlEnumValue("VALOR_MONETARIO")
        @JsonProperty("VALOR_MONETARIO")
        VALOR_MONETARIO("VALOR_MONETARIO"),

        @XmlEnumValue("FUNDAMENTO_LEGAL")
        @JsonProperty("FUNDAMENTO_LEGAL")
        FUNDAMENTO_LEGAL("FUNDAMENTO_LEGAL"),

        @XmlEnumValue("ATRIBUTO_COMPOSTO")
        @JsonProperty("ATRIBUTO_COMPOSTO")
        ATRIBUTO_COMPOSTO("ATRIBUTO_COMPOSTO"),

        @XmlEnumValue("VALOR_LPCO_VINCULADO")
        @JsonProperty("VALOR_LPCO_VINCULADO")
        VALOR_LPCO_VINCULADO("VALOR_LPCO_VINCULADO"),

        @XmlEnumValue("CHAVE_NFE")
        @JsonProperty("CHAVE_NFE")
        CHAVE_NFE("CHAVE_NFE"),

        @XmlEnumValue("CPF_CNPJ")
        @JsonProperty("CPF_CNPJ")
        CPF_CNPJ("CPF_CNPJ"),

        @XmlEnumValue("CNPJ")
        @JsonProperty("CNPJ")
        CNPJ("CNPJ"),

        @XmlEnumValue("LISTA_TABX_FILTRO")
        @JsonProperty("LISTA_TABX_FILTRO")
        LISTA_TABX_FILTRO("LISTA_TABX_FILTRO");


        private final String value;

        TipoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoEnum fromValue(String v) {
            for (TipoEnum b : TipoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoEnum");
        }
    }

    @XmlElement(name = "tipo", required = true)
    @ApiModelProperty(example = "LISTA_ESTATICA", required = true, value = "Tipo da informação recebida pelo campo<br>Tamanho mínimo: 1 <br>Tamanho máximo: 40")
    /**
     * Tipo da informação recebida pelo campo<br>Tamanho mínimo: 1 <br>Tamanho máximo: 40
     **/
    private TipoEnum tipo = null;

    @XmlElement(name = "validacao", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private ValidacaoCampoLpco validacao = null;

    @XmlElement(name = "condicaoPreenchimento")
    @ApiModelProperty(example = "1) 'ATT_1 == 04 || == 05 || == 06', 2) 'ATT_1 > 10 && < 100'", value = "Indica em qual condição este campo pode ser preenchido. Os operadores condicionais são '<', '<=', '>', '>=', '==', '!=', '&&', '||', e o campo será preenchido com a sentença completa, conforme os exemplos")
    /**
     * Indica em qual condição este campo pode ser preenchido. Os operadores condicionais são '<', '<=', '>', '>=', '==', '!=', '&&', '||', e o campo será preenchido com a sentença completa, conforme os exemplos
     **/
    private String condicaoPreenchimento = null;

    @XmlElement(name = "codigoAtributoPai")
    @ApiModelProperty(example = "ATT_1", value = "Código do atributo condicionante a ser informado no campo LPCO na propriedade 'codigoAtributoPai'")
    /**
     * Código do atributo condicionante a ser informado no campo LPCO na propriedade 'codigoAtributoPai'
     **/
    private String codigoAtributoPai = null;

    @XmlElement(name = "subatributos")
    @ApiModelProperty(value = "Lista de subatributos que compõem este campo quando for um atributo composto")
    @Valid
    /**
     * Lista de subatributos que compõem este campo quando for um atributo composto
     **/
    private List<CampoFormulario> subatributos = null;

    @XmlElement(name = "codigosCamposFiltro")
    @ApiModelProperty(example = "[\"ATT_1\", \"NCM\"]", value = "Códigos dos campos que são utilizados como filtro para definição do domínio deste campo. Utilizado apenas quando o tipo do campo é LISTA_TABX_FILTRO")
    /**
     * Códigos dos campos que são utilizados como filtro para definição do domínio deste campo. Utilizado apenas quando o tipo do campo é LISTA_TABX_FILTRO
     **/
    private List<String> codigosCamposFiltro = null;

    @XmlElement(name = "orientacao")
    @ApiModelProperty(example = "Preencher o valor conforme a máscara do campo.", value = "Orientação de como preencher o campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.")
    /**
     * Orientação de como preencher o campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.
     **/
    private String orientacao = null;

    @XmlElement(name = "exemplo")
    @ApiModelProperty(example = "{ \"codigo\": \"ATT_0001\", \"listaValor\": [ \"true\"] }", value = "Exemplo de JSON para preenchimento do campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.")
    /**
     * Exemplo de JSON para preenchimento do campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.
     **/
    private String exemplo = null;

    @XmlElement(name = "nomeIdentificadorAtributo")
    @ApiModelProperty(example = "Destaque da NCM 01012000", value = "Nome único de identificação de campos que são atributos.")
    /**
     * Nome único de identificação de campos que são atributos.
     **/
    private String nomeIdentificadorAtributo = null;

    /**
     * Código do campo ou atributo do NCM&lt;BR&gt;Tamanho máximo: 40&lt;br&gt;Formato: Valores do domínio OU código de atributo no formato ATT_NNNNNNNNN&lt;br&gt;Lei de formação: O código do campo pode ser um dos tipos padrão pré-definidos no domínio ou um código de um atributo do Cadastro de Atributos&lt;br&gt;Domínio: PAIS_DESTINO&lt;br&gt;PAIS_IMPORTADOR&lt;br&gt;SITUACAO_ESPECIAL&lt;br&gt;TRATAMENTO_PRIORITARIO&lt;br&gt;NCM&lt;br&gt;ENQUADRAMENTO_OPERACAO&lt;br&gt;URF_EMBARQUE&lt;br&gt;URF_DESPACHO&lt;br&gt;RECINTO_EMBARQUE&lt;br&gt;RECINTO_DESPACHO&lt;br&gt;CONDICAO_VENDA&lt;br&gt;VIA_ESPECIAL_TRANSPORTE&lt;br&gt;MOEDA&lt;br&gt;MOTIVO_DISPENSA_NF&lt;br&gt;IMPORTADOR&lt;br&gt;CHAVE_ACESSO_NFE&lt;br&gt;QTDE_COMERCIALIZADA&lt;br&gt;QTDE_ESTATISTICA&lt;br&gt;VMLE&lt;br&gt;CODIGO_PRODUTO&lt;br&gt;CPF_CNPJ_EXPORTADOR&lt;br&gt;CPF_CNPJ_DECLARANTE&lt;br&gt;ENDERECO_IMPORTADOR&lt;br&gt;PESO_LIQUIDO_TOTAL&lt;br&gt;NUMERO_CONTEINER&lt;br&gt;NUMERO_LACRE&lt;br&gt;CNPJ_TRANSPORTADOR&lt;br&gt;NOME_TRANSPORTADOR_ESTRANGEIRO&lt;br&gt;TIPOS_EMBALAGEM&lt;br&gt;NOME_CONSIGNATARIO&lt;br&gt;ENDERECO_CONSIGNATARIO&lt;br&gt;VALOR_FINANCIADO&lt;br&gt;VALOR_CONDICAO_VENDA&lt;br&gt;FORMA_EXPORTACAO&lt;br&gt;PAIS_ORIGEM&lt;br&gt;PAIS_AQUISICAO&lt;br&gt;PAIS_PROCEDENCIA&lt;br&gt;CPF_CNPJ_IMPORTADOR&lt;br&gt;CODIGO_NALADI&lt;br&gt;CODIGO_FUNDAMENTO&lt;br&gt;CONDICAO_MERCADORIA&lt;br&gt;EXPORTADOR_E_FABRICANTE_DO_PRODUTO&lt;br&gt;CRONOGRAMA_EMBARQUE&lt;br&gt;CRONOGRAMA_FATURAMENTO&lt;br&gt;RUC&lt;br&gt;NUMERO_CONHECIMENTO&lt;br&gt;PAIS_CONSIGNATARIO&lt;br&gt;TIPO_EMBALAGEM_LISTA&lt;br&gt;TIPO_IMPORTADOR_DUIMP&lt;br&gt;INDICACAO_IMPORTACAO_TERCEIROS&lt;br&gt;MOEDA_NEGOCIADA_DUIMP&lt;br&gt;FABRICANTE_PRODUTOR&lt;br&gt;EXPORTADOR_ESTRANGEIRO&lt;br&gt;UNIDADE_LOCALIZACAO_CARGA&lt;br&gt;UNIDADE_ENTRADA_DESCARGA&lt;br&gt;VIA_TRANSPORTE&lt;br&gt;TIPO_EMBALAGEM_ITEM_CARGA&lt;br&gt;VALOR_UNITARIO_CONDICAO_VENDA&lt;br&gt;LOCAL_EMBARQUE&lt;br&gt;FUNDAMENTO_LEGAL&lt;br&gt;COBERTURA_CAMBIAL
     *
     * @return codigo
     **/
    @JsonProperty("codigo")
    @NotNull
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public CampoFormulario codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Nome descritivo do campo&lt;br&gt;Tamanho mínimo: 1 &lt;br&gt;Tamanho máximo: 40
     *
     * @return nome
     **/
    @JsonProperty("nome")
    @NotNull
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public CampoFormulario nome(String nome) {
        this.nome = nome;
        return this;
    }

    /**
     * Unidade de medida que será retornada para os campos QTDE_ESTATISTICA e QTDE_COMERCIALIZADA e deverá ser informada para QTDE_COMERCIALIZADA&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 60
     *
     * @return unidadeMedida
     **/
    @JsonProperty("unidadeMedida")
    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public CampoFormulario unidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
        return this;
    }

    /**
     * Tipo da informação recebida pelo campo&lt;br&gt;Tamanho mínimo: 1 &lt;br&gt;Tamanho máximo: 40
     *
     * @return tipo
     **/
    @JsonProperty("tipo")
    @NotNull
    public String getTipo() {
        if (tipo == null) {
            return null;
        }
        return tipo.value();
    }

    public void setTipo(TipoEnum tipo) {
        this.tipo = tipo;
    }

    public CampoFormulario tipo(TipoEnum tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Get validacao
     *
     * @return validacao
     **/
    @JsonProperty("validacao")
    @NotNull
    public ValidacaoCampoLpco getValidacao() {
        return validacao;
    }

    public void setValidacao(ValidacaoCampoLpco validacao) {
        this.validacao = validacao;
    }

    public CampoFormulario validacao(ValidacaoCampoLpco validacao) {
        this.validacao = validacao;
        return this;
    }

    /**
     * Indica em qual condição este campo pode ser preenchido. Os operadores condicionais são &#39;&lt;&#39;, &#39;&lt;&#x3D;&#39;, &#39;&gt;&#39;, &#39;&gt;&#x3D;&#39;, &#39;&#x3D;&#x3D;&#39;, &#39;!&#x3D;&#39;, &#39;&amp;&amp;&#39;, &#39;||&#39;, e o campo será preenchido com a sentença completa, conforme os exemplos
     *
     * @return condicaoPreenchimento
     **/
    @JsonProperty("condicaoPreenchimento")
    public String getCondicaoPreenchimento() {
        return condicaoPreenchimento;
    }

    public void setCondicaoPreenchimento(String condicaoPreenchimento) {
        this.condicaoPreenchimento = condicaoPreenchimento;
    }

    public CampoFormulario condicaoPreenchimento(String condicaoPreenchimento) {
        this.condicaoPreenchimento = condicaoPreenchimento;
        return this;
    }

    /**
     * Código do atributo condicionante a ser informado no campo LPCO na propriedade &#39;codigoAtributoPai&#39;
     *
     * @return codigoAtributoPai
     **/
    @JsonProperty("codigoAtributoPai")
    public String getCodigoAtributoPai() {
        return codigoAtributoPai;
    }

    public void setCodigoAtributoPai(String codigoAtributoPai) {
        this.codigoAtributoPai = codigoAtributoPai;
    }

    public CampoFormulario codigoAtributoPai(String codigoAtributoPai) {
        this.codigoAtributoPai = codigoAtributoPai;
        return this;
    }

    /**
     * Lista de subatributos que compõem este campo quando for um atributo composto
     *
     * @return subatributos
     **/
    @JsonProperty("subatributos")
    public List<CampoFormulario> getSubatributos() {
        return subatributos;
    }

    public void setSubatributos(List<CampoFormulario> subatributos) {
        this.subatributos = subatributos;
    }

    public CampoFormulario subatributos(List<CampoFormulario> subatributos) {
        this.subatributos = subatributos;
        return this;
    }

    public CampoFormulario addSubatributosItem(CampoFormulario subatributosItem) {
        this.subatributos.add(subatributosItem);
        return this;
    }

    /**
     * Códigos dos campos que são utilizados como filtro para definição do domínio deste campo. Utilizado apenas quando o tipo do campo é LISTA_TABX_FILTRO
     *
     * @return codigosCamposFiltro
     **/
    @JsonProperty("codigosCamposFiltro")
    public List<String> getCodigosCamposFiltro() {
        return codigosCamposFiltro;
    }

    public void setCodigosCamposFiltro(List<String> codigosCamposFiltro) {
        this.codigosCamposFiltro = codigosCamposFiltro;
    }

    public CampoFormulario codigosCamposFiltro(List<String> codigosCamposFiltro) {
        this.codigosCamposFiltro = codigosCamposFiltro;
        return this;
    }

    public CampoFormulario addCodigosCamposFiltroItem(String codigosCamposFiltroItem) {
        this.codigosCamposFiltro.add(codigosCamposFiltroItem);
        return this;
    }

    /**
     * Orientação de como preencher o campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.
     *
     * @return orientacao
     **/
    @JsonProperty("orientacao")
    public String getOrientacao() {
        return orientacao;
    }

    public void setOrientacao(String orientacao) {
        this.orientacao = orientacao;
    }

    public CampoFormulario orientacao(String orientacao) {
        this.orientacao = orientacao;
        return this;
    }

    /**
     * Exemplo de JSON para preenchimento do campo nos serviços de inclusão, alteração e retifiação de pedido LPCO.
     *
     * @return exemplo
     **/
    @JsonProperty("exemplo")
    public String getExemplo() {
        return exemplo;
    }

    public void setExemplo(String exemplo) {
        this.exemplo = exemplo;
    }

    public CampoFormulario exemplo(String exemplo) {
        this.exemplo = exemplo;
        return this;
    }

    /**
     * Nome único de identificação de campos que são atributos.
     *
     * @return nomeIdentificadorAtributo
     **/
    @JsonProperty("nomeIdentificadorAtributo")
    public String getNomeIdentificadorAtributo() {
        return nomeIdentificadorAtributo;
    }

    public void setNomeIdentificadorAtributo(String nomeIdentificadorAtributo) {
        this.nomeIdentificadorAtributo = nomeIdentificadorAtributo;
    }

    public CampoFormulario nomeIdentificadorAtributo(String nomeIdentificadorAtributo) {
        this.nomeIdentificadorAtributo = nomeIdentificadorAtributo;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CampoFormulario {\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
                "    unidadeMedida: " + toIndentedString(unidadeMedida) + "\n" +
                "    tipo: " + toIndentedString(tipo) + "\n" +
                "    validacao: " + toIndentedString(validacao) + "\n" +
                "    condicaoPreenchimento: " + toIndentedString(condicaoPreenchimento) + "\n" +
                "    codigoAtributoPai: " + toIndentedString(codigoAtributoPai) + "\n" +
                "    subatributos: " + toIndentedString(subatributos) + "\n" +
                "    codigosCamposFiltro: " + toIndentedString(codigosCamposFiltro) + "\n" +
                "    orientacao: " + toIndentedString(orientacao) + "\n" +
                "    exemplo: " + toIndentedString(exemplo) + "\n" +
                "    nomeIdentificadorAtributo: " + toIndentedString(nomeIdentificadorAtributo) + "\n" +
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
