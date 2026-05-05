package com.re.voucher.validation;

import com.re.voucher.dto.RegisterDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {

        // Nếu object null → bỏ qua (để @NotNull xử lý nếu cần)
        if (dto == null) {
            return true;
        }

        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();

        // Tránh NullPointerException
        if (password == null || confirm == null) {
            return false;
        }

        boolean match = password.equals(confirm);

        if (!match) {
            // Gắn lỗi vào field confirmPassword (best practice)
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    context.getDefaultConstraintMessageTemplate()
            ).addPropertyNode("confirmPassword").addConstraintViolation();
        }

        return match;
    }
}