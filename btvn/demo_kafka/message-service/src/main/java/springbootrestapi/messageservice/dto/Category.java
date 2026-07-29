package springbootrestapi.messageservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Category implements Serializable {
    private String cateId;
    private String cateName;
    private boolean enabled;
}
