package p000;

/* renamed from: lc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11941lc0 implements InterfaceC11615jc0 {

    /* renamed from: a */
    public final int f51664a;

    public C11941lc0(int i) {
        this.f51664a = i;
    }

    @Override // p000.InterfaceC11615jc0
    /* renamed from: a */
    public final float mo31635a() {
        return this.f51664a;
    }

    @Override // p000.InterfaceC11615jc0
    /* renamed from: b */
    public final String mo31636b() {
        return "wght";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11941lc0)) {
            return false;
        }
        C11941lc0 c11941lc0 = (C11941lc0) obj;
        c11941lc0.getClass();
        return this.f51664a == c11941lc0.f51664a;
    }

    public final int hashCode() {
        return 113071012 + this.f51664a;
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("FontVariation.Setting(axisName='wght', value="), this.f51664a, ')');
    }
}
