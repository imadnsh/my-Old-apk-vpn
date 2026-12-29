package com.adapty.internal.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12745qW0;
import p000.C13071sW0;
import p000.EI0;
import p000.InterfaceC12582pW0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LpW0;", "matchResult", "", "invoke", "(LpW0;)Ljava/lang/Integer;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProductMapper$getPeriodNumberOfUnits$1 extends EI0 implements Function1 {
    final /* synthetic */ ProductMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductMapper$getPeriodNumberOfUnits$1(ProductMapper productMapper) {
        super(1);
        this.this$0 = productMapper;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(InterfaceC12582pW0 interfaceC12582pW0) {
        Map map;
        AbstractC10379bz0.m10865q(interfaceC12582pW0, "matchResult");
        C13071sW0 c13071sW0 = (C13071sW0) interfaceC12582pW0;
        if (c13071sW0.f57042d == null) {
            c13071sW0.f57042d = new C12745qW0(c13071sW0);
        }
        C12745qW0 c12745qW0 = c13071sW0.f57042d;
        AbstractC10379bz0.m10862n(c12745qW0);
        String str = (String) AbstractC8207tz.m34795Q0(c12745qW0);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "filterTo(StringBuilder(), predicate).toString()");
        int parseInt = Integer.parseInt(sb2);
        StringBuilder sb3 = new StringBuilder();
        int length2 = str.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char charAt2 = str.charAt(i2);
            if (Character.isLetter(charAt2)) {
                sb3.append(charAt2);
            }
        }
        String sb4 = sb3.toString();
        AbstractC10379bz0.m10864p(sb4, "filterTo(StringBuilder(), predicate).toString()");
        map = this.this$0.discountPeriodMultipliers;
        Integer num = (Integer) map.get(sb4);
        return Integer.valueOf(num != null ? num.intValue() * parseInt : 0);
    }
}
