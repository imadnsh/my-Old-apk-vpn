package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function1;

/* renamed from: j62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11544j62 implements InterfaceC1240Sc {

    /* renamed from: a */
    public final InterfaceC12136mm2 f49800a;

    /* renamed from: b */
    public final InterfaceC12115mf2 f49801b;

    /* renamed from: c */
    public final Object f49802c;

    /* renamed from: d */
    public final Object f49803d;

    /* renamed from: e */
    public final AbstractC7902pd f49804e;

    /* renamed from: f */
    public final AbstractC7902pd f49805f;

    /* renamed from: g */
    public final AbstractC7902pd f49806g;

    /* renamed from: h */
    public long f49807h;

    /* renamed from: i */
    public AbstractC7902pd f49808i;

    public C11544j62(InterfaceC6771id interfaceC6771id, InterfaceC12115mf2 interfaceC12115mf2, Object obj, Object obj2, AbstractC7902pd abstractC7902pd) {
        this.f49800a = interfaceC6771id.mo4748a(interfaceC12115mf2);
        this.f49801b = interfaceC12115mf2;
        this.f49802c = obj2;
        this.f49803d = obj;
        C12278nf2 c12278nf2 = (C12278nf2) interfaceC12115mf2;
        this.f49804e = (AbstractC7902pd) c12278nf2.f53374a.invoke(obj);
        Function1 function1 = c12278nf2.f53374a;
        this.f49805f = (AbstractC7902pd) function1.invoke(obj2);
        this.f49806g = abstractC7902pd != null ? AbstractC1609YI.m8524f(abstractC7902pd) : ((AbstractC7902pd) function1.invoke(obj)).mo32240c();
        this.f49807h = -1L;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: a */
    public final boolean mo6750a() {
        return this.f49800a.mo5002a();
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: b */
    public final AbstractC7902pd mo6751b(long j) {
        if (!m6752c(j)) {
            return this.f49800a.mo251q(j, this.f49804e, this.f49805f, this.f49806g);
        }
        AbstractC7902pd abstractC7902pd = this.f49808i;
        if (abstractC7902pd != null) {
            return abstractC7902pd;
        }
        AbstractC7902pd mo6045l = this.f49800a.mo6045l(this.f49804e, this.f49805f, this.f49806g);
        this.f49808i = mo6045l;
        return mo6045l;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: d */
    public final long mo6753d() {
        if (this.f49807h < 0) {
            this.f49807h = this.f49800a.mo5003b(this.f49804e, this.f49805f, this.f49806g);
        }
        return this.f49807h;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: e */
    public final InterfaceC12115mf2 mo6754e() {
        return this.f49801b;
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: f */
    public final Object mo6755f(long j) {
        if (m6752c(j)) {
            return this.f49802c;
        }
        AbstractC7902pd mo254t = this.f49800a.mo254t(j, this.f49804e, this.f49805f, this.f49806g);
        int mo32239b = mo254t.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            if (Float.isNaN(mo254t.mo32238a(i))) {
                AbstractC9227Kq1.m4200b("AnimationVector cannot contain a NaN. " + mo254t + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return ((C12278nf2) this.f49801b).f53375b.invoke(mo254t);
    }

    @Override // p000.InterfaceC1240Sc
    /* renamed from: g */
    public final Object mo6756g() {
        return this.f49802c;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f49803d + " -> " + this.f49802c + ",initial velocity: " + this.f49806g + ", duration: " + (mo6753d() / C1848C.MICROS_PER_SECOND) + " ms,animationSpec: " + this.f49800a;
    }
}
