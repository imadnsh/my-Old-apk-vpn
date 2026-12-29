package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.exception.Exceptions$ReactContextLost;

/* renamed from: nr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12314nr2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f53584a;

    /* renamed from: b */
    public final /* synthetic */ C12480or2 f53585b;

    public /* synthetic */ C12314nr2(C12480or2 c12480or2, int i) {
        this.f53584a = i;
        this.f53585b = c12480or2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f53584a) {
            case 0:
                this.f53585b.m33093e().m3780a();
                return Ti2.f14964a;
            default:
                C12480or2 c12480or2 = this.f53585b;
                c12480or2.f54327c = new Ow2(c12480or2.m32571b());
                ReactApplicationContext m30095b = c12480or2.m32571b().m30095b();
                if (m30095b == null) {
                    throw new Exceptions$ReactContextLost();
                }
                c12480or2.f54328d = new C0612JI(m30095b);
                return Ti2.f14964a;
        }
    }
}
