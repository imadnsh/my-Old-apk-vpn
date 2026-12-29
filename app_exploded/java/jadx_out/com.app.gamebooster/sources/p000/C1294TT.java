package p000;

/* renamed from: TT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1294TT implements InterfaceC13354uB1 {

    /* renamed from: a */
    public final /* synthetic */ int f14725a;

    /* renamed from: b */
    public Object f14726b;

    public C1294TT(int i) {
        this.f14725a = i;
        switch (i) {
            case 2:
                this.f14726b = EnumC9441Op1.f11160c;
                break;
        }
    }

    @Override // p000.InterfaceC13354uB1
    public final EnumC9441Op1 getPointerEvents() {
        switch (this.f14725a) {
            case 0:
                return ((C1098QT) this.f14726b).getBlockGestures$react_native_screens_release() ? EnumC9441Op1.f11162e : EnumC9441Op1.f11159b;
            case 1:
                C1294TT c1294tt = (C1294TT) this.f14726b;
                return c1294tt != null ? c1294tt.getPointerEvents() : EnumC9441Op1.f11159b;
            default:
                return (EnumC9441Op1) this.f14726b;
        }
    }

    public C1294TT(C1098QT c1098qt) {
        this.f14725a = 0;
        this.f14726b = c1098qt;
    }
}
