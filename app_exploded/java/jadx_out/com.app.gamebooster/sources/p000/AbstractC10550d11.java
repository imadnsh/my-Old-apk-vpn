package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import java.io.Closeable;

/* renamed from: d11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10550d11 implements InterfaceC12300nn0, InterfaceC10177am0, Closeable {

    /* renamed from: a */
    public final InterfaceC12137mn0 f42983a;

    /* renamed from: b */
    public final InterfaceC9976Yn0 f42984b;

    public AbstractC10550d11(InterfaceC12137mn0 interfaceC12137mn0, InterfaceC9976Yn0 interfaceC9976Yn0) {
        AbstractC10379bz0.m10865q(interfaceC12137mn0, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "opRepo");
        this.f42983a = interfaceC12137mn0;
        this.f42984b = interfaceC9976Yn0;
    }

    /* renamed from: A */
    public abstract AbstractC9637Sf1 mo28651A(Q01 q01, String str, String str2, Object obj);

    @Override // p000.InterfaceC12300nn0
    /* renamed from: c */
    public final void mo5664c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL")) {
            H02.m2946u(this.f42984b, mo28651A(t01.f14305a, t01.f14306b, t01.f14307c, t01.f14309e));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((AbstractC10386c11) this.f42983a).f22225c.m2068e(this);
    }

    @Override // p000.InterfaceC10177am0
    /* renamed from: e */
    public final void mo3148e() {
        ((AbstractC10386c11) this.f42983a).f22225c.mo2069i(this);
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: g */
    public final void mo5666g(Q01 q01, String str) {
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL")) {
            H02.m2946u(this.f42984b, mo28652i(q01));
        }
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: h */
    public final void mo5667h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL")) {
            H02.m2946u(this.f42984b, mo28653p(q01));
        }
    }

    /* renamed from: i */
    public abstract C7728nH mo28652i(Q01 q01);

    /* renamed from: p */
    public abstract C1291TQ mo28653p(Q01 q01);
}
