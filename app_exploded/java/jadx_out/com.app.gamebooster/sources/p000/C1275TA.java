package p000;

/* renamed from: TA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1275TA implements InterfaceC8489yF {

    /* renamed from: b */
    public static final C1275TA f14512b = new C1275TA(0);

    /* renamed from: c */
    public static final C1275TA f14513c = new C1275TA(1);

    /* renamed from: a */
    public final /* synthetic */ int f14514a;

    public /* synthetic */ C1275TA(int i) {
        this.f14514a = i;
    }

    /* renamed from: b */
    private final void m6945b(Object obj) {
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        switch (this.f14514a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return C12505p00.f54523a;
        }
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        switch (this.f14514a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.f14514a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
