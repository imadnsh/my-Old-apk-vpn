package p000;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8541z0 {

    /* renamed from: g */
    public static final C8404x0 f61580g = new C8404x0();

    /* renamed from: h */
    public static final NullPointerException f61581h = new NullPointerException("No image request was specified!");

    /* renamed from: i */
    public static final AtomicLong f61582i = new AtomicLong();

    /* renamed from: a */
    public Object f61583a;

    /* renamed from: b */
    public C9120Ir0 f61584b;

    /* renamed from: c */
    public C9120Ir0 f61585c;

    /* renamed from: d */
    public InterfaceC0545IF f61586d;

    /* renamed from: e */
    public boolean f61587e;

    /* renamed from: f */
    public InterfaceC1623YW f61588f;

    /* renamed from: a */
    public final C10184ao1 m36255a() {
        C10184ao1 c10184ao1;
        C9120Ir0 c9120Ir0;
        if (this.f61584b == null && (c9120Ir0 = this.f61585c) != null) {
            this.f61584b = c9120Ir0;
            this.f61585c = null;
        }
        AbstractC12602pe0.m33331F();
        C10347bo1 c10347bo1 = (C10347bo1) this;
        AbstractC12602pe0.m33331F();
        try {
            InterfaceC1623YW interfaceC1623YW = c10347bo1.f61588f;
            String valueOf = String.valueOf(f61582i.getAndIncrement());
            if (interfaceC1623YW instanceof C10184ao1) {
                c10184ao1 = (C10184ao1) interfaceC1623YW;
            } else {
                C0983Ok c0983Ok = c10347bo1.f22040k;
                C10184ao1 c10184ao12 = new C10184ao1((Resources) c0983Ok.f11080a, (C8500yQ) c0983Ok.f11081b, (C7954qN) c0983Ok.f11082c, (C10084a91) c0983Ok.f11083d, (ScheduledExecutorServiceC13920xi2) c0983Ok.f11084e, (InterfaceC10629dZ0) c0983Ok.f11085f);
                C6762iU c6762iU = (C6762iU) c0983Ok.f11086g;
                if (c6762iU != null) {
                    c10184ao12.f21533x = ((Boolean) c6762iU.f47133b).booleanValue();
                }
                c10184ao1 = c10184ao12;
            }
            InterfaceC12024m32 m36257c = c10347bo1.m36257c(c10184ao1, valueOf);
            C9120Ir0 c9120Ir02 = c10347bo1.f61584b;
            C8364wN c8364wN = c10347bo1.f22039j.f60696h;
            C0315Eo m35382H = (c8364wN == null || c9120Ir02 == null) ? null : c9120Ir02.f6650p != null ? c8364wN.m35382H(c9120Ir02, c10347bo1.f61583a) : c8364wN.m35380E(c9120Ir02, c10347bo1.f61583a);
            Object obj = c10347bo1.f61583a;
            c10184ao1.getClass();
            AbstractC12602pe0.m33331F();
            c10184ao1.m35264f(obj, valueOf);
            c10184ao1.f59458o = false;
            c10184ao1.f21532w = m36257c;
            c10184ao1.m10467r(null);
            c10184ao1.f21531v = m35382H;
            c10184ao1.m10467r(null);
            AbstractC12602pe0.m33331F();
            synchronized (c10184ao1) {
            }
            AbstractC12602pe0.m33331F();
            InterfaceC0545IF interfaceC0545IF = this.f61586d;
            if (interfaceC0545IF != null) {
                c10184ao1.m35261a(interfaceC0545IF);
            }
            if (this.f61587e) {
                c10184ao1.m35261a(f61580g);
            }
            AbstractC12602pe0.m33331F();
            return c10184ao1;
        } catch (Throwable th) {
            AbstractC12602pe0.m33331F();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m36256b() {
        this.f61583a = null;
        this.f61584b = null;
        this.f61585c = null;
        this.f61586d = null;
        this.f61587e = false;
        this.f61588f = null;
    }

    /* renamed from: c */
    public final InterfaceC12024m32 m36257c(C10184ao1 c10184ao1, String str) {
        AbstractC8541z0 abstractC8541z0;
        C10184ao1 c10184ao12;
        String str2;
        InterfaceC12024m32 interfaceC12024m32;
        C9120Ir0 c9120Ir0 = this.f61584b;
        if (c9120Ir0 != null) {
            abstractC8541z0 = this;
            c10184ao12 = c10184ao1;
            str2 = str;
            interfaceC12024m32 = new C8473y0(abstractC8541z0, c10184ao12, str2, c9120Ir0, this.f61583a, 1);
        } else {
            abstractC8541z0 = this;
            c10184ao12 = c10184ao1;
            str2 = str;
            interfaceC12024m32 = null;
        }
        if (interfaceC12024m32 != null && abstractC8541z0.f61585c != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(interfaceC12024m32);
            arrayList.add(new C8473y0(abstractC8541z0, c10184ao12, str2, abstractC8541z0.f61585c, abstractC8541z0.f61583a, 1));
            interfaceC12024m32 = new C8694Au0(arrayList);
        }
        return interfaceC12024m32 == null ? new C1088QJ(0) : interfaceC12024m32;
    }
}
