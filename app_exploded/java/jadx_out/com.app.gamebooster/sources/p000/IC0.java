package p000;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IC0 {

    /* renamed from: a */
    public final EnumC11409iH1 f6232a;

    /* renamed from: b */
    public final EnumC11409iH1 f6233b;

    /* renamed from: c */
    public final Map f6234c = C13157t00.f57499a;

    /* renamed from: d */
    public final boolean f6235d;

    public IC0(EnumC11409iH1 enumC11409iH1, EnumC11409iH1 enumC11409iH12) {
        this.f6232a = enumC11409iH1;
        this.f6233b = enumC11409iH12;
        AbstractC13019s81.m34078U(new C6733i2(this, 18));
        EnumC11409iH1 enumC11409iH13 = EnumC11409iH1.f47025b;
        this.f6235d = enumC11409iH1 == enumC11409iH13 && enumC11409iH12 == enumC11409iH13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IC0)) {
            return false;
        }
        IC0 ic0 = (IC0) obj;
        return this.f6232a == ic0.f6232a && this.f6233b == ic0.f6233b && AbstractC10379bz0.m10859k(this.f6234c, ic0.f6234c);
    }

    public final int hashCode() {
        int hashCode = this.f6232a.hashCode() * 31;
        EnumC11409iH1 enumC11409iH1 = this.f6233b;
        return this.f6234c.hashCode() + ((hashCode + (enumC11409iH1 == null ? 0 : enumC11409iH1.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f6232a + ", migrationLevel=" + this.f6233b + ", userDefinedLevelForSpecificAnnotation=" + this.f6234c + ')';
    }
}
