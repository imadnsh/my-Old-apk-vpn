package com.vungle.ads.internal.ilrd.provider;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.EI0;

/* renamed from: com.vungle.ads.internal.ilrd.provider.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5967b extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f41864a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5967b(JSONObject jSONObject) {
        super(1);
        this.f41864a = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "it");
        Object opt = this.f41864a.opt(str);
        if (opt == JSONObject.NULL) {
            return null;
        }
        return opt;
    }
}
