package com.ironsource;

import com.ironsource.AbstractC3308B3;
import com.ironsource.C3360E1;
import com.ironsource.InterfaceC3617S7;
import p000.EN0;

/* renamed from: com.ironsource.wh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC5411wh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f38182a;

    /* renamed from: b */
    public final /* synthetic */ Object f38183b;

    /* renamed from: c */
    public final /* synthetic */ Object f38184c;

    public /* synthetic */ RunnableC5411wh(int i, Object obj, Object obj2) {
        this.f38182a = i;
        this.f38183b = obj;
        this.f38184c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38182a) {
            case 0:
                ((AbstractC3308B3.c) this.f38183b).m17790b((InterfaceC3617S7.a) this.f38184c);
                break;
            default:
                C3360E1.a.m18184a((EN0) this.f38183b, (C3360E1.a) this.f38184c);
                break;
        }
    }
}
