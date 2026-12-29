package p000;

import com.safedk.android.internal.C5651d;
import java.util.List;

/* renamed from: oc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12432oc0 implements Comparable {

    /* renamed from: b */
    public static final C12432oc0 f54092b;

    /* renamed from: c */
    public static final C12432oc0 f54093c;

    /* renamed from: d */
    public static final C12432oc0 f54094d;

    /* renamed from: e */
    public static final C12432oc0 f54095e;

    /* renamed from: f */
    public static final C12432oc0 f54096f;

    /* renamed from: g */
    public static final C12432oc0 f54097g;

    /* renamed from: h */
    public static final List f54098h;

    /* renamed from: a */
    public final int f54099a;

    static {
        C12432oc0 c12432oc0 = new C12432oc0(100);
        C12432oc0 c12432oc02 = new C12432oc0(200);
        C12432oc0 c12432oc03 = new C12432oc0(C5651d.f40912a);
        C12432oc0 c12432oc04 = new C12432oc0(400);
        f54092b = c12432oc04;
        C12432oc0 c12432oc05 = new C12432oc0(500);
        f54093c = c12432oc05;
        C12432oc0 c12432oc06 = new C12432oc0(600);
        f54094d = c12432oc06;
        C12432oc0 c12432oc07 = new C12432oc0(700);
        C12432oc0 c12432oc08 = new C12432oc0(800);
        C12432oc0 c12432oc09 = new C12432oc0(900);
        f54095e = c12432oc04;
        f54096f = c12432oc05;
        f54097g = c12432oc07;
        f54098h = Uv2.m7484S(c12432oc0, c12432oc02, c12432oc03, c12432oc04, c12432oc05, c12432oc06, c12432oc07, c12432oc08, c12432oc09);
    }

    public C12432oc0(int i) {
        this.f54099a = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        AbstractC13308tw0.m34767a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C12432oc0 c12432oc0) {
        return AbstractC10379bz0.m10869u(this.f54099a, c12432oc0.f54099a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12432oc0) {
            return this.f54099a == ((C12432oc0) obj).f54099a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f54099a;
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("FontWeight(weight="), this.f54099a, ')');
    }
}
