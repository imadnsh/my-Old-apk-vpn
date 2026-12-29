package p000;

import java.io.Serializable;

/* renamed from: jI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11574jI1 implements Serializable {

    /* renamed from: a */
    public final Object f49919a;

    public /* synthetic */ C11574jI1(Object obj) {
        this.f49919a = obj;
    }

    /* renamed from: a */
    public static final Throwable m31478a(Object obj) {
        if (obj instanceof C11411iI1) {
            return ((C11411iI1) obj).f47040a;
        }
        return null;
    }

    /* renamed from: b */
    public static String m31479b(Object obj) {
        if (obj instanceof C11411iI1) {
            return ((C11411iI1) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11574jI1) {
            return AbstractC10379bz0.m10859k(this.f49919a, ((C11574jI1) obj).f49919a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f49919a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return m31479b(this.f49919a);
    }
}
