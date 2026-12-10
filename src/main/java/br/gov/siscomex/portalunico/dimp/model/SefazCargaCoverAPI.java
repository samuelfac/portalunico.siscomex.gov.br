package br.gov.siscomex.portalunico.dimp.model;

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
import java.math.BigDecimal;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazCargaCoverAPI", propOrder =
        {"tipoIdentificacaoCarga", "identificacaoCarga", "uaDeclarada", "ufDeclarada", "recintosLocalizacaoCarga", "uaDestinoFinal", "uaEntradaCarga", "ufEntradaCarga", "viaTransporte", "dataChegada", "paisProcedencia", "pesoLiquido", "moedaFreteTotal", "valorFreteTotalMoedaUtilizada", "valorFreteTotalEmReal", "valorFreteTotalDolar", "valorFreteTotalDestinoEmReal", "valorFreteTotalDestinoDolar", "moedaSeguro", "valorSeguroMoedaUtilizada", "valorSeguroEmReal", "valorSeguroDolar", "dadosCargaAquaviaria", "dadosCargaAerea", "dadosCargaRodoviaria", "moedaFreteCarga", "valorFreteCargaMoedaUtilizada", "valorFreteCargaEmReal", "indicadores", "multiplosConhecimentosCarga", "recintoEntrega", "tipoRecintoEntrega", "utilizacaoProcesso", "embalagens", "indicadorPecasMadeiraConhecimento", "indicadorPecasMadeiraRecepcao", "mercadoriasManuseioEspecial"
        })

@XmlRootElement(name = "SefazCargaCoverAPI")
/**
 * Dados da Carga
 **/
@ApiModel(description = "Dados da Carga")
public class SefazCargaCoverAPI {


    @XmlType(name = "TipoIdentificacaoCargaEnum")
    @XmlEnum(String.class)
    public enum TipoIdentificacaoCargaEnum {

        @XmlEnumValue("CE")
        @JsonProperty("CE")
        CE("CE"),

        @XmlEnumValue("RUC")
        @JsonProperty("RUC")
        RUC("RUC");


        private final String value;

        TipoIdentificacaoCargaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoIdentificacaoCargaEnum fromValue(String v) {
            for (TipoIdentificacaoCargaEnum b : TipoIdentificacaoCargaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoIdentificacaoCargaEnum");
        }
    }

    @XmlElement(name = "tipoIdentificacaoCarga")
    @ApiModelProperty(example = "CE", value = "Tipo de identificação da carga")
    /**
     * Tipo de identificação da carga
     **/
    private TipoIdentificacaoCargaEnum tipoIdentificacaoCarga = null;

    @XmlElement(name = "identificacaoCarga")
    @ApiModelProperty(example = "131905000719512", value = "Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32")
    /**
     * Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32
     **/
    private String identificacaoCarga = null;

    @XmlElement(name = "uaDeclarada")
    @ApiModelProperty(example = "0717600", value = "Código da unidade de despacho declarada pelo importador no registro/retificação da Duimp<br>Tamanho: 7<br>Formato: 'NNNNNNN'")
    /**
     * Código da unidade de despacho declarada pelo importador no registro/retificação da Duimp<br>Tamanho: 7<br>Formato: 'NNNNNNN'
     **/
    private String uaDeclarada = null;

    @XmlElement(name = "ufDeclarada")
    @ApiModelProperty(example = "RJ", value = "Unidade da federação correspondente à unidade de despacho declarada pelo importador no registro/retificação da Duimp<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2")
    /**
     * Unidade da federação correspondente à unidade de despacho declarada pelo importador no registro/retificação da Duimp<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2
     **/
    private String ufDeclarada = null;

    @XmlElement(name = "recintosLocalizacaoCarga")
    @ApiModelProperty(example = "[7912001]", value = "Lista de códigos de recinto alfandegado onde a mercadoria foi armazenada para verificação física. <br>Cada elemento é representado da seguinte forma:<br>Tamanho: 7<br>Formato: 'NNNNNNN'")
    /**
     * Lista de códigos de recinto alfandegado onde a mercadoria foi armazenada para verificação física. <br>Cada elemento é representado da seguinte forma:<br>Tamanho: 7<br>Formato: 'NNNNNNN'
     **/
    private List<String> recintosLocalizacaoCarga = null;

    @XmlElement(name = "uaDestinoFinal")
    @ApiModelProperty(example = "0717600", value = "Código da unidade de destino final da carga<br>Tamanho: 7<br>Formato: 'NNNNNNN'")
    /**
     * Código da unidade de destino final da carga<br>Tamanho: 7<br>Formato: 'NNNNNNN'
     **/
    private String uaDestinoFinal = null;

    @XmlElement(name = "uaEntradaCarga")
    @ApiModelProperty(example = "0717600", value = "Unidade da Receita Federal que jurisdiciona o local de entrada da mercadoria no País<br>Tamanho: 7<br>Formato: 'NNNNNNN'")
    /**
     * Unidade da Receita Federal que jurisdiciona o local de entrada da mercadoria no País<br>Tamanho: 7<br>Formato: 'NNNNNNN'
     **/
    private String uaEntradaCarga = null;

    @XmlElement(name = "ufEntradaCarga")
    @ApiModelProperty(example = "RJ", value = "Unidade da federação de entrada da carga<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2")
    /**
     * Unidade da federação de entrada da carga<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2
     **/
    private String ufEntradaCarga = null;


    @XmlType(name = "ViaTransporteEnum")
    @XmlEnum(String.class)
    public enum ViaTransporteEnum {

        @XmlEnumValue("MARITMO")
        @JsonProperty("MARITMO")
        MARITMO("MARITMO"),

        @XmlEnumValue("AEREA")
        @JsonProperty("AEREA")
        AEREA("AEREA"),

        @XmlEnumValue("RODOVIARIO")
        @JsonProperty("RODOVIARIO")
        RODOVIARIO("RODOVIARIO");


        private final String value;

        ViaTransporteEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static ViaTransporteEnum fromValue(String v) {
            for (ViaTransporteEnum b : ViaTransporteEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to ViaTransporteEnum");
        }
    }

    @XmlElement(name = "viaTransporte")
    @ApiModelProperty(example = "MARITMO", value = "Via utilizada no transporte internacional da carga")
    /**
     * Via utilizada no transporte internacional da carga
     **/
    private ViaTransporteEnum viaTransporte = null;

