package com.adapty.internal.utils;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/utils/CustomAttributeValidator;", "", "<init>", "()V", "", "message", "", "throwWrongParamError", "(Ljava/lang/String;)Ljava/lang/Void;", "", "attrs", "LTi2;", "validate", "(Ljava/util/Map;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CustomAttributeValidator {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_ATTRS_COUNT = 30;

    @Deprecated
    public static final int MAX_KEY_LENGTH = 30;

    @Deprecated
    public static final int MAX_VALUE_LENGTH = 50;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/utils/CustomAttributeValidator$Companion;", "", "()V", "MAX_ATTRS_COUNT", "", "MAX_KEY_LENGTH", "MAX_VALUE_LENGTH", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Void throwWrongParamError(String message) {
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, message, logger.getLogExecutor());
        }
        throw new AdaptyError(null, message, AdaptyErrorCode.WRONG_PARAMETER, 1, null);
    }

    public final void validate(Map<String, ? extends Object> attrs) {
        int length;
        AbstractC10379bz0.m10865q(attrs, "attrs");
        int i = 0;
        for (Map.Entry<String, ? extends Object> entry : attrs.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                i++;
            }
            if (i > 30) {
                throwWrongParamError("There must be no more than 30 attributes");
                throw new KotlinNothingValueException();
            }
            int length2 = AbstractC13814x12.m35628n1(key).toString().length();
            if (1 > length2 || length2 >= 31) {
                throwWrongParamError("The key must not be empty and be no more than 30 characters");
                throw new KotlinNothingValueException();
            }
            if ((value instanceof String) && (1 > (length = AbstractC13814x12.m35628n1((String) value).toString().length()) || length >= 51)) {
                throwWrongParamError("The value must not be empty and be no more than 50 characters");
                throw new KotlinNothingValueException();
            }
            Pattern compile = Pattern.compile("[\\dA-Za-z_.-]+");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            AbstractC10379bz0.m10865q(key, "input");
            if (!compile.matcher(key).matches()) {
                throwWrongParamError("Only letters, numbers, dashes, points and underscores allowed in keys");
                throw new KotlinNothingValueException();
            }
        }
    }
}
