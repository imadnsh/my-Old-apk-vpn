package p000;

import android.util.Pair;
import java.io.Closeable;
import java.util.HashMap;

/* renamed from: Fo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0380Fo implements InterfaceC13460us1 {

    /* renamed from: a */
    public final HashMap f4525a;

    /* renamed from: b */
    public final InterfaceC13460us1 f4526b;

    /* renamed from: c */
    public final String f4527c;

    /* renamed from: d */
    public final String f4528d;

    /* renamed from: e */
    public final /* synthetic */ int f4529e;

    /* renamed from: f */
    public final C8364wN f4530f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0380Fo(C8364wN c8364wN, C0517Ho c0517Ho) {
        this(c0517Ho, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.f4529e = 0;
        this.f4530f = c8364wN;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C10556d31 c10556d31;
        int i;
        boolean z;
        try {
            AbstractC12602pe0.m33331F();
            ((C0249Dm) interfaceC13623vs1).f2889c.mo3617k(interfaceC13623vs1, this.f4527c);
            Pair m2385d = m2385d(interfaceC13623vs1);
            do {
                synchronized (this) {
                    synchronized (this) {
                        c10556d31 = (C10556d31) this.f4525a.get(m2385d);
                    }
                }
                i = 1;
                if (c10556d31 == null) {
                    synchronized (this) {
                        c10556d31 = new C10556d31(this, m2385d);
                        this.f4525a.put(m2385d, c10556d31);
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (!c10556d31.m28682a(abstractC7491jm, interfaceC13623vs1));
            if (z) {
                if (!((C0249Dm) interfaceC13623vs1).m1592g()) {
                    i = 2;
                }
                c10556d31.m28689i(i);
            }
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }

    /* renamed from: c */
    public final Closeable m2384c(Closeable closeable) {
        switch (this.f4529e) {
            case 0:
                return C0025AN.m163g((C0025AN) closeable);
            default:
                return F00.m2049c((F00) closeable);
        }
    }

    /* renamed from: d */
    public final Pair m2385d(InterfaceC13623vs1 interfaceC13623vs1) {
        switch (this.f4529e) {
            case 0:
                C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
                return Pair.create(this.f4530f.m35380E(c0249Dm.f2887a, c0249Dm.f2890d), c0249Dm.f2891e);
            default:
                C0249Dm c0249Dm2 = (C0249Dm) interfaceC13623vs1;
                C9120Ir0 c9120Ir0 = c0249Dm2.f2887a;
                C8364wN c8364wN = this.f4530f;
                c8364wN.getClass();
                return Pair.create(c8364wN.m35381F(c9120Ir0.f6636b), c0249Dm2.f2891e);
        }
    }

    /* renamed from: e */
    public final synchronized void m2386e(Object obj, C10556d31 c10556d31) {
        if (this.f4525a.get(obj) == c10556d31) {
            this.f4525a.remove(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0380Fo(C8364wN c8364wN, InterfaceC13460us1 interfaceC13460us1) {
        this(interfaceC13460us1, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt");
        this.f4529e = 1;
        this.f4530f = c8364wN;
    }

    public C0380Fo(InterfaceC13460us1 interfaceC13460us1, String str, String str2) {
        this.f4526b = interfaceC13460us1;
        this.f4525a = new HashMap();
        this.f4527c = str;
        this.f4528d = str2;
    }
}
