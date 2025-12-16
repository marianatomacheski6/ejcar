package com.oficina.ejcar.dto;

import java.math.BigDecimal;

import com.oficina.ejcar.modelo.Orcamento;
import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.Veiculo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;


public class OrcamentoDto {

    private Long id;

    // @NotNull(message = "O valor da mão de obra é obrigatório")
    // @DecimalMin(value = "0.0", inclusive = false, message = "O valor deve ser maior que zero")
    // @Digits(integer = 6, fraction = 2)
    private BigDecimal maoDeObra;

    private String chassi; 
    
    // @NotNull(message = "Os dados do veículo são obrigatórios")
    private ProdutoDto produtoDto;

    // @NotBlank(message = "O código do orçamento é obrigatório")
    // @Pattern(
    // regexp = "^[A-Za-z0-9\s-]{10,20}$",
    // message = "O código do orçamento deve conter entre 10 e 20 caracteres, podendo ter letras, números, espaços e traços"
    // )
    private String codigoOrcamento;

    private ServicoDto servicoDto;

    // @NotNull(message = "O ID do usuário é obrigatório")
    // @Positive(message = "O ID do usuário deve ser positivo")
    private Long idUsuario;

    // @NotNull(message = "Os dados do veículo são obrigatórios")
    private VeiculoDto veiculoDto;
    
    
    
    @Deprecated
    public OrcamentoDto() {
    }
    
    



    public OrcamentoDto(BigDecimal maoDeObra, String chassi, ProdutoDto produtoDto, String codigoOrcamento,
            ServicoDto servicoDto, Long idUsuario, VeiculoDto veiculoDto) {
        this.maoDeObra = maoDeObra;
        this.chassi = chassi;
        this.produtoDto = produtoDto;
        this.codigoOrcamento = codigoOrcamento;
        this.servicoDto = servicoDto;
        this.idUsuario = idUsuario;
        this.veiculoDto = veiculoDto;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMaoDeObra() {
        return maoDeObra;
    }

    public void setMaoDeObra(BigDecimal maoDeObra) {
        this.maoDeObra = maoDeObra;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public ProdutoDto getProdutoDto() {
        return produtoDto;
    }

    public void setProdutoDto(ProdutoDto produtoDto) {
        this.produtoDto = produtoDto;
    }

    public String getCodigoOrcamento() {
        return codigoOrcamento;
    }

    public void setCodigoOrcamento(String codigoOrcamento) {
        this.codigoOrcamento = codigoOrcamento;
    }

    public ServicoDto getServicoDto() {
        return servicoDto;
    }

    public void setServicoDto(ServicoDto servicoDto) {
        this.servicoDto = servicoDto;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public VeiculoDto getVeiculoDto() {
        return veiculoDto;
    }

    public void setVeiculoDto(VeiculoDto veiculoDto) {
        this.veiculoDto = veiculoDto;
    }

    public Orcamento novoOrcamento(){
        return new Orcamento(maoDeObra, codigoOrcamento, chassi, null, null, null);
    }

    @Override
    public String toString() {
        return "OrcamentoDto [id=" + id + ", maoDeObra=" + maoDeObra + ", chassi=" + chassi + ", produtoDto="
                + produtoDto + ", codigoOrcamento=" + codigoOrcamento + ", servicoDto=" + servicoDto + ", idUsuario="
                + idUsuario + ", veiculoDto=" + veiculoDto + "]";
    }
}
