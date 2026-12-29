package p000;

import io.sentry.android.core.internal.util.C6992p;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function1;

/* renamed from: jM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7465jM implements InterfaceC1240Sc {

    /* renamed from: a */
    public long f49953a;

    /* renamed from: b */
    public final Object f49954b;

    /* renamed from: c */
    public Object f49955c;

    /* renamed from: d */
    public Object f49956d;

    /* renamed from: e */
    public Object f49957e;

    /* renamed from: f */
    public final Object f49958f;

    /* renamed from: g */
    public final Object f49959g;

    /* renamed from: h */
    public final Object f49960h;

    public C7465jM(C7529kM c7529kM, InterfaceC12115mf2 interfaceC12115mf2, Object obj, AbstractC7902pd abstractC7902pd) {
        C12791qm2 c12791qm2 = new C12791qm2(c7529kM.f50784a);
        this.f49954b = c12791qm2;
        this.f49955c = interfaceC12115mf2;
        this.f49956d = obj;
        C12278nf2 c12278nf2 = (C12278nf2) interfaceC12115mf2;
        AbstractC7902pd abstractC7902pd2 = (AbstractC7902pd) c12278nf2.f53374a.invoke(obj);
        this.f49958f = abstractC7902pd2;
        this.f49959g = AbstractC1609YI.m8524f(abstractC7902pd);
        Function1 function1 = c12278nf2.f53375b;
        if (c12791qm2.f55767d == null) {
            c12791qm2.f55767d = abstractC7902pd2.mo32240c();
        }
        AbstractC7902pd abstractC7902pd3 = c12791qm2.f55767d;
        if (abstractC7902pd3 == null) {
            AbstractC10379bz0.m10851d0("targetVector");
            throw null;
        }
        int mo32239b = abstractC7902pd3.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd4 = c12791qm2.f55767d;
            if (abstractC7902pd4 == null) {
                AbstractC10379bz0.m10851d0("targetVector");
                throw null;
            }
            abstractC7902pd4.mo32242e(c12791qm2.f55764a.mo1247k(abstractC7902pd2.mo32238a(i), abstractC7902pd.mo32238a(i)), i);
        }
        AbstractC7902pd abstractC7902pd5 = c12791qm2.f55767d;
        if (abstractC7902pd5 == null) {
            AbstractC10379bz0.m10851d0("targetVector");
            throw null;
        }
        this.f49957e = function1.invoke(abstractC7902pd5);
        if (c12791qm2.f55766c == null) {
            c12791qm2.f55766c = abstractC7902pd2.mo32240c();
        }
        AbstractC7902pd abstractC7902pd6 = c12791qm2.f55766c;
        if (abstractC7902pd6 == null) {
            AbstractC10379bz0.m10851d0("velocityVector");
            throw null;
        }
        int mo32239b2 = abstractC7902pd6.mo32239b();
        long j = 0;
        for (int i2 = 0; i2 < mo32239b2; i2++) {
            abstractC7902pd2.getClass();
            j = Math.max(j, c12791qm2.f55764a.mo1246j(abstractC7902pd.mo32238a(i2)));
        }
        this.f49953a = j;
        AbstractC7902pd m8524f = AbstractC1609YI.m8524f(((C12791qm2) this.f49954b).m33682a(j, (AbstractC7902pd) this.f49958f, abstractC7902pd));
        this.f49960h = m8524f;
        int mo32239b3 = m8524f.mo32239b();
        for (int i3 = 0; i3 < mo32239b3; i3++) {
            AbstractC7902pd abstractC7902pd7 = (AbstractC7902pd) this.f49960h;
            float mo32238a = abstractC7902pd7.mo32238a(i3);
            float f = ((C12791qm2) this.f49954b).f55768e;
            abstractC7902pd7.mo32242e(C10987fk0.m29585q(mo32238a, -f, f), i3);
        }
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: a */
    public boolean mo6750a() {
        return false;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: b */
    public AbstractC7902pd mo6751b(long j) {
        return !m6752c(j) ? ((C12791qm2) this.f49954b).m33682a(j, (AbstractC7902pd) this.f49958f, (AbstractC7902pd) this.f49959g) : (AbstractC7902pd) this.f49960h;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: d */
    public long mo6753d() {
        return this.f49953a;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: e */
    public InterfaceC12115mf2 mo6754e() {
        return (InterfaceC12115mf2) this.f49955c;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: f */
    public Object mo6755f(long j) {
        if (m6752c(j)) {
            return this.f49957e;
        }
        Function1 function1 = ((C12278nf2) ((InterfaceC12115mf2) this.f49955c)).f53375b;
        C12791qm2 c12791qm2 = (C12791qm2) this.f49954b;
        AbstractC7902pd abstractC7902pd = (AbstractC7902pd) this.f49958f;
        AbstractC7902pd abstractC7902pd2 = (AbstractC7902pd) this.f49959g;
        if (c12791qm2.f55765b == null) {
            c12791qm2.f55765b = abstractC7902pd.mo32240c();
        }
        AbstractC7902pd abstractC7902pd3 = c12791qm2.f55765b;
        if (abstractC7902pd3 == null) {
            AbstractC10379bz0.m10851d0("valueVector");
            throw null;
        }
        int mo32239b = abstractC7902pd3.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd4 = c12791qm2.f55765b;
            if (abstractC7902pd4 == null) {
                AbstractC10379bz0.m10851d0("valueVector");
                throw null;
            }
            abstractC7902pd4.mo32242e(c12791qm2.f55764a.mo1241e(abstractC7902pd.mo32238a(i), abstractC7902pd2.mo32238a(i), j), i);
        }
        AbstractC7902pd abstractC7902pd5 = c12791qm2.f55765b;
        if (abstractC7902pd5 != null) {
            return function1.invoke(abstractC7902pd5);
        }
        AbstractC10379bz0.m10851d0("valueVector");
        throw null;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: g */
    public Object mo6756g() {
        return this.f49957e;
    }

    public C7465jM(C6992p c6992p) {
        this.f49955c = null;
        this.f49956d = null;
        this.f49957e = null;
        this.f49958f = new ConcurrentLinkedDeque();
        this.f49959g = new ConcurrentLinkedDeque();
        this.f49960h = new ConcurrentLinkedDeque();
        this.f49953a = 0L;
        this.f49954b = c6992p;
    }
}
