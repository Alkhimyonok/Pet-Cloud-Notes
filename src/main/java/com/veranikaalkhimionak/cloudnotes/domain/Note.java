package com.veranikaalkhimionak.cloudnotes.domain;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class Note {
    private Integer id;
    private Integer userId;
    private String nodeText;
}
