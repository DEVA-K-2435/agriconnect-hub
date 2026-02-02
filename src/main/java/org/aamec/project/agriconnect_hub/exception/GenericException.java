package org.aamec.project.agriconnect_hub.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class GenericException extends Exception {

    private Map<String, String> exceptionMessages;

}
