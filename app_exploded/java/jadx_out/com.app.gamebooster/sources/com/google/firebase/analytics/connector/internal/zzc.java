package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjo;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import p000.AbstractC12315ns0;
import p000.AbstractC13622vs0;
import p000.AbstractC6490eM;
import p000.C11500is0;
import p000.C11663js0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzc {
    public static final /* synthetic */ int zza = 0;
    private static final AbstractC13622vs0 zzb;
    private static final AbstractC12315ns0 zzc;
    private static final AbstractC12315ns0 zzd;
    private static final AbstractC12315ns0 zze;
    private static final AbstractC12315ns0 zzf;
    private static final AbstractC12315ns0 zzg;

    static {
        String[] strArr = {"_ac", FirebaseAnalytics.Event.CAMPAIGN_DETAILS, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"};
        int i = AbstractC13622vs0.f59376c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(strArr, 0, objArr, 6, 9);
        zzb = AbstractC13622vs0.m35232n(15, objArr);
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        AbstractC6490eM.m29074m(7, objArr2);
        zzc = AbstractC12315ns0.m32840m(7, objArr2);
        Object[] objArr3 = {"auto", PangleCreativeInfo.f40277a, "am"};
        AbstractC6490eM.m29074m(3, objArr3);
        zzd = AbstractC12315ns0.m32840m(3, objArr3);
        zze = AbstractC12315ns0.m32847v("_r", "_dbg");
        C11500is0 c11500is0 = new C11500is0(4);
        c11500is0.m29209b(zzjo.zza);
        c11500is0.m29209b(zzjo.zzb);
        zzf = c11500is0.m31341g();
        zzg = AbstractC12315ns0.m32847v("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean zza(String str) {
        return !zzd.contains(str);
    }

    public static boolean zzb(String str, Bundle bundle) {
        if (zzc.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        AbstractC12315ns0 abstractC12315ns0 = zze;
        int size = abstractC12315ns0.size();
        int i = 0;
        while (i < size) {
            boolean containsKey = bundle.containsKey((String) abstractC12315ns0.get(i));
            i++;
            if (containsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzc(String str) {
        return !zzb.contains(str);
    }

    public static boolean zzd(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals(FirebaseABTesting.OriginService.REMOTE_CONFIG);
        }
        if (Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION.equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (zzf.contains(str2)) {
            return false;
        }
        AbstractC12315ns0 abstractC12315ns0 = zzg;
        int size = abstractC12315ns0.size();
        int i = 0;
        while (i < size) {
            boolean matches = str2.matches((String) abstractC12315ns0.get(i));
            i++;
            if (matches) {
                return false;
            }
        }
        return true;
    }

    public static boolean zze(String str, String str2, Bundle bundle) {
        char c;
        if (!Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2)) {
            return true;
        }
        if (!zza(str) || bundle == null) {
            return false;
        }
        AbstractC12315ns0 abstractC12315ns0 = zze;
        int size = abstractC12315ns0.size();
        int i = 0;
        while (i < size) {
            boolean containsKey = bundle.containsKey((String) abstractC12315ns0.get(i));
            i++;
            if (containsKey) {
                return false;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode == 101200) {
            if (str.equals("fcm")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 101230) {
            if (hashCode == 3142703 && str.equals("fiam")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("fdl")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (c == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (c != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }
}
