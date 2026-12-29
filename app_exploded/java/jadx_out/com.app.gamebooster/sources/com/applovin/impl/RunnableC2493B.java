package com.applovin.impl;

import com.applovin.impl.C2587g4;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2645m2;
import com.applovin.sdk.AppLovinAd;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: com.applovin.impl.B */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2493B implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f23112a;

    /* renamed from: b */
    public final /* synthetic */ Object f23113b;

    /* renamed from: c */
    public final /* synthetic */ Object f23114c;

    public /* synthetic */ RunnableC2493B(int i, Object obj, Object obj2) {
        this.f23112a = i;
        this.f23113b = obj;
        this.f23114c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23112a) {
            case 0:
                C2587g4.b.m12368a((C2587g4.c) this.f23113b, (C2587g4.d) this.f23114c);
                break;
            case 1:
                ((ScheduledThreadPoolExecutor) this.f23113b).execute((C2609i6.e) this.f23114c);
                break;
            default:
                ((C2645m2.b) this.f23113b).m13006a((AppLovinAd) this.f23114c);
                break;
        }
    }
}
