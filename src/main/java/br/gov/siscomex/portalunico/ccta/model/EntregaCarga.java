package br.gov.siscomex.portalunico.ccta.model;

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
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntregaCarga", propOrder =
        {"cnpjResponsavelArquivo", "cnpjResponsavelEntrega", "comprovanteIcmsApresentado", "contingencia", "dataEmissao", "dataHoraEntrega", "documentosTransporte", "estoqueDescarregado", "identificacaoCarga", "numeroDocumentoSaida", "observacoes", "pesoEntrega", "recebedor", "recintoAduaneiro", "tipoCarga", "tipoDocumentoSaida", "tipoEntrega", "unidadeRFB", "volumeEntrega"
        })

@XmlRootElement(name = "EntregaCarga")
public class EntregaCarga {

    @XmlElement(name = "cnpjResponsavelArquivo")
    @ApiModelProperty(example = "00000000000191", value = "CNPJ do responsável pelo arquivo do conhecimento de carga.<br/>Somente deve ser informado para conhecimentos do tipo HAWB<br/>Tamanho: 8<br/>Formato: NNNNNNNN ou <br/>Tamanho: 14<br/>Formato: NNNNNNNNNNNNNN<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>")
    /**
     * CNPJ do responsável pelo arquivo do conhecimento de carga.<br/>Somente deve ser informado para conhecimentos do tipo HAWB<br/>Tamanho: 8<br/>Formato: NNNNNNNN ou <br/>Tamanho: 14<br/>Formato: NNNNNNNNNNNNNN<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>
     **/
    private String cnpjResponsavelArquivo = null;

    @XmlElement(name = "cnpjResponsavelEntrega", required = true)
    @ApiModelProperty(example = "00000000000191", required = true, value = "CNPJ do responsável pela entrega da carga.<br/>Tamanho: 14<br/>Formato: NNNNNNNNNNNNNN")
    /**
     * CNPJ do responsável pela entrega da carga.<br/>Tamanho: 14<br/>Formato: NNNNNNNNNNNNNN
     **/
    private String cnpjResponsavelEntrega = null;

    @XmlElement(name = "comprovanteIcmsApresentado", required = true)
    @ApiModelProperty(example = "true", required = true, value = "Indica a apresentação de comprovante de pagamento/exoneração do ICMS")
    /**
     * Indica a apresentação de comprovante de pagamento/exoneração do ICMS
     **/
    private Boolean comprovanteIcmsApresentado = null;

    @XmlElement(name = "contingencia", required = true)
    @ApiModelProperty(example = "false", required = true, value = "Indica que a entrega foi realizada em contingência")
    /**
     * Indica que a entrega foi realizada em contingência
     **/
    private Boolean contingencia = null;

    @XmlElement(name = "dataEmissao")
    @ApiModelProperty(example = "2020-08-07", value = "Data da emissão do conhecimento.<br/>Obrigatório para tipos de conhecimento AWB, MAWB, HAWB (conhecimentos do aéreo) e CRT (Conhecimento Internacional de Transporte Rodoviário).<br/>Para o tipo DSIC não deve ser informado.<br/>Formato: yyyy-MM-dd<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>")
    /**
     * Data da emissão do conhecimento.<br/>Obrigatório para tipos de conhecimento AWB, MAWB, HAWB (conhecimentos do aéreo) e CRT (Conhecimento Internacional de Transporte Rodoviário).<br/>Para o tipo DSIC não deve ser informado.<br/>Formato: yyyy-MM-dd<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>
     **/
    private String dataEmissao = null;

    @XmlElement(name = "dataHoraEntrega")
    @ApiModelProperty(example = "2020-08-07T15:45:38-03:00", value = "Data e hora da entrega efetiva no caso de entrega em contingência<br/>Formato: yyyy-MM-dd'T'HH:mm:ssZ")
    /**
     * Data e hora da entrega efetiva no caso de entrega em contingência<br/>Formato: yyyy-MM-dd'T'HH:mm:ssZ
     **/
    private OffsetDateTime dataHoraEntrega = null;

