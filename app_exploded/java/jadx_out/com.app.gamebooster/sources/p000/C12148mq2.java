package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: mq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12148mq2 implements Parcelable {
    public static final Parcelable.Creator<C12148mq2> CREATOR = new C13404uZ1(7);

    /* renamed from: a */
    public final int f52771a;

    /* renamed from: b */
    public final int f52772b;

    /* renamed from: c */
    public final int f52773c;

    /* renamed from: d */
    public final int f52774d;

    /* renamed from: e */
    public final int f52775e;

    /* renamed from: f */
    public final int f52776f;

    /* renamed from: g */
    public final int f52777g;

    /* renamed from: h */
    public final int f52778h;

    /* renamed from: i */
    public final List f52779i;

    /* renamed from: j */
    public final String f52780j;

    /* renamed from: k */
    public final boolean f52781k;

    /* renamed from: l */
    public final int f52782l;

    /* renamed from: m */
    public final boolean f52783m;

    /* renamed from: n */
    public final int f52784n;

    /* renamed from: o */
    public final int f52785o;

    /* renamed from: p */
    public final String f52786p;

    public C12148mq2(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ArrayList arrayList, String str, boolean z, int i9, boolean z2, int i10, int i11, String str2) {
        AbstractC10379bz0.m10865q(arrayList, "packages");
        this.f52771a = i;
        this.f52772b = i2;
        this.f52773c = i3;
        this.f52774d = i4;
        this.f52775e = i5;
        this.f52776f = i6;
        this.f52777g = i7;
        this.f52778h = i8;
        this.f52779i = arrayList;
        this.f52780j = str;
        this.f52781k = z;
        this.f52782l = i9;
        this.f52783m = z2;
        this.f52784n = i10;
        this.f52785o = i11;
        this.f52786p = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12148mq2)) {
            return false;
        }
        C12148mq2 c12148mq2 = (C12148mq2) obj;
        return this.f52771a == c12148mq2.f52771a && this.f52772b == c12148mq2.f52772b && this.f52773c == c12148mq2.f52773c && this.f52774d == c12148mq2.f52774d && this.f52775e == c12148mq2.f52775e && this.f52776f == c12148mq2.f52776f && this.f52777g == c12148mq2.f52777g && this.f52778h == c12148mq2.f52778h && AbstractC10379bz0.m10859k(this.f52779i, c12148mq2.f52779i) && AbstractC10379bz0.m10859k(this.f52780j, c12148mq2.f52780j) && this.f52781k == c12148mq2.f52781k && this.f52782l == c12148mq2.f52782l && this.f52783m == c12148mq2.f52783m && this.f52784n == c12148mq2.f52784n && this.f52785o == c12148mq2.f52785o && AbstractC10379bz0.m10859k(this.f52786p, c12148mq2.f52786p);
    }

    public final int hashCode() {
        int m34586d = AbstractC13186t92.m34586d(GD0.m2519a(this.f52778h, GD0.m2519a(this.f52777g, GD0.m2519a(this.f52776f, GD0.m2519a(this.f52775e, GD0.m2519a(this.f52774d, GD0.m2519a(this.f52773c, GD0.m2519a(this.f52772b, Integer.hashCode(this.f52771a) * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f52779i);
        String str = this.f52780j;
        int m2519a = GD0.m2519a(this.f52785o, GD0.m2519a(this.f52784n, AbstractC13186t92.m34587e(GD0.m2519a(this.f52782l, AbstractC13186t92.m34587e((m34586d + (str == null ? 0 : str.hashCode())) * 31, 31, this.f52781k), 31), 31, this.f52783m), 31), 31);
        String str2 = this.f52786p;
        return m2519a + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f52771a, "VpnSessionConfig(finalServerId=", this.f52772b, ", regionId=", ", finalServerContinent=");
        AbstractC0804Lz.m4601r(this.f52773c, this.f52774d, ", pingType=", ", pingExperiments=", m2533o);
        AbstractC0804Lz.m4601r(this.f52775e, this.f52776f, ", pingPackets=", ", simultaneousPing=", m2533o);
        AbstractC0804Lz.m4601r(this.f52777g, this.f52778h, ", appId=", ", packages=", m2533o);
        m2533o.append(this.f52779i);
        m2533o.append(", dnsServers=");
        m2533o.append(this.f52780j);
        m2533o.append(", launcherRulesEnabled=");
        m2533o.append(this.f52781k);
        m2533o.append(", rateLimitPercent=");
        m2533o.append(this.f52782l);
        m2533o.append(", allowMultiBridgeRoute=");
        m2533o.append(this.f52783m);
        m2533o.append(", tcpRoutes=");
        m2533o.append(this.f52784n);
        m2533o.append(", udpRoutes=");
        m2533o.append(this.f52785o);
        m2533o.append(", proxyRules=");
        m2533o.append(this.f52786p);
        m2533o.append(")");
        return m2533o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC10379bz0.m10865q(parcel, "dest");
        parcel.writeInt(this.f52771a);
        parcel.writeInt(this.f52772b);
        parcel.writeInt(this.f52773c);
        parcel.writeInt(this.f52774d);
        parcel.writeInt(this.f52775e);
        parcel.writeInt(this.f52776f);
        parcel.writeInt(this.f52777g);
        parcel.writeInt(this.f52778h);
        parcel.writeStringList(this.f52779i);
        parcel.writeString(this.f52780j);
        parcel.writeInt(this.f52781k ? 1 : 0);
        parcel.writeInt(this.f52782l);
        parcel.writeInt(this.f52783m ? 1 : 0);
        parcel.writeInt(this.f52784n);
        parcel.writeInt(this.f52785o);
        parcel.writeString(this.f52786p);
    }
}
