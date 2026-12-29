package com.adapty.internal.data.serialization;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.regex.Pattern;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11886lC0;
import p000.E12;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;", "LMB0;", "Ljava/math/BigDecimal;", "<init>", "()V", "LPB0;", "jsonElement", "Ljava/lang/reflect/Type;", "type", "LLB0;", "jsonDeserializationContext", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/math/BigDecimal;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BigDecimalDeserializer implements MB0 {
    @Override // p000.MB0
    public BigDecimal deserialize(PB0 jsonElement, Type type, LB0 jsonDeserializationContext) {
        BigDecimal bigDecimal;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        try {
            try {
                BigDecimal mo5553a = jsonElement.mo5553a();
                AbstractC10379bz0.m10864p(mo5553a, "{\n            jsonElement.asBigDecimal\n        }");
                return mo5553a;
            } catch (NumberFormatException unused) {
                bigDecimal = BigDecimal.ZERO;
                AbstractC10379bz0.m10864p(bigDecimal, "{\n            try {\n    …O\n            }\n        }");
                return bigDecimal;
            }
        } catch (NumberFormatException unused2) {
            String mo5561n = jsonElement.mo5561n();
            AbstractC10379bz0.m10864p(mo5561n, "jsonElement.asString");
            String m1732s0 = E12.m1732s0(mo5561n, ",", ".");
            Pattern compile = Pattern.compile("[^0-9.]");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            String replaceAll = compile.matcher(m1732s0).replaceAll("");
            AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
            bigDecimal = new C11886lC0(replaceAll).mo5553a();
            AbstractC10379bz0.m10864p(bigDecimal, "{\n            try {\n    …O\n            }\n        }");
            return bigDecimal;
        }
    }
}
