package p000;

/* renamed from: m60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12031m60 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C11542j60 f52123i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12031m60(C11542j60 c11542j60) {
        super(0);
        this.f52123i = c11542j60;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C11542j60 c11542j60 = this.f52123i;
        synchronized (c11542j60) {
            try {
                C14217zZ1 c14217zZ1 = c11542j60.f49798d;
                if (c14217zZ1 != null) {
                    c14217zZ1.mo8854c(null);
                }
                c11542j60.f49798d = null;
                c11542j60.f49799e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return Ti2.f14964a;
    }
}
