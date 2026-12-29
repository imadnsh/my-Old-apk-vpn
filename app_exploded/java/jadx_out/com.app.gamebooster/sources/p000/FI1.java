package p000;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FI1 extends AbstractC8883Eg1 implements Serializable {

    /* renamed from: a */
    public final AbstractC8883Eg1 f4135a;

    public FI1(AbstractC8883Eg1 abstractC8883Eg1) {
        this.f4135a = abstractC8883Eg1;
    }

    @Override // p000.AbstractC8883Eg1
    /* renamed from: a */
    public final AbstractC8883Eg1 mo1940a() {
        return this.f4135a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f4135a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FI1) {
            return this.f4135a.equals(((FI1) obj).f4135a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f4135a.hashCode();
    }

    public final String toString() {
        return this.f4135a + ".reverse()";
    }
}