    @XmlElement(name = "documentosTransporte")
    @ApiModelProperty(value = "Lista de identificação MIC/DTA - Manifesto Internacional de Carga / Declaração de Trânsito Aduaneiro.")
    @Valid
    /**
     * Lista de identificação MIC/DTA - Manifesto Internacional de Carga / Declaração de Trânsito Aduaneiro.
     **/
    private List<DocumentoTransporteCommand> documentosTransporte = null;

    @XmlElement(name = "estoqueDescarregado")
    @ApiModelProperty(value = "")
    @Valid
    private List<EntregaEstoqueCommand> estoqueDescarregado = null;

    @XmlElement(name = "identificacaoCarga")
    @ApiModelProperty(example = "43NQKMM8KNT", value = "Identificação da carga (AWB/MAWB/HAWB/DSIC/CRT)<br/>Tamanho mínimo: 1<br/>Tamanho máximo: 35<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>")
    /**
     * Identificação da carga (AWB/MAWB/HAWB/DSIC/CRT)<br/>Tamanho mínimo: 1<br/>Tamanho máximo: 35<p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>
     **/
    private String identificacaoCarga = null;

    @XmlElement(name = "numeroDocumentoSaida", required = true)
    @ApiModelProperty(example = "5490178901", required = true, value = "Número de documento de saída<br/>Tamanho mínimo: 1<br/>Tamanho máximo:17<br/> Formato: NNNNNNNNNNNNNNNNN")
    /**
     * Número de documento de saída<br/>Tamanho mínimo: 1<br/>Tamanho máximo:17<br/> Formato: NNNNNNNNNNNNNNNNN
     **/
    private String numeroDocumentoSaida = null;

    @XmlElement(name = "observacoes")
    @ApiModelProperty(example = "Entrega realizada com a apresentação de documentação", value = "Observações sobre a entrega<br/>Tamanho máximo: 300")
    /**
     * Observações sobre a entrega<br/>Tamanho máximo: 300
     **/
    private String observacoes = null;

    @XmlElement(name = "pesoEntrega")
    @ApiModelProperty(example = "105.478", value = "Peso em Kg<br/>Tamanho: 7,3<br/>Formato: Decimal, com até 3 casas decimais separadas por ponto.")
    @Valid
    /**
     * Peso em Kg<br/>Tamanho: 7,3<br/>Formato: Decimal, com até 3 casas decimais separadas por ponto.
     **/
    private BigDecimal pesoEntrega = null;

