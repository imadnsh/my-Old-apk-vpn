package p000;

import java.util.concurrent.CancellationException;

/* renamed from: q62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC12688q62 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55313a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC8425xF f55314b;

    /* renamed from: c */
    public final /* synthetic */ C12851r62 f55315c;

    /* renamed from: d */
    public final /* synthetic */ C13340u62 f55316d;

    public /* synthetic */ RunnableC12688q62(InterfaceC8425xF interfaceC8425xF, C12851r62 c12851r62, C13340u62 c13340u62, int i) {
        this.f55313a = i;
        this.f55314b = interfaceC8425xF;
        this.f55315c = c12851r62;
        this.f55316d = c13340u62;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55313a) {
            case 0:
                InterfaceC8425xF interfaceC8425xF = this.f55314b;
                C12851r62 c12851r62 = this.f55315c;
                C13340u62 c13340u62 = this.f55316d;
                try {
                    c13340u62.m34852e(interfaceC8425xF.mo3716a(c12851r62));
                    break;
                } catch (CancellationException unused) {
                    c13340u62.m34850c();
                    return;
                } catch (Exception e) {
                    c13340u62.m34851d(e);
                    return;
                }
            default:
                InterfaceC8425xF interfaceC8425xF2 = this.f55314b;
                C12851r62 c12851r622 = this.f55315c;
                C13340u62 c13340u622 = this.f55316d;
                try {
                    C12851r62 c12851r623 = (C12851r62) interfaceC8425xF2.mo3716a(c12851r622);
                    if (c12851r623 == null) {
                        c13340u622.m34852e(null);
                    } else {
                        C12851r62.m33761a(c12851r623, new C12525p62(c13340u622, 1));
                    }
                    break;
                } catch (CancellationException unused2) {
                    c13340u622.m34850c();
                    return;
                } catch (Exception e2) {
                    c13340u622.m34851d(e2);
                    return;
                }
        }
    }
}
