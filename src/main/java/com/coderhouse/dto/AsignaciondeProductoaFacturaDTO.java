package com.coderhouse.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AsignacionDeProductosAFacturaDTO {
    private Long facturaId;
    private List<Long> productoIds;
}