    @XmlElement(name = "recebedor", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private RecebedorEntregaCarga recebedor = null;

    @XmlElement(name = "recintoAduaneiro")
    @ApiModelProperty(example = "7911101", value = "Recinto Aduaneiro do Depositário responsável pela entrega.<br/>Este campo é obrigatório para o Depositário e não deve ser informado para outros intervenientes.")
    /**
     * Recinto Aduaneiro do Depositário responsável pela entrega.<br/>Este campo é obrigatório para o Depositário e não deve ser informado para outros intervenientes.
     **/
    private String recintoAduaneiro = null;


    @XmlType(name = "TipoCargaEnum")
    @XmlEnum(String.class)
    public enum TipoCargaEnum {

        @XmlEnumValue("740")
        @JsonProperty("740")
        _740("740"),

        @XmlEnumValue("741")
        @JsonProperty("741")
        _741("741"),

        @XmlEnumValue("703")
        @JsonProperty("703")
        _703("703"),

        @XmlEnumValue("14")
        @JsonProperty("14")
        _14("14"),

        @XmlEnumValue("13")
        @JsonProperty("13")
        _13("13");


        private final String value;

        TipoCargaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoCargaEnum fromValue(String v) {
            for (TipoCargaEnum b : TipoCargaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoCargaEnum");
        }
    }

    @XmlElement(name = "tipoCarga")
    @ApiModelProperty(example = "740", value = "Tipo de carga. <p>Os tipos podem ser:</p><ul><li><em>740</em> – Air Waybill.</li><li><em>741</em> – Master Air Waybill.</li><li><em>703</em> – House Air Waybill.</li><li><em>14</em> – DSIC - Documento Subsidiário de Identificação de Carga.</li><li><em>13</em> – CRT - Conhecimento Internacional de Transporte Rodoviário.</li></ul><p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>")
    /**
     * Tipo de carga. <p>Os tipos podem ser:</p><ul><li><em>740</em> – Air Waybill.</li><li><em>741</em> – Master Air Waybill.</li><li><em>703</em> – House Air Waybill.</li><li><em>14</em> – DSIC - Documento Subsidiário de Identificação de Carga.</li><li><em>13</em> – CRT - Conhecimento Internacional de Transporte Rodoviário.</li></ul><p>Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>
     **/
    private TipoCargaEnum tipoCarga = null;


    @XmlType(name = "TipoDocumentoSaidaEnum")
    @XmlEnum(String.class)
    public enum TipoDocumentoSaidaEnum {

        @XmlEnumValue("DI")
        @JsonProperty("DI")
        DI("DI"),

        @XmlEnumValue("PROCESSO")
        @JsonProperty("PROCESSO")
        PROCESSO("PROCESSO"),

        @XmlEnumValue("EDMOV")
        @JsonProperty("EDMOV")
        EDMOV("EDMOV"),

        @XmlEnumValue("OUTROS")
        @JsonProperty("OUTROS")
        OUTROS("OUTROS"),

        @XmlEnumValue("PMD")
        @JsonProperty("PMD")
        PMD("PMD"),

        @XmlEnumValue("PDE_TR")
        @JsonProperty("PDE_TR")
        PDE_TR("PDE_TR"),

        @XmlEnumValue("DSI")
        @JsonProperty("DSI")
        DSI("DSI"),

        @XmlEnumValue("DSI_FORMULARIO")
        @JsonProperty("DSI_FORMULARIO")
        DSI_FORMULARIO("DSI_FORMULARIO"),

        @XmlEnumValue("DUIMP")
        @JsonProperty("DUIMP")
        DUIMP("DUIMP");


        private final String value;

        TipoDocumentoSaidaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoDocumentoSaidaEnum fromValue(String v) {
            for (TipoDocumentoSaidaEnum b : TipoDocumentoSaidaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoDocumentoSaidaEnum");
        }
    }

    @XmlElement(name = "tipoDocumentoSaida", required = true)
    @ApiModelProperty(example = "PROCESSO", required = true, value = "Tipo de documento de saída. O CRT não pode ser vinculado ao documento de saída DI (vinculação automática).")
    /**
     * Tipo de documento de saída. O CRT não pode ser vinculado ao documento de saída DI (vinculação automática).
     **/
    private TipoDocumentoSaidaEnum tipoDocumentoSaida = null;


    @XmlType(name = "TipoEntregaEnum")
    @XmlEnum(String.class)
    public enum TipoEntregaEnum {

        @XmlEnumValue("PARCIAL")
        @JsonProperty("PARCIAL")
        PARCIAL("PARCIAL"),

        @XmlEnumValue("TOTAL")
        @JsonProperty("TOTAL")
        TOTAL("TOTAL");


        private final String value;

        TipoEntregaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoEntregaEnum fromValue(String v) {
            for (TipoEntregaEnum b : TipoEntregaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoEntregaEnum");
        }
    }

    @XmlElement(name = "tipoEntrega", required = true)
    @ApiModelProperty(example = "TOTAL", required = true, value = "Indicador para entrega parcial ou total<p>Informar 'TOTAL' para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>")
    /**
     * Indicador para entrega parcial ou total<p>Informar 'TOTAL' para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.</p>
     **/
    private TipoEntregaEnum tipoEntrega = null;

    @XmlElement(name = "unidadeRFB")
    @ApiModelProperty(example = "0717700", value = "Unidade da RFB da Cia. Aérea ou Depositário responsável pela entrega<br/>Este campo é obrigatório para Cia. Aérea e opcional para o Depositário.")
    /**
     * Unidade da RFB da Cia. Aérea ou Depositário responsável pela entrega<br/>Este campo é obrigatório para Cia. Aérea e opcional para o Depositário.
     **/
    private String unidadeRFB = null;

    @XmlElement(name = "volumeEntrega", required = true)
    @ApiModelProperty(example = "5", required = true, value = "Quantidade de volumes<br/>Tamanho: 4<br/>Formato: Inteiro, com até 4 digitos")
    /**
     * Quantidade de volumes<br/>Tamanho: 4<br/>Formato: Inteiro, com até 4 digitos
     **/
    private Long volumeEntrega = null;

    /**
     * CNPJ do responsável pelo arquivo do conhecimento de carga.&lt;br/&gt;Somente deve ser informado para conhecimentos do tipo HAWB&lt;br/&gt;Tamanho: 8&lt;br/&gt;Formato: NNNNNNNN ou &lt;br/&gt;Tamanho: 14&lt;br/&gt;Formato: NNNNNNNNNNNNNN&lt;p&gt;Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.&lt;/p&gt;
     *
     * @return cnpjResponsavelArquivo
     **/
    @JsonProperty("cnpjResponsavelArquivo")
    public String getCnpjResponsavelArquivo() {
        return cnpjResponsavelArquivo;
    }

    public void setCnpjResponsavelArquivo(String cnpjResponsavelArquivo) {
        this.cnpjResponsavelArquivo = cnpjResponsavelArquivo;
    }

    public EntregaCarga cnpjResponsavelArquivo(String cnpjResponsavelArquivo) {
        this.cnpjResponsavelArquivo = cnpjResponsavelArquivo;
        return this;
    }

    /**
     * CNPJ do responsável pela entrega da carga.&lt;br/&gt;Tamanho: 14&lt;br/&gt;Formato: NNNNNNNNNNNNNN
     *
     * @return cnpjResponsavelEntrega
     **/
    @JsonProperty("cnpjResponsavelEntrega")
    @NotNull
    public String getCnpjResponsavelEntrega() {
        return cnpjResponsavelEntrega;
    }

    public void setCnpjResponsavelEntrega(String cnpjResponsavelEntrega) {
        this.cnpjResponsavelEntrega = cnpjResponsavelEntrega;
    }

    public EntregaCarga cnpjResponsavelEntrega(String cnpjResponsavelEntrega) {
        this.cnpjResponsavelEntrega = cnpjResponsavelEntrega;
        return this;
    }

    /**
     * Indica a apresentação de comprovante de pagamento/exoneração do ICMS
     *
     * @return comprovanteIcmsApresentado
     **/
    @JsonProperty("comprovanteIcmsApresentado")
    @NotNull
    public Boolean isisComprovanteIcmsApresentado() {
        return comprovanteIcmsApresentado;
    }

    public void setComprovanteIcmsApresentado(Boolean comprovanteIcmsApresentado) {
        this.comprovanteIcmsApresentado = comprovanteIcmsApresentado;
    }

    public EntregaCarga comprovanteIcmsApresentado(Boolean comprovanteIcmsApresentado) {
        this.comprovanteIcmsApresentado = comprovanteIcmsApresentado;
        return this;
    }

    /**
     * Indica que a entrega foi realizada em contingência
     *
     * @return contingencia
     **/
    @JsonProperty("contingencia")
    @NotNull
    public Boolean isisContingencia() {
        return contingencia;
    }

    public void setContingencia(Boolean contingencia) {
        this.contingencia = contingencia;
    }

    public EntregaCarga contingencia(Boolean contingencia) {
        this.contingencia = contingencia;
        return this;
    }

    /**
     * Data da emissão do conhecimento.&lt;br/&gt;Obrigatório para tipos de conhecimento AWB, MAWB, HAWB (conhecimentos do aéreo) e CRT (Conhecimento Internacional de Transporte Rodoviário).&lt;br/&gt;Para o tipo DSIC não deve ser informado.&lt;br/&gt;Formato: yyyy-MM-dd&lt;p&gt;Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.&lt;/p&gt;
     *
     * @return dataEmissao
     **/
    @JsonProperty("dataEmissao")
    public String getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(String dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public EntregaCarga dataEmissao(String dataEmissao) {
        this.dataEmissao = dataEmissao;
        return this;
    }

    /**
     * Data e hora da entrega efetiva no caso de entrega em contingência&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ssZ
     *
     * @return dataHoraEntrega
     **/
    @JsonProperty("dataHoraEntrega")
    public OffsetDateTime getDataHoraEntrega() {
        return dataHoraEntrega;
    }

    public void setDataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
    }

    public EntregaCarga dataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
        return this;
    }

    /**
     * Lista de identificação MIC/DTA - Manifesto Internacional de Carga / Declaração de Trânsito Aduaneiro.
     *
     * @return documentosTransporte
     **/
    @JsonProperty("documentosTransporte")
    public List<DocumentoTransporteCommand> getDocumentosTransporte() {
        return documentosTransporte;
    }

    public void setDocumentosTransporte(List<DocumentoTransporteCommand> documentosTransporte) {
        this.documentosTransporte = documentosTransporte;
    }

    public EntregaCarga documentosTransporte(List<DocumentoTransporteCommand> documentosTransporte) {
        this.documentosTransporte = documentosTransporte;
        return this;
    }

    public EntregaCarga addDocumentosTransporteItem(DocumentoTransporteCommand documentosTransporteItem) {
        this.documentosTransporte.add(documentosTransporteItem);
        return this;
    }

    /**
     * Get estoqueDescarregado
     *
     * @return estoqueDescarregado
     **/
    @JsonProperty("estoqueDescarregado")
    public List<EntregaEstoqueCommand> getEstoqueDescarregado() {
        return estoqueDescarregado;
    }

    public void setEstoqueDescarregado(List<EntregaEstoqueCommand> estoqueDescarregado) {
        this.estoqueDescarregado = estoqueDescarregado;
    }

    public EntregaCarga estoqueDescarregado(List<EntregaEstoqueCommand> estoqueDescarregado) {
        this.estoqueDescarregado = estoqueDescarregado;
        return this;
    }

    public EntregaCarga addEstoqueDescarregadoItem(EntregaEstoqueCommand estoqueDescarregadoItem) {
        this.estoqueDescarregado.add(estoqueDescarregadoItem);
        return this;
    }

    /**
     * Identificação da carga (AWB/MAWB/HAWB/DSIC/CRT)&lt;br/&gt;Tamanho mínimo: 1&lt;br/&gt;Tamanho máximo: 35&lt;p&gt;Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.&lt;/p&gt;
     *
     * @return identificacaoCarga
     **/
    @JsonProperty("identificacaoCarga")
    public String getIdentificacaoCarga() {
        return identificacaoCarga;
    }

    public void setIdentificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
    }

    public EntregaCarga identificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
        return this;
    }

    /**
     * Número de documento de saída&lt;br/&gt;Tamanho mínimo: 1&lt;br/&gt;Tamanho máximo:17&lt;br/&gt; Formato: NNNNNNNNNNNNNNNNN
     *
     * @return numeroDocumentoSaida
     **/
    @JsonProperty("numeroDocumentoSaida")
    @NotNull
    public String getNumeroDocumentoSaida() {
        return numeroDocumentoSaida;
    }

    public void setNumeroDocumentoSaida(String numeroDocumentoSaida) {
        this.numeroDocumentoSaida = numeroDocumentoSaida;
    }

    public EntregaCarga numeroDocumentoSaida(String numeroDocumentoSaida) {
        this.numeroDocumentoSaida = numeroDocumentoSaida;
        return this;
    }

    /**
     * Observações sobre a entrega&lt;br/&gt;Tamanho máximo: 300
     *
     * @return observacoes
     **/
    @JsonProperty("observacoes")
    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public EntregaCarga observacoes(String observacoes) {
        this.observacoes = observacoes;
        return this;
    }

    /**
     * Peso em Kg&lt;br/&gt;Tamanho: 7,3&lt;br/&gt;Formato: Decimal, com até 3 casas decimais separadas por ponto.
     *
     * @return pesoEntrega
     **/
    @JsonProperty("pesoEntrega")
    public BigDecimal getPesoEntrega() {
        return pesoEntrega;
    }

    public void setPesoEntrega(BigDecimal pesoEntrega) {
        this.pesoEntrega = pesoEntrega;
    }

    public EntregaCarga pesoEntrega(BigDecimal pesoEntrega) {
        this.pesoEntrega = pesoEntrega;
        return this;
    }

    /**
     * Get recebedor
     *
     * @return recebedor
     **/
    @JsonProperty("recebedor")
    @NotNull
    public RecebedorEntregaCarga getRecebedor() {
        return recebedor;
    }

    public void setRecebedor(RecebedorEntregaCarga recebedor) {
        this.recebedor = recebedor;
    }

    public EntregaCarga recebedor(RecebedorEntregaCarga recebedor) {
        this.recebedor = recebedor;
        return this;
    }

    /**
     * Recinto Aduaneiro do Depositário responsável pela entrega.&lt;br/&gt;Este campo é obrigatório para o Depositário e não deve ser informado para outros intervenientes.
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

    public EntregaCarga recintoAduaneiro(String recintoAduaneiro) {
        this.recintoAduaneiro = recintoAduaneiro;
        return this;
    }

    /**
     * Tipo de carga. &lt;p&gt;Os tipos podem ser:&lt;/p&gt;&lt;ul&gt;&lt;li&gt;&lt;em&gt;740&lt;/em&gt; – Air Waybill.&lt;/li&gt;&lt;li&gt;&lt;em&gt;741&lt;/em&gt; – Master Air Waybill.&lt;/li&gt;&lt;li&gt;&lt;em&gt;703&lt;/em&gt; – House Air Waybill.&lt;/li&gt;&lt;li&gt;&lt;em&gt;14&lt;/em&gt; – DSIC - Documento Subsidiário de Identificação de Carga.&lt;/li&gt;&lt;li&gt;&lt;em&gt;13&lt;/em&gt; – CRT - Conhecimento Internacional de Transporte Rodoviário.&lt;/li&gt;&lt;/ul&gt;&lt;p&gt;Não informar para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.&lt;/p&gt;
     *
     * @return tipoCarga
     **/
    @JsonProperty("tipoCarga")
    public String getTipoCarga() {
        if (tipoCarga == null) {
            return null;
        }
        return tipoCarga.value();
    }

    public void setTipoCarga(TipoCargaEnum tipoCarga) {
        this.tipoCarga = tipoCarga;
    }

    public EntregaCarga tipoCarga(TipoCargaEnum tipoCarga) {
        this.tipoCarga = tipoCarga;
        return this;
    }

    /**
     * Tipo de documento de saída. O CRT não pode ser vinculado ao documento de saída DI (vinculação automática).
     *
     * @return tipoDocumentoSaida
     **/
    @JsonProperty("tipoDocumentoSaida")
    @NotNull
    public String getTipoDocumentoSaida() {
        if (tipoDocumentoSaida == null) {
            return null;
        }
        return tipoDocumentoSaida.value();
    }

    public void setTipoDocumentoSaida(TipoDocumentoSaidaEnum tipoDocumentoSaida) {
        this.tipoDocumentoSaida = tipoDocumentoSaida;
    }

    public EntregaCarga tipoDocumentoSaida(TipoDocumentoSaidaEnum tipoDocumentoSaida) {
        this.tipoDocumentoSaida = tipoDocumentoSaida;
        return this;
    }

    /**
     * Indicador para entrega parcial ou total&lt;p&gt;Informar &#39;TOTAL&#39; para Duimp do tipo SED Entrada/Saída Ficta ou de SED Nacionalização Entreposto.&lt;/p&gt;
     *
     * @return tipoEntrega
     **/
    @JsonProperty("tipoEntrega")
    @NotNull
    public String getTipoEntrega() {
        if (tipoEntrega == null) {
            return null;
        }
        return tipoEntrega.value();
    }

    public void setTipoEntrega(TipoEntregaEnum tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public EntregaCarga tipoEntrega(TipoEntregaEnum tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
        return this;
    }

    /**
     * Unidade da RFB da Cia. Aérea ou Depositário responsável pela entrega&lt;br/&gt;Este campo é obrigatório para Cia. Aérea e opcional para o Depositário.
     *
     * @return unidadeRFB
     **/
    @JsonProperty("unidadeRFB")
    public String getUnidadeRFB() {
        return unidadeRFB;
    }

    public void setUnidadeRFB(String unidadeRFB) {
        this.unidadeRFB = unidadeRFB;
    }

    public EntregaCarga unidadeRFB(String unidadeRFB) {
        this.unidadeRFB = unidadeRFB;
        return this;
    }

    /**
     * Quantidade de volumes&lt;br/&gt;Tamanho: 4&lt;br/&gt;Formato: Inteiro, com até 4 digitos
     *
     * @return volumeEntrega
     **/
    @JsonProperty("volumeEntrega")
    @NotNull
    public Long getVolumeEntrega() {
        return volumeEntrega;
    }

    public void setVolumeEntrega(Long volumeEntrega) {
        this.volumeEntrega = volumeEntrega;
    }

    public EntregaCarga volumeEntrega(Long volumeEntrega) {
        this.volumeEntrega = volumeEntrega;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EntregaCarga {\n" +
                "    cnpjResponsavelArquivo: " + toIndentedString(cnpjResponsavelArquivo) + "\n" +
                "    cnpjResponsavelEntrega: " + toIndentedString(cnpjResponsavelEntrega) + "\n" +
                "    comprovanteIcmsApresentado: " + toIndentedString(comprovanteIcmsApresentado) + "\n" +
                "    contingencia: " + toIndentedString(contingencia) + "\n" +
                "    dataEmissao: " + toIndentedString(dataEmissao) + "\n" +
                "    dataHoraEntrega: " + toIndentedString(dataHoraEntrega) + "\n" +
                "    documentosTransporte: " + toIndentedString(documentosTransporte) + "\n" +
                "    estoqueDescarregado: " + toIndentedString(estoqueDescarregado) + "\n" +
                "    identificacaoCarga: " + toIndentedString(identificacaoCarga) + "\n" +
                "    numeroDocumentoSaida: " + toIndentedString(numeroDocumentoSaida) + "\n" +
                "    observacoes: " + toIndentedString(observacoes) + "\n" +
                "    pesoEntrega: " + toIndentedString(pesoEntrega) + "\n" +
                "    recebedor: " + toIndentedString(recebedor) + "\n" +
                "    recintoAduaneiro: " + toIndentedString(recintoAduaneiro) + "\n" +
                "    tipoCarga: " + toIndentedString(tipoCarga) + "\n" +
                "    tipoDocumentoSaida: " + toIndentedString(tipoDocumentoSaida) + "\n" +
                "    tipoEntrega: " + toIndentedString(tipoEntrega) + "\n" +
                "    unidadeRFB: " + toIndentedString(unidadeRFB) + "\n" +
                "    volumeEntrega: " + toIndentedString(volumeEntrega) + "\n" +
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
