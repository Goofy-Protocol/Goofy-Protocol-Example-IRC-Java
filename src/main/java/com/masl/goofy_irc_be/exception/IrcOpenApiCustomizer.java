package com.masl.goofy_irc_be.exception;

import com.masl.goofy_protocol_commons.exception.base.swagger.BaseOpenApiCustomizer;
import org.springframework.stereotype.Component;

// This makes the Swagger automatically document all possibly thrown (checked) Exceptions and documents them
@Component
public class IrcOpenApiCustomizer extends BaseOpenApiCustomizer {

}
