package com.masl.goofy_irc_be.service;

import com.masl.goofy_irc_be.test_data.test_dev_prod.TestDataKeypair;
import com.masl.goofy_protocol_commons.service.BaseFidsReqService;
import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import jakarta.validation.Validator;
import org.springframework.stereotype.Component;

@Component
public class FidsReqService extends BaseFidsReqService {
    public FidsReqService(TestDataKeypair keypair, HandleCrypto handleCrypto, Validator validator) {
        super(keypair.getServerKeypair(), handleCrypto, validator);
    }
}
