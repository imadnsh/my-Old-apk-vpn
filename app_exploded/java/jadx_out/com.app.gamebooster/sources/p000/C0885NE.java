package p000;

import com.ironsource.C5126m4;

/* renamed from: NE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0885NE {

    /* renamed from: a */
    public final C0187Cq f9989a;

    /* renamed from: b */
    public final C7770nu f9990b;

    public C0885NE(C0187Cq c0187Cq, C7770nu c7770nu) {
        this.f9989a = c0187Cq;
        this.f9990b = c7770nu;
    }

    public final String toString() {
        String str;
        C7770nu c7770nu = this.f9990b;
        C0952OG c0952og = (C0952OG) c7770nu.f53604e.get(C0952OG.f10768b);
        String str2 = c0952og != null ? c0952og.f10769a : null;
        StringBuilder sb = new StringBuilder("Request@");
        int hashCode = hashCode();
        AbstractC10379bz0.m10867s(16);
        String num = Integer.toString(hashCode, 16);
        AbstractC10379bz0.m10864p(num, "toString(...)");
        sb.append(num);
        if (str2 == null || (str = AbstractC8323vk.m35203n(C5126m4.j.f36037d, str2, "](")) == null) {
            str = "(";
        }
        sb.append(str);
        sb.append("currentBounds()=");
        sb.append(this.f9989a.invoke());
        sb.append(", continuation=");
        sb.append(c7770nu);
        sb.append(')');
        return sb.toString();
    }
}
