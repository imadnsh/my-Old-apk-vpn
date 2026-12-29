package p000;

import android.util.Base64;
import java.util.List;

/* renamed from: Tb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9681Tb0 {

    /* renamed from: a */
    public final String f14828a;

    /* renamed from: b */
    public final String f14829b;

    /* renamed from: c */
    public final String f14830c;

    /* renamed from: d */
    public final List f14831d;

    /* renamed from: e */
    public final String f14832e;

    /* renamed from: f */
    public final String f14833f;

    /* renamed from: g */
    public final String f14834g;

    public C9681Tb0(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f14828a = str;
        str2.getClass();
        this.f14829b = str2;
        this.f14830c = str3;
        list.getClass();
        this.f14831d = list;
        this.f14832e = str4;
        this.f14833f = str5;
        this.f14834g = AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "-", str2, "-", str3), "-", str4, "-", str5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f14828a + ", mProviderPackage: " + this.f14829b + ", mQuery: " + this.f14830c + ", mSystemFont: " + this.f14832e + ", mVariationSettings: " + this.f14833f + ", mCertificates:");
        int i = 0;
        while (true) {
            List list = this.f14831d;
            if (i >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i++;
        }
    }
}
