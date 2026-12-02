package com.nova.common.result;

import java.io.Serial;
import java.io.Serializable;

/**
 * Data Transfer object, including Command, Query and Result,
 *
 * Command and Query is CQRS concept.
 *
 * @author Allen He 2020.11.13
 *
 */
public abstract class DTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
