package p000;

/* renamed from: kq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11820kq0 extends AbstractC12309nq0 implements InterfaceC13776wp0 {

    /* renamed from: g */
    public final EnumC11657jq0 f51179g;

    /* renamed from: h */
    public final int f51180h;

    public C11820kq0(EnumC11657jq0 enumC11657jq0, int i) {
        this.f51179g = enumC11657jq0;
        this.f51180h = i;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11820kq0)) {
            return false;
        }
        C11820kq0 c11820kq0 = (C11820kq0) obj;
        return this.f51179g == c11820kq0.f51179g && this.f51180h == c11820kq0.f51180h;
    }

    public final int hashCode() {
        EnumC11657jq0 enumC11657jq0 = this.f51179g;
        return Integer.hashCode(this.f51180h) + ((enumC11657jq0 == null ? 0 : enumC11657jq0.hashCode()) * 31);
    }

    public final String toString() {
        return "ParameterProblem(reason=" + this.f51179g + ", pointer=" + ((Object) String.valueOf(this.f51180h & 4294967295L)) + ')';
    }
}
