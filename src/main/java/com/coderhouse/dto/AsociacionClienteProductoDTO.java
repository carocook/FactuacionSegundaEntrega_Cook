package com.coderhouse.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AsociacionClienteProductoDTO {
    private Long clienteId;
    private List<Long> productoIds;
}
