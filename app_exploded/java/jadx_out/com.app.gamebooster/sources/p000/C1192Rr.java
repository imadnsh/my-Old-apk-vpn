package p000;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: Rr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1192Rr extends AbstractC8883Eg1 implements Serializable {

    /* renamed from: a */
    public final InterfaceC8824De0 f13386a;

    /* renamed from: b */
    public final AbstractC8883Eg1 f13387b;

    public C1192Rr(InterfaceC8824De0 interfaceC8824De0, AbstractC8883Eg1 abstractC8883Eg1) {
        this.f13386a = interfaceC8824De0;
        this.f13387b = abstractC8883Eg1;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InterfaceC8824De0 interfaceC8824De0 = this.f13386a;
        return this.f13387b.compare(interfaceC8824De0.apply(obj), interfaceC8824De0.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1192Rr) {
            C1192Rr c1192Rr = (C1192Rr) obj;
            if (this.f13386a.equals(c1192Rr.f13386a) && this.f13387b.equals(c1192Rr.f13387b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13386a, this.f13387b});
    }

    public final String toString() {
        return this.f13387b + ".onResultOf(" + this.f13386a + ")";
    }
}
