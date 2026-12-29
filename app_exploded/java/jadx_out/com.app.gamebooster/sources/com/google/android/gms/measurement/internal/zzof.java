package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzabw;
import com.google.android.gms.internal.measurement.zzabx;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.Map;
import p000.AbstractC12315ns0;
import p000.AbstractC12970rs0;
import p000.AbstractC13622vs0;
import p000.C11896lG1;
import p000.C12807qs0;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzof {
    static final AbstractC12315ns0 zza = AbstractC12315ns0.m32848w("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    public static final /* synthetic */ int zzb = 0;

    public static String zza(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static int zzb(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public static final boolean zzc(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        int i6;
        int i7;
        AbstractC13622vs0 abstractC13622vs02;
        String str4;
        zzoe zzoeVar;
        char c;
        int zze = zze(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (zze > 0) {
            i7 = i3;
            if (i7 == 1) {
                i6 = i2;
                if (i6 != 1) {
                    i7 = 1;
                } else {
                    i6 = 1;
                    i7 = 1;
                }
            } else {
                i6 = i2;
            }
            cArr[zze] = '2';
        } else {
            i6 = i2;
            i7 = i3;
        }
        if (zzi(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i5, str, str2, str3, z, z2, true) == zzabx.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            int i8 = i5;
            if (zzabwVar == zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                abstractC13622vs02 = abstractC13622vs0;
                str4 = str;
                if (i8 == 1) {
                    if (abstractC13622vs02.contains(str4)) {
                        if (zze > 0 && cArr[zze] != '2') {
                            cArr[zze] = '1';
                        }
                        return true;
                    }
                    i8 = 1;
                }
            } else {
                abstractC13622vs02 = abstractC13622vs0;
                str4 = str;
            }
            if (abstractC12970rs0.containsKey(zzabwVar) && (zzoeVar = (zzoe) abstractC12970rs0.get(zzabwVar)) != null) {
                int ordinal = zzoeVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            return zzi(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true) == zzabx.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? zzh(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true) : zzg(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true);
                        }
                        if (ordinal == 3) {
                            return zzi(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs02, cArr, i, i6, i7, i4, i8, str4, str2, str3, z, z2, true) == zzabx.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? zzg(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true) : zzh(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true);
                        }
                    } else if (zzi(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true) != zzabx.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return zzh(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true);
                    }
                } else if (zzi(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true) != zzabx.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return zzg(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i6, i7, i4, i8, str, str2, str3, z, z2, true);
                }
                c = '8';
            }
            c = '0';
        }
        if (zze <= 0 || cArr[zze] == '2') {
            return false;
        }
        cArr[zze] = c;
        return false;
    }

    public static final Map zzd(AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (!z3) {
            return C11896lG1.f51448g;
        }
        zzabw zzabwVar = zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        zzabx zzabxVar = (zzabx) abstractC12970rs02.get(zzabwVar);
        zzabw zzabwVar2 = zzabw.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        zzabx zzabxVar2 = (zzabx) abstractC12970rs02.get(zzabwVar2);
        zzabw zzabwVar3 = zzabw.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        zzabx zzabxVar3 = (zzabx) abstractC12970rs02.get(zzabwVar3);
        zzabw zzabwVar4 = zzabw.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zzabx zzabxVar4 = (zzabx) abstractC12970rs02.get(zzabwVar4);
        C12807qs0 m33975a = AbstractC12970rs0.m33975a();
        m33975a.m33705b("Version", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
        m33975a.m33705b("VendorConsent", true != z ? "0" : "1");
        m33975a.m33705b("VendorLegitimateInterest", true != z2 ? "0" : "1");
        m33975a.m33705b("gdprApplies", i3 != 1 ? "0" : "1");
        m33975a.m33705b("EnableAdvertiserConsentMode", i2 != 1 ? "0" : "1");
        m33975a.m33705b("PolicyVersion", String.valueOf(i4));
        m33975a.m33705b("CmpSdkID", String.valueOf(i));
        m33975a.m33705b("PurposeOneTreatment", i5 != 1 ? "0" : "1");
        m33975a.m33705b("PublisherCC", str);
        m33975a.m33705b("PublisherRestrictions1", String.valueOf(zzabxVar != null ? zzabxVar.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        m33975a.m33705b("PublisherRestrictions3", String.valueOf(zzabxVar2 != null ? zzabxVar2.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        m33975a.m33705b("PublisherRestrictions4", String.valueOf(zzabxVar3 != null ? zzabxVar3.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        m33975a.m33705b("PublisherRestrictions7", String.valueOf(zzabxVar4 != null ? zzabxVar4.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        String zzf = zzf(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        String zzf2 = zzf(zzabwVar2, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        String zzf3 = zzf(zzabwVar3, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        String zzf4 = zzf(zzabwVar4, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        Cg2.m1352x("Purpose1", zzf);
        Cg2.m1352x("Purpose3", zzf2);
        Cg2.m1352x("Purpose4", zzf3);
        Cg2.m1352x("Purpose7", zzf4);
        m33975a.m33706c(C11896lG1.m32185f(4, new Object[]{"Purpose1", zzf, "Purpose3", zzf2, "Purpose4", zzf3, "Purpose7", zzf4}, null).entrySet());
        String str4 = true != zzc(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? "0" : "1";
        String str5 = true != zzc(zzabwVar2, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? "0" : "1";
        String str6 = true != zzc(zzabwVar3, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? "0" : "1";
        String str7 = true != zzc(zzabwVar4, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? "0" : "1";
        m33975a.m33706c(C11896lG1.m32185f(5, new Object[]{"AuthorizePurpose1", str4, "AuthorizePurpose3", str5, "AuthorizePurpose4", str6, "AuthorizePurpose7", str7, "PurposeDiagnostics", new String(cArr)}, null).entrySet());
        return m33975a.m33704a(true);
    }

    private static final int zze(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzabwVar == zzabw.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String zzf(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        String str4 = "0";
        String valueOf = (TextUtils.isEmpty(str2) || str2.length() < zzabwVar.zza()) ? "0" : String.valueOf(str2.charAt(zzabwVar.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzabwVar.zza()) {
            str4 = String.valueOf(str3.charAt(zzabwVar.zza() - 1));
        }
        return String.valueOf(valueOf).concat(String.valueOf(str4));
    }

    private static final boolean zzg(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int zze = zze(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (!z) {
            c = '4';
        } else {
            if (str2.length() >= zzabwVar.zza()) {
                char charAt = str2.charAt(zzabwVar.zza() - 1);
                boolean z4 = charAt == '1';
                if (zze > 0 && cArr[zze] != '2') {
                    cArr[zze] = charAt != '1' ? '6' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (zze > 0 && cArr[zze] != '2') {
            cArr[zze] = c;
        }
        return false;
    }

    private static final boolean zzh(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int zze = zze(zzabwVar, abstractC12970rs0, abstractC12970rs02, abstractC13622vs0, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (!z2) {
            c = '5';
        } else {
            if (str3.length() >= zzabwVar.zza()) {
                char charAt = str3.charAt(zzabwVar.zza() - 1);
                boolean z4 = charAt == '1';
                if (zze > 0 && cArr[zze] != '2') {
                    cArr[zze] = charAt != '1' ? '7' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (zze > 0 && cArr[zze] != '2') {
            cArr[zze] = c;
        }
        return false;
    }

    private static final zzabx zzi(zzabw zzabwVar, AbstractC12970rs0 abstractC12970rs0, AbstractC12970rs0 abstractC12970rs02, AbstractC13622vs0 abstractC13622vs0, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        Object obj = zzabx.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = abstractC12970rs02.get(zzabwVar);
        if (obj2 != null) {
            obj = obj2;
        }
        return (zzabx) obj;
    }
}
