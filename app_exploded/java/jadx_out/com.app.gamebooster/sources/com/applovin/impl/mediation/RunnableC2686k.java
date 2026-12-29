package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.C2683h;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapter;

/* renamed from: com.applovin.impl.mediation.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2686k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f25099a;

    /* renamed from: b */
    public final /* synthetic */ Object f25100b;

    /* renamed from: c */
    public final /* synthetic */ Object f25101c;

    /* renamed from: d */
    public final /* synthetic */ Object f25102d;

    public /* synthetic */ RunnableC2686k(Object obj, Object obj2, Object obj3, int i) {
        this.f25099a = i;
        this.f25100b = obj;
        this.f25101c = obj2;
        this.f25102d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25099a) {
            case 0:
                ((C2683h.b) this.f25100b).m13459a((MaxError) this.f25101c, (Bundle) this.f25102d);
                break;
            default:
                ((C2683h.c) this.f25100b).m13491a((MaxAdapter.InitializationStatus) this.f25101c, (String) this.f25102d);
                break;
        }
    }
}
