package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6257s2 extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C6379x2 f42524a;

    /* renamed from: b */
    public final /* synthetic */ Context f42525b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6257s2(C6379x2 c6379x2, Context context) {
        super(1);
        this.f42524a = c6379x2;
        this.f42525b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (booleanValue) {
            ConfigManager.INSTANCE.getClass();
            ConfigManager.m27589c();
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("VungleInitializer", "Config fetch result: " + booleanValue);
        if (booleanValue && this.f42524a.f42806a.get()) {
            C6379x2 c6379x2 = this.f42524a;
            Context context = this.f42525b;
            c6379x2.getClass();
            C6379x2.m28602b(context);
        }
        return Ti2.f14964a;
    }
}
