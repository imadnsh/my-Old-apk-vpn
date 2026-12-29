package com.applovin.impl.mediation;

import com.applovin.impl.mediation.C2676d;
import com.applovin.impl.mediation.C2680e;
import com.applovin.impl.mediation.ads.AbstractC2671a;

/* renamed from: com.applovin.impl.mediation.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2684i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f25092a;

    /* renamed from: b */
    public final /* synthetic */ int f25093b;

    /* renamed from: c */
    public final /* synthetic */ String f25094c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC2671a.a f25095d;

    public /* synthetic */ RunnableC2684i(AbstractC2671a.a aVar, int i, String str, int i2) {
        this.f25092a = i2;
        this.f25095d = aVar;
        this.f25093b = i;
        this.f25094c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25092a) {
            case 0:
                ((C2676d.b) this.f25095d).m13290a(this.f25093b, this.f25094c);
                break;
            default:
                ((C2680e.b) this.f25095d).m13345a(this.f25093b, this.f25094c);
                break;
        }
    }
}
