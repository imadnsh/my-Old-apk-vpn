package p000;

import java.util.ArrayList;

/* renamed from: fH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10919fH0 extends AbstractC13693wH0 {

    /* renamed from: a */
    public final ArrayList f44862a;

    public C10919fH0(ArrayList arrayList) {
        this.f44862a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10919fH0) && this.f44862a.equals(((C10919fH0) obj).f44862a);
    }

    public final int hashCode() {
        return this.f44862a.hashCode();
    }

    public final String toString() {
        return "ArrayValue(" + this.f44862a + ')';
    }
}
