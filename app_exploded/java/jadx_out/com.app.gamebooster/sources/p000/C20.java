package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C20 {

    /* renamed from: a */
    public final B20 f1544a;

    /* renamed from: b */
    public final InterfaceC13254te0 f1545b;

    public C20(B20 b20, U81 u81, InterfaceC13254te0 interfaceC13254te0) {
        this.f1544a = b20;
        this.f1545b = interfaceC13254te0;
    }

    /* renamed from: a */
    public final void m996a(B20 b20, String str) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35978m0);
        if (b20 == this.f1544a && "onURLReceived".equals(str)) {
            this.f1545b.invoke();
        }
    }
}
