package p000;

/* renamed from: iU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6762iU implements InterfaceC12024m32 {

    /* renamed from: a */
    public final /* synthetic */ int f47132a;

    /* renamed from: b */
    public final /* synthetic */ Object f47133b;

    public /* synthetic */ C6762iU(Object obj, int i) {
        this.f47132a = i;
        this.f47133b = obj;
    }

    @Override // p000.InterfaceC12024m32
    public final Object get() {
        switch (this.f47132a) {
            case 0:
                C7538kU c7538kU = (C7538kU) this.f47133b;
                c7538kU.f50873j.getClass();
                return c7538kU.f50873j.getApplicationContext().getCacheDir();
            default:
                return this.f47133b;
        }
    }
}
