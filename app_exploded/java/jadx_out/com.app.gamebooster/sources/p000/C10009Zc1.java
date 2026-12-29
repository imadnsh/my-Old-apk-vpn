package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Zc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10009Zc1 {

    /* renamed from: a */
    public final boolean f19434a;

    /* renamed from: b */
    public final EnumC10941fS0 f19435b;

    /* renamed from: Zc1$a */
    public static final class C1697a {
        public /* synthetic */ C1697a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1697a() {
        }
    }

    static {
        new C1697a(null);
        new C10009Zc1(false, null);
    }

    public C10009Zc1(boolean z, EnumC10941fS0 enumC10941fS0) {
        this.f19434a = z;
        this.f19435b = enumC10941fS0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10009Zc1)) {
            return false;
        }
        C10009Zc1 c10009Zc1 = (C10009Zc1) obj;
        return this.f19434a == c10009Zc1.f19434a && this.f19435b == c10009Zc1.f19435b;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f19434a) * 31;
        EnumC10941fS0 enumC10941fS0 = this.f19435b;
        return hashCode + (enumC10941fS0 == null ? 0 : enumC10941fS0.hashCode());
    }

    public final String toString() {
        return "ObservabilityConfig(isEnabled=" + this.f19434a + ", logLevel=" + this.f19435b + ')';
    }
}
