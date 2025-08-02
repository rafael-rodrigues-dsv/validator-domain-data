package org.com.validatordomaindata.component.validation.validator;

import org.com.validatordomaindata.component.validation.Validator;
import org.com.validatordomaindata.component.validation.ValidatorProvider;
import org.com.validatordomaindata.model.Address;

public class AddressValidator implements ValidatorProvider<Address> {
    @Override
    public Validator<Address> getValidator() {
        return Validator.forClass(Address.class)
                .field(Address::getStreet)
                    .notEmpty()
                    .withMessage("Street is required")
                    .done()
                .field(Address::getCity)
                    .notEmpty()
                    .withMessage("City is required")
                    .done()
                .build();
    }
}
