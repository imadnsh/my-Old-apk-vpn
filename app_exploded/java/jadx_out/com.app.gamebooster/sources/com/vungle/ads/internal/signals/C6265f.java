package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.util.AbstractC6341b;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;

/* renamed from: com.vungle.ads.internal.signals.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6265f extends AbstractC6341b {

    /* renamed from: a */
    public final /* synthetic */ C6269j f42549a;

    public C6265f(C6269j c6269j) {
        this.f42549a = c6269j;
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: a */
    public final void mo27629a() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("SignalManager", "SignalManager#onBackground()");
        this.f42549a.f42555c = System.currentTimeMillis();
        C6269j c6269j = this.f42549a;
        c6269j.f42557e = (c6269j.f42555c - c6269j.f42556d) + c6269j.f42557e;
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: b */
    public final void mo27630b() {
        Integer num;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("SignalManager", "SignalManager#onForeground()");
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f42549a.f42555c;
        ConfigManager.INSTANCE.getClass();
        C6059j3 c6059j3 = ConfigManager.f41602a;
        if (j > ((c6059j3 == null || (num = c6059j3.f42059l) == null) ? 1800 : num.intValue()) * 1000) {
            C6269j c6269j = this.f42549a;
            c6269j.m28354f();
            c6269j.f42560h = new C6262c(c6269j.f42558f);
        }
        C6269j c6269j2 = this.f42549a;
        c6269j2.f42556d = currentTimeMillis;
        c6269j2.f42555c = 0L;
    }
}
