package com.applovin.impl.sdk;

import com.applovin.impl.C2548c5;
import com.applovin.impl.C2650m7;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.sdk.C2768a;
import java.lang.ref.WeakReference;
import p000.Zn2;

/* renamed from: com.applovin.impl.sdk.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2772b {

    /* renamed from: a */
    private final C2782l f25616a;

    /* renamed from: b */
    private final WeakReference f25617b;

    /* renamed from: c */
    private final WeakReference f25618c;

    /* renamed from: d */
    private C2650m7 f25619d;

    private C2772b(InterfaceC2821u1 interfaceC2821u1, C2768a.a aVar, C2782l c2782l) {
        this.f25617b = new WeakReference(interfaceC2821u1);
        this.f25618c = new WeakReference(aVar);
        this.f25616a = c2782l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m14419c() {
        m14423d();
        this.f25616a.m14681f().m14227a(this);
    }

    /* renamed from: b */
    public InterfaceC2821u1 m14422b() {
        return (InterfaceC2821u1) this.f25617b.get();
    }

    /* renamed from: d */
    public void m14423d() {
        m14420a();
        InterfaceC2821u1 m14422b = m14422b();
        if (m14422b == null) {
            return;
        }
        m14422b.setExpired();
        C2768a.a aVar = (C2768a.a) this.f25618c.get();
        if (aVar == null) {
            return;
        }
        aVar.onAdExpired(m14422b);
    }

    /* renamed from: a */
    public static C2772b m14417a(InterfaceC2821u1 interfaceC2821u1, C2768a.a aVar, C2782l c2782l) {
        C2772b c2772b = new C2772b(interfaceC2821u1, aVar, c2782l);
        c2772b.m14421a(interfaceC2821u1.getTimeToLiveMillis());
        return c2772b;
    }

    /* renamed from: a */
    public void m14421a(long j) {
        m14420a();
        if (((Boolean) this.f25616a.m14652a(C2548c5.f23684g1)).booleanValue() || !this.f25616a.m14699o0().isApplicationPaused()) {
            this.f25619d = C2650m7.m13035a(j, this.f25616a, new Zn2(this, 9));
        }
    }

    /* renamed from: a */
    public void m14420a() {
        C2650m7 c2650m7 = this.f25619d;
        if (c2650m7 != null) {
            c2650m7.m13046a();
            this.f25619d = null;
        }
    }
}
