package com.vungle.ads.internal.platform;

import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

/* renamed from: com.vungle.ads.internal.platform.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6200d extends EI0 implements Function1 {

    /* renamed from: a */
    public static final C6200d f42379a = new C6200d();

    public C6200d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        AbstractC10379bz0.m10865q(th, "it");
        return th.getCause();
    }
}
