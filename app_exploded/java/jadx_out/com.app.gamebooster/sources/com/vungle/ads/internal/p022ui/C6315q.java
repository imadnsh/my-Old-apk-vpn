package com.vungle.ads.internal.p022ui;

import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ui.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6315q extends EI0 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ C6337x f42656a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6315q(C6337x c6337x) {
        super(2);
        this.f42656a = c6337x;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        String str = (String) obj2;
        AbstractC10379bz0.m10865q(str, "errorMessage");
        this.f42656a.m28482a(str, intValue);
        return Ti2.f14964a;
    }
}
