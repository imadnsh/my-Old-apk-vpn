package p000;

/* renamed from: kc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11778kc0 implements InterfaceC11615jc0 {

    /* renamed from: a */
    public final float f51020a;

    public C11778kc0(float f) {
        this.f51020a = f;
    }

    @Override // p000.InterfaceC11615jc0
    /* renamed from: a */
    public final float mo31635a() {
        return this.f51020a;
    }

    @Override // p000.InterfaceC11615jc0
    /* renamed from: b */
    public final String mo31636b() {
        return "ital";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11778kc0)) {
            return false;
        }
        C11778kc0 c11778kc0 = (C11778kc0) obj;
        c11778kc0.getClass();
        return this.f51020a == c11778kc0.f51020a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f51020a) + 100522026;
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("FontVariation.Setting(axisName='ital', value="), this.f51020a, ')');
    }
}
