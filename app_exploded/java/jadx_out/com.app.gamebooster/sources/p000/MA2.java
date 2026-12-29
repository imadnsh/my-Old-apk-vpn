package p000;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzear;
import com.google.android.gms.internal.ads.zzeh;
import com.google.android.gms.internal.consent_sdk.zzpv;
import com.google.android.gms.internal.measurement.zzada;
import com.google.android.gms.internal.measurement.zzbk;
import com.google.android.gms.internal.measurement.zzh;
import com.google.android.gms.internal.play_billing.zzep;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4070;
import com.ironsource.sdk.utils.Logger;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class MA2 {
    /* renamed from: a */
    public static int m4652a(int i, int i2) {
        return String.valueOf(i).length() + i2;
    }

    /* renamed from: b */
    public static int m4653b(int i, int i2, int i3) {
        return zzada.zzE(i) + i2 + i3;
    }

    /* renamed from: c */
    public static int m4654c(int i, int i2, int i3, int i4) {
        return zzada.zzE(i) + i2 + i3 + i4;
    }

    /* renamed from: d */
    public static int m4655d(int i, int i2, int i3, int i4, int i5) {
        return Math.max(((i * i2) / i3) + i4, i5);
    }

    /* renamed from: e */
    public static int m4656e(int i, int i2, String str) {
        return str.length() + i + i2;
    }

    /* renamed from: f */
    public static int m4657f(int i, String str) {
        return String.valueOf(str).length() + i;
    }

    /* renamed from: g */
    public static Bundle m4658g(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    /* renamed from: h */
    public static IObjectWrapper m4659h(Parcel parcel) {
        IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return asInterface;
    }

    /* renamed from: i */
    public static Object m4660i(zzbk zzbkVar, int i, List list, int i2) {
        zzh.zza(zzbkVar.name(), i, list);
        return list.get(i2);
    }

    /* renamed from: j */
    public static String m4661j(long j, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(j);
        return sb.toString();
    }

    /* renamed from: k */
    public static String m4662k(String str, String str2, String str3) {
        return AbstractC4070.m20645(str, str2, new StringBuilder(), str3);
    }

    /* renamed from: l */
    public static void m4663l(int i, String str, int i2, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        zzeh.zzc(str2, sb.toString());
    }

    /* renamed from: m */
    public static void m4664m(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
    }

    /* renamed from: n */
    public static void m4665n(String str, zzear zzearVar) {
        zzearVar.zzf(str, zzt.zzk().currentTimeMillis());
    }

    /* renamed from: o */
    public static void m4666o(String str, String str2, String str3) {
        zzeh.zzc(str3, str2.concat(String.valueOf(str)));
    }

    /* renamed from: p */
    public static void m4667p(String str, String str2, String str3, String str4) {
        Logger.m24169i(str4, str + str2 + str3);
    }

    /* renamed from: q */
    public static void m4668q(String str, String str2, StringBuilder sb, String str3) {
        sb.append(str);
        sb.append(StringFog.decrypt(str2, str3));
    }

    /* renamed from: r */
    public static void m4669r(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        zzeh.zzc(str2, sb.toString());
    }

    /* renamed from: s */
    public static int m4670s(int i, int i2, int i3) {
        return zzep.zzC(i) + i2 + i3;
    }

    /* renamed from: t */
    public static int m4671t(int i, int i2, int i3, int i4) {
        return ((i + i2) - i3) + i4;
    }

    /* renamed from: u */
    public static int m4672u(int i, int i2, int i3, int i4, int i5) {
        return i + i2 + i3 + i4 + i5;
    }

    /* renamed from: v */
    public static int m4673v(int i, int i2, int i3) {
        int i4 = i / i2;
        return i4 + i4 + i3;
    }

    /* renamed from: w */
    public static int m4674w(int i, int i2, int i3) {
        return zzpv.zzC(i) + i2 + i3;
    }
}