    @XmlElement(name = "dataChegada")
    @ApiModelProperty(example = "2019-01-30", value = "Data de Chegada da Carga na URF de Localização da Carga.<br>Formato: 'yyyy-MM-dd'")
    /**
     * Data de Chegada da Carga na URF de Localização da Carga.<br>Formato: 'yyyy-MM-dd'
     **/
    private String dataChegada = null;

    @XmlElement(name = "paisProcedencia")
    @ApiModelProperty(value = "")
    @Valid
    private PasDoExportadorEstrangeiroObjetoCompostoPelosAtributosCdigoEDescrio paisProcedencia = null;

    @XmlElement(name = "pesoLiquido")
    @ApiModelProperty(example = "1234567890123456", value = "Peso líquido em quilogramas correspondente ao quantitativo total das mercadorias do item.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    @Valid
    /**
     * Peso líquido em quilogramas correspondente ao quantitativo total das mercadorias do item.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private BigDecimal pesoLiquido = null;

    @XmlElement(name = "moedaFreteTotal")
    @ApiModelProperty(example = "220", value = "Código da moeda do Valor total do Frete. No caso de Duimp com múltiplos conhecimentos, o atributo corresponde à moeda da carga principal.<br> Domínio: Tabela de Moedas do TABX.<br>Tamanho: 3<br>Formato: 'NNN'")
    /**
     * Código da moeda do Valor total do Frete. No caso de Duimp com múltiplos conhecimentos, o atributo corresponde à moeda da carga principal.<br> Domínio: Tabela de Moedas do TABX.<br>Tamanho: 3<br>Formato: 'NNN'
     **/
    private Integer moedaFreteTotal = null;

    @XmlElement(name = "valorFreteTotalMoedaUtilizada")
    @ApiModelProperty(example = "10.12", value = "Valor total do frete na moeda utilizada.<br>Somatório do valor dos componentes do frete (Prepaid e Collect) na moeda utilizada, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte")
    @Valid
    /**
     * Valor total do frete na moeda utilizada.<br>Somatório do valor dos componentes do frete (Prepaid e Collect) na moeda utilizada, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     **/
    private BigDecimal valorFreteTotalMoedaUtilizada = null;

    @XmlElement(name = "valorFreteTotalEmReal")
    @ApiModelProperty(example = "40.48", value = "Valor total do frete em R$ (Reais). <br>Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Real, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Real.  <br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte")
    @Valid
    /**
     * Valor total do frete em R$ (Reais). <br>Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Real, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Real.  <br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     **/
    private BigDecimal valorFreteTotalEmReal = null;

    @XmlElement(name = "valorFreteTotalDolar")
    @ApiModelProperty(example = "40.48", value = "Valor total do frete em Dólares.<br>Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Dólar, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Dólar.  <br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte")
    @Valid
    /**
     * Valor total do frete em Dólares.<br>Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Dólar, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \"capatazia no destino\", quando se aplicar (carga CE Mercante).<br>No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Dólar.  <br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     **/
    private BigDecimal valorFreteTotalDolar = null;

    @XmlElement(name = "valorFreteTotalDestinoEmReal")
    @ApiModelProperty(example = "40.48", value = "Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em R$ (Reais)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte<br>Valor indisponível quando for uma carga do tipo 'ROVIARIA' devido a ausência dos componentes do frete")
    @Valid
    /**
     * Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em R$ (Reais)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte<br>Valor indisponível quando for uma carga do tipo 'ROVIARIA' devido a ausência dos componentes do frete
     **/
    private BigDecimal valorFreteTotalDestinoEmReal = null;

    @XmlElement(name = "valorFreteTotalDestinoDolar")
    @ApiModelProperty(example = "40.48", value = "Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em Dólares<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte<br>Valor indisponível quando for uma carga do tipo 'ROVIARIA' devido a ausência dos componentes do frete")
    @Valid
    /**
     * Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em Dólares<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.<br>Observação:<br>Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte<br>Valor indisponível quando for uma carga do tipo 'ROVIARIA' devido a ausência dos componentes do frete
     **/
    private BigDecimal valorFreteTotalDestinoDolar = null;

    @XmlElement(name = "moedaSeguro")
    @ApiModelProperty(example = "220", value = "Código da moeda negociada do seguro<br> Domínio: Tabela de Moedas do Siscomex.<br>Tamanho: 3<br>Formato: 'NNN'")
    /**
     * Código da moeda negociada do seguro<br> Domínio: Tabela de Moedas do Siscomex.<br>Tamanho: 3<br>Formato: 'NNN'
     **/
    private Integer moedaSeguro = null;

    @XmlElement(name = "valorSeguroMoedaUtilizada")
    @ApiModelProperty(example = "30.12", value = "Valor do seguro na moeda negociada<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do seguro na moeda negociada<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSeguroMoedaUtilizada = null;

    @XmlElement(name = "valorSeguroEmReal")
    @ApiModelProperty(example = "120.48", value = "Valor do seguro em R$ (Reais)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do seguro em R$ (Reais)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSeguroEmReal = null;

    @XmlElement(name = "valorSeguroDolar")
    @ApiModelProperty(example = "120.48", value = "Valor do seguro em Dólares<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do seguro em Dólares<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSeguroDolar = null;

    @XmlElement(name = "dadosCargaAquaviaria")
    @ApiModelProperty(value = "")
    @Valid
    private DadosExclusivosDeUmaCargaAquaviriaNoSiscomexCarga dadosCargaAquaviaria = null;

    @XmlElement(name = "dadosCargaAerea")
    @ApiModelProperty(value = "")
    @Valid
    private DadosEspecficosDeUmaCargaAreaNoCCTImportao dadosCargaAerea = null;

    @XmlElement(name = "dadosCargaRodoviaria")
    @ApiModelProperty(value = "")
    @Valid
    private DadosEspecficosDeUmaCargaRodoviriaNoCCTImportao dadosCargaRodoviaria = null;

    @XmlElement(name = "moedaFreteCarga")
    @ApiModelProperty(example = "220", value = "Código da moeda do Valor do Frete da carga principal.<br> Domínio: Tabela de Moedas do TABX.<br>Tamanho: 3<br>Formato: 'NNN'")
    /**
     * Código da moeda do Valor do Frete da carga principal.<br> Domínio: Tabela de Moedas do TABX.<br>Tamanho: 3<br>Formato: 'NNN'
     **/
    private Integer moedaFreteCarga = null;

    @XmlElement(name = "valorFreteCargaMoedaUtilizada")
    @ApiModelProperty(example = "10.12", value = "Valor total do frete da carga principal na moeda utilizada.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor total do frete da carga principal na moeda utilizada.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFreteCargaMoedaUtilizada = null;

    @XmlElement(name = "valorFreteCargaEmReal")
    @ApiModelProperty(example = "40.48", value = "Valor total do frete da carga principal em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor total do frete da carga principal em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFreteCargaEmReal = null;

    @XmlElement(name = "indicadores", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private DadosDaDuimpRelacionadosAosIndicadoresDaCarga indicadores = null;

    @XmlElement(name = "multiplosConhecimentosCarga")
    @ApiModelProperty(value = "")
    @Valid
    private DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ multiplosConhecimentosCarga = null;

    @XmlElement(name = "recintoEntrega")
    @ApiModelProperty(example = "7912001", value = "Código do recinto onde será feita a entrega, quando se tratar de uma declaração onde a necessidade de entrega pelo número da declaração foi indicada ou pelo motivo de situação especial de despacho ou pelo fundamento legal utilizado.<br>Tamanho: 7<br>Formato: 'NNNNNNN")
    /**
     * Código do recinto onde será feita a entrega, quando se tratar de uma declaração onde a necessidade de entrega pelo número da declaração foi indicada ou pelo motivo de situação especial de despacho ou pelo fundamento legal utilizado.<br>Tamanho: 7<br>Formato: 'NNNNNNN
     **/
    private String recintoEntrega = null;


    @XmlType(name = "TipoRecintoEntregaEnum")
    @XmlEnum(String.class)
    public enum TipoRecintoEntregaEnum {

        @XmlEnumValue("ORIGEM_IN_ENTREGA_FUNDAMENTO")
        @JsonProperty("ORIGEM_IN_ENTREGA_FUNDAMENTO")
        FUNDAMENTO("ORIGEM_IN_ENTREGA_FUNDAMENTO"),

        @XmlEnumValue("ORIGEM_IN_ENTREGA_MOTIVO")
        @JsonProperty("ORIGEM_IN_ENTREGA_MOTIVO")
        MOTIVO("ORIGEM_IN_ENTREGA_MOTIVO");


        private final String value;

        TipoRecintoEntregaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoRecintoEntregaEnum fromValue(String v) {
            for (TipoRecintoEntregaEnum b : TipoRecintoEntregaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoRecintoEntregaEnum");
        }
    }

    @XmlElement(name = "tipoRecintoEntrega")
    @ApiModelProperty(example = "ORIGEM_IN_ENTREGA_MOTIVO", value = "Motivação da necessidade de utilização do recinto para entrega de Duimp: motivo da situação especial de despacho ou fundamento legal utilizado.<br>Domínio: <br>ORIGEM_IN_ENTREGA_FUNDAMENTO - Entrega da Duimp determinada pelo Fundamento Legal,<br>ORIGEM_IN_ENTREGA_MOTIVO - Entrega da Duimp determinada pelo Motivo da Situação Especial de Despacho")
    /**
     * Motivação da necessidade de utilização do recinto para entrega de Duimp: motivo da situação especial de despacho ou fundamento legal utilizado.<br>Domínio: <br>ORIGEM_IN_ENTREGA_FUNDAMENTO - Entrega da Duimp determinada pelo Fundamento Legal,<br>ORIGEM_IN_ENTREGA_MOTIVO - Entrega da Duimp determinada pelo Motivo da Situação Especial de Despacho
     **/
    private TipoRecintoEntregaEnum tipoRecintoEntrega = null;

    @XmlElement(name = "utilizacaoProcesso")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizaoDeProcessoNaCarga utilizacaoProcesso = null;

    @XmlElement(name = "embalagens")
    @ApiModelProperty(value = "Embalagens dos itens da carga (somente carga aquaviária)")
    @Valid
    /**
     * Embalagens dos itens da carga (somente carga aquaviária)
     **/
    private List<SefazEmbalagemCoverAPI> embalagens = null;


    @XmlType(name = "IndicadorPecasMadeiraConhecimentoEnum")
    @XmlEnum(String.class)
    public enum IndicadorPecasMadeiraConhecimentoEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorPecasMadeiraConhecimentoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorPecasMadeiraConhecimentoEnum fromValue(String v) {
            for (IndicadorPecasMadeiraConhecimentoEnum b : IndicadorPecasMadeiraConhecimentoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorPecasMadeiraConhecimentoEnum");
        }
    }

    @XmlElement(name = "indicadorPecasMadeiraConhecimento")
    @ApiModelProperty(example = "N", value = "Indicador de presença de partes e peças de madeira maciça informada no conhecimento (somente carga aérea/rodoviária).<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de presença de partes e peças de madeira maciça informada no conhecimento (somente carga aérea/rodoviária).<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorPecasMadeiraConhecimentoEnum indicadorPecasMadeiraConhecimento = null;


    @XmlType(name = "IndicadorPecasMadeiraRecepcaoEnum")
    @XmlEnum(String.class)
    public enum IndicadorPecasMadeiraRecepcaoEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorPecasMadeiraRecepcaoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorPecasMadeiraRecepcaoEnum fromValue(String v) {
            for (IndicadorPecasMadeiraRecepcaoEnum b : IndicadorPecasMadeiraRecepcaoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorPecasMadeiraRecepcaoEnum");
        }
    }

    @XmlElement(name = "indicadorPecasMadeiraRecepcao")
    @ApiModelProperty(example = "N", value = "Indicador de presença de partes e peças de madeira maciça informada na recepção (somente carga aérea/rodoviária).<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de presença de partes e peças de madeira maciça informada na recepção (somente carga aérea/rodoviária).<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorPecasMadeiraRecepcaoEnum indicadorPecasMadeiraRecepcao = null;

    @XmlElement(name = "mercadoriasManuseioEspecial")
    @ApiModelProperty(value = "Mercadorias com manuseio especial da carga (somente carga aérea/rodoviária)")
    @Valid
    /**
     * Mercadorias com manuseio especial da carga (somente carga aérea/rodoviária)
     **/
    private List<ObjetoPadroCompostoPorDoisAtributosCdigoEDescrio_> mercadoriasManuseioEspecial = null;

    /**
     * Tipo de identificação da carga
     *
     * @return tipoIdentificacaoCarga
     **/
    @JsonProperty("tipoIdentificacaoCarga")
    public String getTipoIdentificacaoCarga() {
        if (tipoIdentificacaoCarga == null) {
            return null;
        }
        return tipoIdentificacaoCarga.value();
    }

    public void setTipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
    }

    public SefazCargaCoverAPI tipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
        return this;
    }

    /**
     * Número de Identificação da Carga.&lt;br&gt;Quando tipo de identificação da carga for CE: &lt;br&gt; - Tamanho: 15 &lt;br&gt; - Formato: NNNNNNNNNNNNNNN&lt;br&gt;Quando tipo de identificação da carga for RUC: &lt;br&gt; - Tamanho mínimo: 1&lt;br&gt; - Tamanho máximo: 32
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

    public SefazCargaCoverAPI identificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
        return this;
    }

    /**
     * Código da unidade de despacho declarada pelo importador no registro/retificação da Duimp&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN&#39;
     *
     * @return uaDeclarada
     **/
    @JsonProperty("uaDeclarada")
    public String getUaDeclarada() {
        return uaDeclarada;
    }

    public void setUaDeclarada(String uaDeclarada) {
        this.uaDeclarada = uaDeclarada;
    }

    public SefazCargaCoverAPI uaDeclarada(String uaDeclarada) {
        this.uaDeclarada = uaDeclarada;
        return this;
    }

    /**
     * Unidade da federação correspondente à unidade de despacho declarada pelo importador no registro/retificação da Duimp&lt;br&gt;Dominio:&lt;br&gt;AC, AL, AP, AM, BA, CE, DF&lt;br&gt;ES, GO, MA, MT, MS, MG, PA&lt;br&gt;PB, PR, PE, PI, RJ, RN, RS&lt;br&gt;RO, RR, SC, SP, SE, TO&lt;br&gt;Tamanho: 2
     *
     * @return ufDeclarada
     **/
    @JsonProperty("ufDeclarada")
    public String getUfDeclarada() {
        return ufDeclarada;
    }

    public void setUfDeclarada(String ufDeclarada) {
        this.ufDeclarada = ufDeclarada;
    }

    public SefazCargaCoverAPI ufDeclarada(String ufDeclarada) {
        this.ufDeclarada = ufDeclarada;
        return this;
    }

    /**
     * Lista de códigos de recinto alfandegado onde a mercadoria foi armazenada para verificação física. &lt;br&gt;Cada elemento é representado da seguinte forma:&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN&#39;
     *
     * @return recintosLocalizacaoCarga
     **/
    @JsonProperty("recintosLocalizacaoCarga")
    public List<String> getRecintosLocalizacaoCarga() {
        return recintosLocalizacaoCarga;
    }

    public void setRecintosLocalizacaoCarga(List<String> recintosLocalizacaoCarga) {
        this.recintosLocalizacaoCarga = recintosLocalizacaoCarga;
    }

    public SefazCargaCoverAPI recintosLocalizacaoCarga(List<String> recintosLocalizacaoCarga) {
        this.recintosLocalizacaoCarga = recintosLocalizacaoCarga;
        return this;
    }

    public SefazCargaCoverAPI addRecintosLocalizacaoCargaItem(String recintosLocalizacaoCargaItem) {
        this.recintosLocalizacaoCarga.add(recintosLocalizacaoCargaItem);
        return this;
    }

    /**
     * Código da unidade de destino final da carga&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN&#39;
     *
     * @return uaDestinoFinal
     **/
    @JsonProperty("uaDestinoFinal")
    public String getUaDestinoFinal() {
        return uaDestinoFinal;
    }

    public void setUaDestinoFinal(String uaDestinoFinal) {
        this.uaDestinoFinal = uaDestinoFinal;
    }

    public SefazCargaCoverAPI uaDestinoFinal(String uaDestinoFinal) {
        this.uaDestinoFinal = uaDestinoFinal;
        return this;
    }

    /**
     * Unidade da Receita Federal que jurisdiciona o local de entrada da mercadoria no País&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN&#39;
     *
     * @return uaEntradaCarga
     **/
    @JsonProperty("uaEntradaCarga")
    public String getUaEntradaCarga() {
        return uaEntradaCarga;
    }

    public void setUaEntradaCarga(String uaEntradaCarga) {
        this.uaEntradaCarga = uaEntradaCarga;
    }

    public SefazCargaCoverAPI uaEntradaCarga(String uaEntradaCarga) {
        this.uaEntradaCarga = uaEntradaCarga;
        return this;
    }

    /**
     * Unidade da federação de entrada da carga&lt;br&gt;Dominio:&lt;br&gt;AC, AL, AP, AM, BA, CE, DF&lt;br&gt;ES, GO, MA, MT, MS, MG, PA&lt;br&gt;PB, PR, PE, PI, RJ, RN, RS&lt;br&gt;RO, RR, SC, SP, SE, TO&lt;br&gt;Tamanho: 2
     *
     * @return ufEntradaCarga
     **/
    @JsonProperty("ufEntradaCarga")
    public String getUfEntradaCarga() {
        return ufEntradaCarga;
    }

    public void setUfEntradaCarga(String ufEntradaCarga) {
        this.ufEntradaCarga = ufEntradaCarga;
    }

    public SefazCargaCoverAPI ufEntradaCarga(String ufEntradaCarga) {
        this.ufEntradaCarga = ufEntradaCarga;
        return this;
    }

    /**
     * Via utilizada no transporte internacional da carga
     *
     * @return viaTransporte
     **/
    @JsonProperty("viaTransporte")
    public String getViaTransporte() {
        if (viaTransporte == null) {
            return null;
        }
        return viaTransporte.value();
    }

    public void setViaTransporte(ViaTransporteEnum viaTransporte) {
        this.viaTransporte = viaTransporte;
    }

    public SefazCargaCoverAPI viaTransporte(ViaTransporteEnum viaTransporte) {
        this.viaTransporte = viaTransporte;
        return this;
    }

    /**
     * Data de Chegada da Carga na URF de Localização da Carga.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;
     *
     * @return dataChegada
     **/
    @JsonProperty("dataChegada")
    public String getDataChegada() {
        return dataChegada;
    }

    public void setDataChegada(String dataChegada) {
        this.dataChegada = dataChegada;
    }

    public SefazCargaCoverAPI dataChegada(String dataChegada) {
        this.dataChegada = dataChegada;
        return this;
    }

    /**
     * Get paisProcedencia
     *
     * @return paisProcedencia
     **/
    @JsonProperty("paisProcedencia")
    public PasDoExportadorEstrangeiroObjetoCompostoPelosAtributosCdigoEDescrio getPaisProcedencia() {
        return paisProcedencia;
    }

    public void setPaisProcedencia(PasDoExportadorEstrangeiroObjetoCompostoPelosAtributosCdigoEDescrio paisProcedencia) {
        this.paisProcedencia = paisProcedencia;
    }

    public SefazCargaCoverAPI paisProcedencia(PasDoExportadorEstrangeiroObjetoCompostoPelosAtributosCdigoEDescrio paisProcedencia) {
        this.paisProcedencia = paisProcedencia;
        return this;
    }

    /**
     * Peso líquido em quilogramas correspondente ao quantitativo total das mercadorias do item.&lt;br&gt;Tamanho: 16,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return pesoLiquido
     **/
    @JsonProperty("pesoLiquido")
    public BigDecimal getPesoLiquido() {
        return pesoLiquido;
    }

    public void setPesoLiquido(BigDecimal pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
    }

    public SefazCargaCoverAPI pesoLiquido(BigDecimal pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
        return this;
    }

    /**
     * Código da moeda do Valor total do Frete. No caso de Duimp com múltiplos conhecimentos, o atributo corresponde à moeda da carga principal.&lt;br&gt; Domínio: Tabela de Moedas do TABX.&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;NNN&#39;
     *
     * @return moedaFreteTotal
     **/
    @JsonProperty("moedaFreteTotal")
    public Integer getMoedaFreteTotal() {
        return moedaFreteTotal;
    }

    public void setMoedaFreteTotal(Integer moedaFreteTotal) {
        this.moedaFreteTotal = moedaFreteTotal;
    }

    public SefazCargaCoverAPI moedaFreteTotal(Integer moedaFreteTotal) {
        this.moedaFreteTotal = moedaFreteTotal;
        return this;
    }

    /**
     * Valor total do frete na moeda utilizada.&lt;br&gt;Somatório do valor dos componentes do frete (Prepaid e Collect) na moeda utilizada, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \&quot;capatazia no destino\&quot;, quando se aplicar (carga CE Mercante).&lt;br&gt;No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.&lt;br&gt;Observação:&lt;br&gt;Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     *
     * @return valorFreteTotalMoedaUtilizada
     **/
    @JsonProperty("valorFreteTotalMoedaUtilizada")
    public BigDecimal getValorFreteTotalMoedaUtilizada() {
        return valorFreteTotalMoedaUtilizada;
    }

    public void setValorFreteTotalMoedaUtilizada(BigDecimal valorFreteTotalMoedaUtilizada) {
        this.valorFreteTotalMoedaUtilizada = valorFreteTotalMoedaUtilizada;
    }

    public SefazCargaCoverAPI valorFreteTotalMoedaUtilizada(BigDecimal valorFreteTotalMoedaUtilizada) {
        this.valorFreteTotalMoedaUtilizada = valorFreteTotalMoedaUtilizada;
        return this;
    }

    /**
     * Valor total do frete em R$ (Reais). &lt;br&gt;Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Real, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \&quot;capatazia no destino\&quot;, quando se aplicar (carga CE Mercante).&lt;br&gt;No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Real.  &lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.&lt;br&gt;Observação:&lt;br&gt;Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     *
     * @return valorFreteTotalEmReal
     **/
    @JsonProperty("valorFreteTotalEmReal")
    public BigDecimal getValorFreteTotalEmReal() {
        return valorFreteTotalEmReal;
    }

    public void setValorFreteTotalEmReal(BigDecimal valorFreteTotalEmReal) {
        this.valorFreteTotalEmReal = valorFreteTotalEmReal;
    }

    public SefazCargaCoverAPI valorFreteTotalEmReal(BigDecimal valorFreteTotalEmReal) {
        this.valorFreteTotalEmReal = valorFreteTotalEmReal;
        return this;
    }

    /**
     * Valor total do frete em Dólares.&lt;br&gt;Somatório do valor dos componentes do frete (Prepaid e Collect), convertido para Dólar, considerando a taxa de câmbio adequada, excluindo o valor do componente do frete \&quot;capatazia no destino\&quot;, quando se aplicar (carga CE Mercante).&lt;br&gt;No caso de Duimp com múltiplos conhecimentos: somatório do valor do frete da carga principal com o valor do frete das cargas referenciadas, convertidos em Dólar.  &lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.&lt;br&gt;Observação:&lt;br&gt;Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte
     *
     * @return valorFreteTotalDolar
     **/
    @JsonProperty("valorFreteTotalDolar")
    public BigDecimal getValorFreteTotalDolar() {
        return valorFreteTotalDolar;
    }

    public void setValorFreteTotalDolar(BigDecimal valorFreteTotalDolar) {
        this.valorFreteTotalDolar = valorFreteTotalDolar;
    }

    public SefazCargaCoverAPI valorFreteTotalDolar(BigDecimal valorFreteTotalDolar) {
        this.valorFreteTotalDolar = valorFreteTotalDolar;
        return this;
    }

    /**
     * Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em R$ (Reais)&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.&lt;br&gt;Observação:&lt;br&gt;Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte&lt;br&gt;Valor indisponível quando for uma carga do tipo &#39;ROVIARIA&#39; devido a ausência dos componentes do frete
     *
     * @return valorFreteTotalDestinoEmReal
     **/
    @JsonProperty("valorFreteTotalDestinoEmReal")
    public BigDecimal getValorFreteTotalDestinoEmReal() {
        return valorFreteTotalDestinoEmReal;
    }

    public void setValorFreteTotalDestinoEmReal(BigDecimal valorFreteTotalDestinoEmReal) {
        this.valorFreteTotalDestinoEmReal = valorFreteTotalDestinoEmReal;
    }

    public SefazCargaCoverAPI valorFreteTotalDestinoEmReal(BigDecimal valorFreteTotalDestinoEmReal) {
        this.valorFreteTotalDestinoEmReal = valorFreteTotalDestinoEmReal;
        return this;
    }

    /**
     * Valor total do frete não utilizado no cálculo do valor aduaneiro da Duimp, em Dólares&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.&lt;br&gt;Observação:&lt;br&gt;Para as Duimp registradas a partir de 08/06/2022, o valor do frete utilizado no cálculo do valor aduaneiro não inclui os gastos relativos à carga, à descarga e ao manuseio incorridos no território nacional e destacados do custo de transporte&lt;br&gt;Valor indisponível quando for uma carga do tipo &#39;ROVIARIA&#39; devido a ausência dos componentes do frete
     *
     * @return valorFreteTotalDestinoDolar
     **/
    @JsonProperty("valorFreteTotalDestinoDolar")
    public BigDecimal getValorFreteTotalDestinoDolar() {
        return valorFreteTotalDestinoDolar;
    }

    public void setValorFreteTotalDestinoDolar(BigDecimal valorFreteTotalDestinoDolar) {
        this.valorFreteTotalDestinoDolar = valorFreteTotalDestinoDolar;
    }

    public SefazCargaCoverAPI valorFreteTotalDestinoDolar(BigDecimal valorFreteTotalDestinoDolar) {
        this.valorFreteTotalDestinoDolar = valorFreteTotalDestinoDolar;
        return this;
    }

    /**
     * Código da moeda negociada do seguro&lt;br&gt; Domínio: Tabela de Moedas do Siscomex.&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;NNN&#39;
     *
     * @return moedaSeguro
     **/
    @JsonProperty("moedaSeguro")
    public Integer getMoedaSeguro() {
        return moedaSeguro;
    }

    public void setMoedaSeguro(Integer moedaSeguro) {
        this.moedaSeguro = moedaSeguro;
    }

    public SefazCargaCoverAPI moedaSeguro(Integer moedaSeguro) {
        this.moedaSeguro = moedaSeguro;
        return this;
    }

    /**
     * Valor do seguro na moeda negociada&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorSeguroMoedaUtilizada
     **/
    @JsonProperty("valorSeguroMoedaUtilizada")
    public BigDecimal getValorSeguroMoedaUtilizada() {
        return valorSeguroMoedaUtilizada;
    }

    public void setValorSeguroMoedaUtilizada(BigDecimal valorSeguroMoedaUtilizada) {
        this.valorSeguroMoedaUtilizada = valorSeguroMoedaUtilizada;
    }

    public SefazCargaCoverAPI valorSeguroMoedaUtilizada(BigDecimal valorSeguroMoedaUtilizada) {
        this.valorSeguroMoedaUtilizada = valorSeguroMoedaUtilizada;
        return this;
    }

    /**
     * Valor do seguro em R$ (Reais)&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorSeguroEmReal
     **/
    @JsonProperty("valorSeguroEmReal")
    public BigDecimal getValorSeguroEmReal() {
        return valorSeguroEmReal;
    }

    public void setValorSeguroEmReal(BigDecimal valorSeguroEmReal) {
        this.valorSeguroEmReal = valorSeguroEmReal;
    }

    public SefazCargaCoverAPI valorSeguroEmReal(BigDecimal valorSeguroEmReal) {
        this.valorSeguroEmReal = valorSeguroEmReal;
        return this;
    }

    /**
     * Valor do seguro em Dólares&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorSeguroDolar
     **/
    @JsonProperty("valorSeguroDolar")
    public BigDecimal getValorSeguroDolar() {
        return valorSeguroDolar;
    }

    public void setValorSeguroDolar(BigDecimal valorSeguroDolar) {
        this.valorSeguroDolar = valorSeguroDolar;
    }

    public SefazCargaCoverAPI valorSeguroDolar(BigDecimal valorSeguroDolar) {
        this.valorSeguroDolar = valorSeguroDolar;
        return this;
    }

    /**
     * Get dadosCargaAquaviaria
     *
     * @return dadosCargaAquaviaria
     **/
    @JsonProperty("dadosCargaAquaviaria")
    public DadosExclusivosDeUmaCargaAquaviriaNoSiscomexCarga getDadosCargaAquaviaria() {
        return dadosCargaAquaviaria;
    }

    public void setDadosCargaAquaviaria(DadosExclusivosDeUmaCargaAquaviriaNoSiscomexCarga dadosCargaAquaviaria) {
        this.dadosCargaAquaviaria = dadosCargaAquaviaria;
    }

    public SefazCargaCoverAPI dadosCargaAquaviaria(DadosExclusivosDeUmaCargaAquaviriaNoSiscomexCarga dadosCargaAquaviaria) {
        this.dadosCargaAquaviaria = dadosCargaAquaviaria;
        return this;
    }

    /**
     * Get dadosCargaAerea
     *
     * @return dadosCargaAerea
     **/
    @JsonProperty("dadosCargaAerea")
    public DadosEspecficosDeUmaCargaAreaNoCCTImportao getDadosCargaAerea() {
        return dadosCargaAerea;
    }

    public void setDadosCargaAerea(DadosEspecficosDeUmaCargaAreaNoCCTImportao dadosCargaAerea) {
        this.dadosCargaAerea = dadosCargaAerea;
    }

    public SefazCargaCoverAPI dadosCargaAerea(DadosEspecficosDeUmaCargaAreaNoCCTImportao dadosCargaAerea) {
        this.dadosCargaAerea = dadosCargaAerea;
        return this;
    }

    /**
     * Get dadosCargaRodoviaria
     *
     * @return dadosCargaRodoviaria
     **/
    @JsonProperty("dadosCargaRodoviaria")
    public DadosEspecficosDeUmaCargaRodoviriaNoCCTImportao getDadosCargaRodoviaria() {
        return dadosCargaRodoviaria;
    }

    public void setDadosCargaRodoviaria(DadosEspecficosDeUmaCargaRodoviriaNoCCTImportao dadosCargaRodoviaria) {
        this.dadosCargaRodoviaria = dadosCargaRodoviaria;
    }

    public SefazCargaCoverAPI dadosCargaRodoviaria(DadosEspecficosDeUmaCargaRodoviriaNoCCTImportao dadosCargaRodoviaria) {
        this.dadosCargaRodoviaria = dadosCargaRodoviaria;
        return this;
    }

    /**
     * Código da moeda do Valor do Frete da carga principal.&lt;br&gt; Domínio: Tabela de Moedas do TABX.&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;NNN&#39;
     *
     * @return moedaFreteCarga
     **/
    @JsonProperty("moedaFreteCarga")
    public Integer getMoedaFreteCarga() {
        return moedaFreteCarga;
    }

    public void setMoedaFreteCarga(Integer moedaFreteCarga) {
        this.moedaFreteCarga = moedaFreteCarga;
    }

    public SefazCargaCoverAPI moedaFreteCarga(Integer moedaFreteCarga) {
        this.moedaFreteCarga = moedaFreteCarga;
        return this;
    }

    /**
     * Valor total do frete da carga principal na moeda utilizada.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorFreteCargaMoedaUtilizada
     **/
    @JsonProperty("valorFreteCargaMoedaUtilizada")
    public BigDecimal getValorFreteCargaMoedaUtilizada() {
        return valorFreteCargaMoedaUtilizada;
    }

    public void setValorFreteCargaMoedaUtilizada(BigDecimal valorFreteCargaMoedaUtilizada) {
        this.valorFreteCargaMoedaUtilizada = valorFreteCargaMoedaUtilizada;
    }

    public SefazCargaCoverAPI valorFreteCargaMoedaUtilizada(BigDecimal valorFreteCargaMoedaUtilizada) {
        this.valorFreteCargaMoedaUtilizada = valorFreteCargaMoedaUtilizada;
        return this;
    }

    /**
     * Valor total do frete da carga principal em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorFreteCargaEmReal
     **/
    @JsonProperty("valorFreteCargaEmReal")
    public BigDecimal getValorFreteCargaEmReal() {
        return valorFreteCargaEmReal;
    }

    public void setValorFreteCargaEmReal(BigDecimal valorFreteCargaEmReal) {
        this.valorFreteCargaEmReal = valorFreteCargaEmReal;
    }

    public SefazCargaCoverAPI valorFreteCargaEmReal(BigDecimal valorFreteCargaEmReal) {
        this.valorFreteCargaEmReal = valorFreteCargaEmReal;
        return this;
    }

    /**
     * Get indicadores
     *
     * @return indicadores
     **/
    @JsonProperty("indicadores")
    @NotNull
    public DadosDaDuimpRelacionadosAosIndicadoresDaCarga getIndicadores() {
        return indicadores;
    }

    public void setIndicadores(DadosDaDuimpRelacionadosAosIndicadoresDaCarga indicadores) {
        this.indicadores = indicadores;
    }

    public SefazCargaCoverAPI indicadores(DadosDaDuimpRelacionadosAosIndicadoresDaCarga indicadores) {
        this.indicadores = indicadores;
        return this;
    }

    /**
     * Get multiplosConhecimentosCarga
     *
     * @return multiplosConhecimentosCarga
     **/
    @JsonProperty("multiplosConhecimentosCarga")
    public DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ getMultiplosConhecimentosCarga() {
        return multiplosConhecimentosCarga;
    }

    public void setMultiplosConhecimentosCarga(DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ multiplosConhecimentosCarga) {
        this.multiplosConhecimentosCarga = multiplosConhecimentosCarga;
    }

    public SefazCargaCoverAPI multiplosConhecimentosCarga(DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ multiplosConhecimentosCarga) {
        this.multiplosConhecimentosCarga = multiplosConhecimentosCarga;
        return this;
    }

    /**
     * Código do recinto onde será feita a entrega, quando se tratar de uma declaração onde a necessidade de entrega pelo número da declaração foi indicada ou pelo motivo de situação especial de despacho ou pelo fundamento legal utilizado.&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN
     *
     * @return recintoEntrega
     **/
    @JsonProperty("recintoEntrega")
    public String getRecintoEntrega() {
        return recintoEntrega;
    }

    public void setRecintoEntrega(String recintoEntrega) {
        this.recintoEntrega = recintoEntrega;
    }

    public SefazCargaCoverAPI recintoEntrega(String recintoEntrega) {
        this.recintoEntrega = recintoEntrega;
        return this;
    }

    /**
     * Motivação da necessidade de utilização do recinto para entrega de Duimp: motivo da situação especial de despacho ou fundamento legal utilizado.&lt;br&gt;Domínio: &lt;br&gt;ORIGEM_IN_ENTREGA_FUNDAMENTO - Entrega da Duimp determinada pelo Fundamento Legal,&lt;br&gt;ORIGEM_IN_ENTREGA_MOTIVO - Entrega da Duimp determinada pelo Motivo da Situação Especial de Despacho
     *
     * @return tipoRecintoEntrega
     **/
    @JsonProperty("tipoRecintoEntrega")
    public String getTipoRecintoEntrega() {
        if (tipoRecintoEntrega == null) {
            return null;
        }
        return tipoRecintoEntrega.value();
    }

    public void setTipoRecintoEntrega(TipoRecintoEntregaEnum tipoRecintoEntrega) {
        this.tipoRecintoEntrega = tipoRecintoEntrega;
    }

    public SefazCargaCoverAPI tipoRecintoEntrega(TipoRecintoEntregaEnum tipoRecintoEntrega) {
        this.tipoRecintoEntrega = tipoRecintoEntrega;
        return this;
    }

    /**
     * Get utilizacaoProcesso
     *
     * @return utilizacaoProcesso
     **/
    @JsonProperty("utilizacaoProcesso")
    public UtilizaoDeProcessoNaCarga getUtilizacaoProcesso() {
        return utilizacaoProcesso;
    }

    public void setUtilizacaoProcesso(UtilizaoDeProcessoNaCarga utilizacaoProcesso) {
        this.utilizacaoProcesso = utilizacaoProcesso;
    }

    public SefazCargaCoverAPI utilizacaoProcesso(UtilizaoDeProcessoNaCarga utilizacaoProcesso) {
        this.utilizacaoProcesso = utilizacaoProcesso;
        return this;
    }

    /**
     * Embalagens dos itens da carga (somente carga aquaviária)
     *
     * @return embalagens
     **/
    @JsonProperty("embalagens")
    public List<SefazEmbalagemCoverAPI> getEmbalagens() {
        return embalagens;
    }

    public void setEmbalagens(List<SefazEmbalagemCoverAPI> embalagens) {
        this.embalagens = embalagens;
    }

    public SefazCargaCoverAPI embalagens(List<SefazEmbalagemCoverAPI> embalagens) {
        this.embalagens = embalagens;
        return this;
    }

    public SefazCargaCoverAPI addEmbalagensItem(SefazEmbalagemCoverAPI embalagensItem) {
        this.embalagens.add(embalagensItem);
        return this;
    }

    /**
     * Indicador de presença de partes e peças de madeira maciça informada no conhecimento (somente carga aérea/rodoviária).&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorPecasMadeiraConhecimento
     **/
    @JsonProperty("indicadorPecasMadeiraConhecimento")
    public String getIndicadorPecasMadeiraConhecimento() {
        if (indicadorPecasMadeiraConhecimento == null) {
            return null;
        }
        return indicadorPecasMadeiraConhecimento.value();
    }

    public void setIndicadorPecasMadeiraConhecimento(IndicadorPecasMadeiraConhecimentoEnum indicadorPecasMadeiraConhecimento) {
        this.indicadorPecasMadeiraConhecimento = indicadorPecasMadeiraConhecimento;
    }

    public SefazCargaCoverAPI indicadorPecasMadeiraConhecimento(IndicadorPecasMadeiraConhecimentoEnum indicadorPecasMadeiraConhecimento) {
        this.indicadorPecasMadeiraConhecimento = indicadorPecasMadeiraConhecimento;
        return this;
    }

    /**
     * Indicador de presença de partes e peças de madeira maciça informada na recepção (somente carga aérea/rodoviária).&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorPecasMadeiraRecepcao
     **/
    @JsonProperty("indicadorPecasMadeiraRecepcao")
    public String getIndicadorPecasMadeiraRecepcao() {
        if (indicadorPecasMadeiraRecepcao == null) {
            return null;
        }
        return indicadorPecasMadeiraRecepcao.value();
    }

    public void setIndicadorPecasMadeiraRecepcao(IndicadorPecasMadeiraRecepcaoEnum indicadorPecasMadeiraRecepcao) {
        this.indicadorPecasMadeiraRecepcao = indicadorPecasMadeiraRecepcao;
    }

    public SefazCargaCoverAPI indicadorPecasMadeiraRecepcao(IndicadorPecasMadeiraRecepcaoEnum indicadorPecasMadeiraRecepcao) {
        this.indicadorPecasMadeiraRecepcao = indicadorPecasMadeiraRecepcao;
        return this;
    }

    /**
     * Mercadorias com manuseio especial da carga (somente carga aérea/rodoviária)
     *
     * @return mercadoriasManuseioEspecial
     **/
    @JsonProperty("mercadoriasManuseioEspecial")
    public List<ObjetoPadroCompostoPorDoisAtributosCdigoEDescrio_> getMercadoriasManuseioEspecial() {
        return mercadoriasManuseioEspecial;
    }

    public void setMercadoriasManuseioEspecial(List<ObjetoPadroCompostoPorDoisAtributosCdigoEDescrio_> mercadoriasManuseioEspecial) {
        this.mercadoriasManuseioEspecial = mercadoriasManuseioEspecial;
    }

    public SefazCargaCoverAPI mercadoriasManuseioEspecial(List<ObjetoPadroCompostoPorDoisAtributosCdigoEDescrio_> mercadoriasManuseioEspecial) {
        this.mercadoriasManuseioEspecial = mercadoriasManuseioEspecial;
        return this;
    }

    public SefazCargaCoverAPI addMercadoriasManuseioEspecialItem(ObjetoPadroCompostoPorDoisAtributosCdigoEDescrio_ mercadoriasManuseioEspecialItem) {
        this.mercadoriasManuseioEspecial.add(mercadoriasManuseioEspecialItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazCargaCoverAPI {\n" +
                "    tipoIdentificacaoCarga: " + toIndentedString(tipoIdentificacaoCarga) + "\n" +
                "    identificacaoCarga: " + toIndentedString(identificacaoCarga) + "\n" +
                "    uaDeclarada: " + toIndentedString(uaDeclarada) + "\n" +
                "    ufDeclarada: " + toIndentedString(ufDeclarada) + "\n" +
                "    recintosLocalizacaoCarga: " + toIndentedString(recintosLocalizacaoCarga) + "\n" +
                "    uaDestinoFinal: " + toIndentedString(uaDestinoFinal) + "\n" +
                "    uaEntradaCarga: " + toIndentedString(uaEntradaCarga) + "\n" +
                "    ufEntradaCarga: " + toIndentedString(ufEntradaCarga) + "\n" +
                "    viaTransporte: " + toIndentedString(viaTransporte) + "\n" +
                "    dataChegada: " + toIndentedString(dataChegada) + "\n" +
                "    paisProcedencia: " + toIndentedString(paisProcedencia) + "\n" +
                "    pesoLiquido: " + toIndentedString(pesoLiquido) + "\n" +
                "    moedaFreteTotal: " + toIndentedString(moedaFreteTotal) + "\n" +
                "    valorFreteTotalMoedaUtilizada: " + toIndentedString(valorFreteTotalMoedaUtilizada) + "\n" +
                "    valorFreteTotalEmReal: " + toIndentedString(valorFreteTotalEmReal) + "\n" +
                "    valorFreteTotalDolar: " + toIndentedString(valorFreteTotalDolar) + "\n" +
                "    valorFreteTotalDestinoEmReal: " + toIndentedString(valorFreteTotalDestinoEmReal) + "\n" +
                "    valorFreteTotalDestinoDolar: " + toIndentedString(valorFreteTotalDestinoDolar) + "\n" +
                "    moedaSeguro: " + toIndentedString(moedaSeguro) + "\n" +
                "    valorSeguroMoedaUtilizada: " + toIndentedString(valorSeguroMoedaUtilizada) + "\n" +
                "    valorSeguroEmReal: " + toIndentedString(valorSeguroEmReal) + "\n" +
                "    valorSeguroDolar: " + toIndentedString(valorSeguroDolar) + "\n" +
                "    dadosCargaAquaviaria: " + toIndentedString(dadosCargaAquaviaria) + "\n" +
                "    dadosCargaAerea: " + toIndentedString(dadosCargaAerea) + "\n" +
                "    dadosCargaRodoviaria: " + toIndentedString(dadosCargaRodoviaria) + "\n" +
                "    moedaFreteCarga: " + toIndentedString(moedaFreteCarga) + "\n" +
                "    valorFreteCargaMoedaUtilizada: " + toIndentedString(valorFreteCargaMoedaUtilizada) + "\n" +
                "    valorFreteCargaEmReal: " + toIndentedString(valorFreteCargaEmReal) + "\n" +
                "    indicadores: " + toIndentedString(indicadores) + "\n" +
                "    multiplosConhecimentosCarga: " + toIndentedString(multiplosConhecimentosCarga) + "\n" +
                "    recintoEntrega: " + toIndentedString(recintoEntrega) + "\n" +
                "    tipoRecintoEntrega: " + toIndentedString(tipoRecintoEntrega) + "\n" +
                "    utilizacaoProcesso: " + toIndentedString(utilizacaoProcesso) + "\n" +
                "    embalagens: " + toIndentedString(embalagens) + "\n" +
                "    indicadorPecasMadeiraConhecimento: " + toIndentedString(indicadorPecasMadeiraConhecimento) + "\n" +
                "    indicadorPecasMadeiraRecepcao: " + toIndentedString(indicadorPecasMadeiraRecepcao) + "\n" +
                "    mercadoriasManuseioEspecial: " + toIndentedString(mercadoriasManuseioEspecial) + "\n" +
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
