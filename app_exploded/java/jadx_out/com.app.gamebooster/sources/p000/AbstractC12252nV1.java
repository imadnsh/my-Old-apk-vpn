package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import java.io.Closeable;

/* renamed from: nV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12252nV1 implements InterfaceC10676dp0, InterfaceC10177am0, Closeable {

    /* renamed from: a */
    public final InterfaceC10513cp0 f53249a;

    /* renamed from: b */
    public final InterfaceC9976Yn0 f53250b;

    public AbstractC12252nV1(InterfaceC10513cp0 interfaceC10513cp0, InterfaceC9976Yn0 interfaceC9976Yn0) {
        AbstractC10379bz0.m10865q(interfaceC10513cp0, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "opRepo");
        this.f53249a = interfaceC10513cp0;
        this.f53250b = interfaceC9976Yn0;
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC9637Sf1 mo4830i;
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL") && (mo4830i = mo4830i(t01.f14305a, t01.f14306b, t01.f14307c, t01.f14309e)) != null) {
            H02.m2946u(this.f53250b, mo4830i);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((C12089mV1) this.f53249a).f52494b.m2068e(this);
    }

    @Override // p000.InterfaceC10177am0
    /* renamed from: e */
    public final void mo3148e() {
        C12089mV1 c12089mV1 = (C12089mV1) this.f53249a;
        c12089mV1.getClass();
        c12089mV1.m32484e(this);
    }

    /* renamed from: g */
    public abstract void mo4829g(Q01 q01);

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL")) {
            mo4829g(q01);
        }
    }

    /* renamed from: i */
    public abstract AbstractC9637Sf1 mo4830i(Q01 q01, String str, String str2, Object obj);
}
