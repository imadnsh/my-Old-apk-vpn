package p000;

import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LD0 implements TH0 {

    /* renamed from: c */
    public static final KH0 f8521c = new KH0(IF1.f6249a.mo3768b(LD0.class));

    /* renamed from: a */
    public boolean f8522a;

    /* renamed from: b */
    public final ArrayList f8523b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LD0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.metadata.jvm.internal.JvmTypeExtension");
        LD0 ld0 = (LD0) obj;
        return this.f8522a == ld0.f8522a && AbstractC10379bz0.m10859k(this.f8523b, ld0.f8523b);
    }

    @Override // p000.JH0
    public final KH0 getType() {
        return f8521c;
    }

    public final int hashCode() {
        return this.f8523b.hashCode() + (Boolean.hashCode(this.f8522a) * 31);
    }
}
