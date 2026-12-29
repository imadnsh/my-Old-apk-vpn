package com.vungle.ads.internal;

import kotlin.jvm.functions.Function2;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.n1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6142n1 extends EI0 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ C6252r1 f42253a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6142n1(C6252r1 c6252r1) {
        super(2);
        this.f42253a = c6252r1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        if (intValue > 0 && intValue2 > 0) {
            C6252r1 c6252r1 = this.f42253a;
            c6252r1.f42516z = intValue / intValue2;
            c6252r1.f42501A = intValue;
            c6252r1.f42502B = intValue2;
        }
        return Ti2.f14964a;
    }
}
