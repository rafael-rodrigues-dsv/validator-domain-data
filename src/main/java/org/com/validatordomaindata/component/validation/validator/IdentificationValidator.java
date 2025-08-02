package org.com.validatordomaindata.component.validation.validator;

import org.com.validatordomaindata.component.validation.Validator;
import org.com.validatordomaindata.component.validation.ValidatorProvider;
import org.com.validatordomaindata.model.Identification;

public class IdentificationValidator implements ValidatorProvider<Identification> {
    @Override
    public Validator<Identification> getValidator() {
        return Validator.forClass(Identification.class)
                .field(Identification::getType)
                    .notEmpty()
                    .withMessage("Identification type is required")
                    .done()
                .field(Identification::getNumber)
                    .notEmpty()
                    .withMessage("Identification number is required")
                    .done()
                .build();
    }
}
