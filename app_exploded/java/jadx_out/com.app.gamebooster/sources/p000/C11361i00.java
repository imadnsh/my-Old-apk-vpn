package p000;

/* renamed from: i00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11361i00 implements InterfaceC13791wu0 {

    /* renamed from: a */
    public final boolean f46761a;

    public C11361i00(boolean z) {
        this.f46761a = z;
    }

    @Override // p000.InterfaceC13791wu0
    /* renamed from: b */
    public final C12204n91 mo28790b() {
        return null;
    }

    @Override // p000.InterfaceC13791wu0
    public final boolean isActive() {
        return this.f46761a;
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("Empty{"), this.f46761a ? "Active" : "New", '}');
    }
}
