package p000;

import java.io.InputStream;

/* renamed from: Nw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9400Nw0 implements InterfaceC0486HJ {

    /* renamed from: a */
    public final C13210tK0 f10543a;

    public C9400Nw0(C13210tK0 c13210tK0) {
        this.f10543a = c13210tK0;
    }

    @Override // p000.InterfaceC0486HJ
    /* renamed from: a */
    public final Class mo3038a() {
        return InputStream.class;
    }

    @Override // p000.InterfaceC0486HJ
    /* renamed from: b */
    public final InterfaceC0549IJ mo3039b(Object obj) {
        return new K71((InputStream) obj, this.f10543a);
    }
}
