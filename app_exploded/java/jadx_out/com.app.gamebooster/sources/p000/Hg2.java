package p000;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Hg2 {

    /* renamed from: a */
    public final Eg2 f5934a;

    /* renamed from: b */
    public final OA0 f5935b;

    public Hg2(Eg2 eg2, OA0 oa0) {
        AbstractC10379bz0.m10865q(eg2, "typeParameter");
        AbstractC10379bz0.m10865q(oa0, ReactProgressBarViewManager.PROP_ATTR);
        this.f5934a = eg2;
        this.f5935b = oa0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Hg2)) {
            return false;
        }
        Hg2 hg2 = (Hg2) obj;
        return AbstractC10379bz0.m10859k(hg2.f5934a, this.f5934a) && AbstractC10379bz0.m10859k(hg2.f5935b, this.f5935b);
    }

    public final int hashCode() {
        int hashCode = this.f5934a.hashCode();
        return this.f5935b.hashCode() + (hashCode * 31) + hashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f5934a + ", typeAttr=" + this.f5935b + ')';
    }
}
