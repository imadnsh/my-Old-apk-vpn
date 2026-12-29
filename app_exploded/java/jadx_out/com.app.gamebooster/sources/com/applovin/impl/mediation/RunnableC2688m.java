package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.C2683h;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;

/* renamed from: com.applovin.impl.mediation.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2688m implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f25104a;

    /* renamed from: b */
    public final /* synthetic */ C2683h.b f25105b;

    /* renamed from: c */
    public final /* synthetic */ Object f25106c;

    /* renamed from: d */
    public final /* synthetic */ Object f25107d;

    /* renamed from: e */
    public final /* synthetic */ Object f25108e;

    public /* synthetic */ RunnableC2688m(C2683h.b bVar, Object obj, Object obj2, Object obj3, int i) {
        this.f25104a = i;
        this.f25105b = bVar;
        this.f25106c = obj;
        this.f25107d = obj2;
        this.f25108e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25104a) {
            case 0:
                this.f25105b.m13452a((C2586g3) this.f25106c, (MaxReward) this.f25107d, (Bundle) this.f25108e);
                break;
            default:
                this.f25105b.m13460a((Runnable) this.f25106c, (MaxAdListener) this.f25107d, (String) this.f25108e);
                break;
        }
    }
}
