package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPeriodUnit;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.Locale;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.GU1;
import p000.InterfaceC12867rC0;
import p000.InterfaceC13030sC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPeriodUnitSerializer;", "LsC0;", "Lcom/adapty/models/AdaptyPeriodUnit;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "LrC0;", "context", "LPB0;", "serialize", "(Lcom/adapty/models/AdaptyPeriodUnit;Ljava/lang/reflect/Type;LrC0;)LPB0;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyPeriodUnitSerializer implements InterfaceC13030sC0 {
    @Override // p000.InterfaceC13030sC0
    public PB0 serialize(AdaptyPeriodUnit src, Type typeOfSrc, InterfaceC12867rC0 context) {
        AbstractC10379bz0.m10865q(src, "src");
        AbstractC10379bz0.m10865q(typeOfSrc, "typeOfSrc");
        AbstractC10379bz0.m10865q(context, "context");
        String name = src.name();
        Locale locale = Locale.ENGLISH;
        PB0 m2633c = ((GU1) context).m2633c(AbstractC8432xM.m35723i(locale, "ENGLISH", name, locale, "this as java.lang.String).toLowerCase(locale)"));
        AbstractC10379bz0.m10864p(m2633c, "context.serialize(src.na…owercase(Locale.ENGLISH))");
        return m2633c;
    }
}
