package p000;

import expo.modules.kotlin.types.ValueOrUndefined;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Il2 implements ValueOrUndefined {

    /* renamed from: a */
    public final Object f6580a;

    public Il2(Object obj) {
        this.f6580a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Il2) && AbstractC10379bz0.m10859k(this.f6580a, ((Il2) obj).f6580a);
    }

    public final int hashCode() {
        Object obj = this.f6580a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return AbstractC9327Mm1.m4810q(this.f6580a, "Value(value=", ")");
    }
}
