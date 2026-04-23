package com.hng.internship.profile_intelligence.model.helper;

import com.fasterxml.uuid.Generators;
import org.hibernate.engine.spi.SessionImplementor;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.enhanced.SequenceStyleGenerator;

import java.util.UUID;

public class UUIDV7Generator extends SequenceStyleGenerator {

    @Override
    public Object generate(SharedSessionContractImplementor implementor, Object object){

        UUID uuid = Generators.timeBasedEpochGenerator().generate();
        return uuid;
    }
}
