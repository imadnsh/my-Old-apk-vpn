package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;

/* renamed from: mV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12089mV1 implements InterfaceC10513cp0, InterfaceC12300nn0 {

    /* renamed from: a */
    public final AbstractC10386c11 f52493a;

    /* renamed from: b */
    public final F20 f52494b;

    /* renamed from: c */
    public final String f52495c;

    /* renamed from: d */
    public final Object f52496d;

    public C12089mV1(AbstractC10386c11 abstractC10386c11) {
        AbstractC10379bz0.m10865q(abstractC10386c11, C5126m4.i.f35951X);
        this.f52493a = abstractC10386c11;
        this.f52494b = new F20();
        this.f52495c = "-singleton-";
        this.f52496d = new Object();
        abstractC10386c11.f22225c.mo2069i(this);
    }

    /* renamed from: a */
    public final Q01 m32482a() {
        synchronized (this) {
            Q01 m10930e = this.f52493a.m10930e(this.f52495c);
            if (m10930e != null) {
                return m10930e;
            }
            Q01 mo2292j = this.f52493a.mo2292j(null);
            if (mo2292j != null) {
                mo2292j.m5843z(this.f52495c);
                this.f52493a.m10927a(mo2292j, "NORMAL");
                return mo2292j;
            }
            throw new Exception("Unable to initialize model from store " + this.f52493a);
        }
    }

    /* renamed from: b */
    public final void m32483b(Q01 q01, String str) {
        synchronized (this.f52496d) {
            Q01 m32482a = m32482a();
            m32482a.m5841u(q01, this.f52495c);
            this.f52493a.m10933h();
            this.f52494b.m2065a(new C11926lV1(m32482a, str));
        }
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: c */
    public final void mo5664c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        this.f52494b.m2065a(new C11763kV1(t01, str));
    }

    /* renamed from: e */
    public final void m32484e(InterfaceC10676dp0 interfaceC10676dp0) {
        AbstractC10379bz0.m10865q(interfaceC10676dp0, "handler");
        this.f52494b.mo2069i(interfaceC10676dp0);
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: g */
    public final void mo5666g(Q01 q01, String str) {
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: h */
    public final void mo5667h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo2069i(Object obj) {
        throw null;
    }
}
