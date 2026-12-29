package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzems implements zzemt {
    public static /* synthetic */ zzemy zzk(String str, String str2, String str3, zzemu zzemuVar, String str4, WebView webView, String str5, String str6, zzemv zzemvVar) {
        zzfww zza = zzfww.zza("Google", str2);
        zzfwv zzn = zzn("javascript");
        zzfwo zzp = zzp(zzemuVar.toString());
        zzfwv zzfwvVar = zzfwv.NONE;
        if (zzn == zzfwvVar) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzp == null) {
            String concat = "Omid html session error; Unable to parse creative type: ".concat(zzemuVar.toString());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
            return null;
        }
        zzfwv zzn2 = zzn(str4);
        if (zzp != zzfwo.VIDEO || zzn2 != zzfwvVar) {
            zzfwi zza2 = zzfwi.zza(zza, webView, str5, "");
            return new zzemy(zzfwg.zze(zzfwh.zza(zzp, zzo(zzemvVar.toString()), zzn, zzn2, true), zza2), zza2);
        }
        String valueOf = String.valueOf(str4);
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid html session error; Video events owner unknown for video creative: ".concat(valueOf));
        return null;
    }

    public static /* synthetic */ zzemy zzl(String str, String str2, String str3, String str4, zzemu zzemuVar, WebView webView, String str5, String str6, zzemv zzemvVar) {
        zzfww zza = zzfww.zza(str, str2);
        zzfwv zzn = zzn("javascript");
        zzfwv zzn2 = zzn(str4);
        zzfwo zzp = zzp(zzemuVar.toString());
        zzfwv zzfwvVar = zzfwv.NONE;
        if (zzn == zzfwvVar) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzp == null) {
            String concat = "Omid js session error; Unable to parse creative type: ".concat(zzemuVar.toString());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
            return null;
        }
        if (zzp != zzfwo.VIDEO || zzn2 != zzfwvVar) {
            zzfwi zzb = zzfwi.zzb(zza, webView, str5, "");
            return new zzemy(zzfwg.zze(zzfwh.zza(zzp, zzo(zzemvVar.toString()), zzn, zzn2, true), zzb), zzb);
        }
        String valueOf = String.valueOf(str4);
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid js session error; Video events owner unknown for video creative: ".concat(valueOf));
        return null;
    }

    public static final zzemy zzm(final String str, final WebView webView, String str2, String str3, final String str4, String str5, final zzemv zzemvVar, final zzemu zzemuVar, final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() || !zzfwd.zzb()) {
            return null;
        }
        final String str7 = "javascript";
        final String str8 = "Google";
        final String str9 = "";
        return (zzemy) zzq(new zzemr(str8, str, str7, zzemuVar, str4, webView, str6, str9, zzemvVar) { // from class: com.google.android.gms.internal.ads.zzemi
            private final /* synthetic */ String zzb;
            private final /* synthetic */ zzemu zzd;
            private final /* synthetic */ String zze;
            private final /* synthetic */ WebView zzf;
            private final /* synthetic */ String zzg;
            private final /* synthetic */ zzemv zzi;
            private final /* synthetic */ String zza = "Google";
            private final /* synthetic */ String zzc = "javascript";
            private final /* synthetic */ String zzh = "";

            {
                this.zzb = str;
                this.zzd = zzemuVar;
                this.zze = str4;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzemvVar;
            }

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                return zzems.zzk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    private static zzfwv zzn(String str) {
        return "native".equals(str) ? zzfwv.NATIVE : "javascript".equals(str) ? zzfwv.JAVASCRIPT : zzfwv.NONE;
    }

    private static zzfwr zzo(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1104128070) {
            if (str.equals("beginToRender")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 1318088141) {
            if (hashCode == 1988248512 && str.equals("onePixel")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("definedByJavascript")) {
                c = 1;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? zzfwr.UNSPECIFIED : zzfwr.ONE_PIXEL : zzfwr.DEFINED_BY_JAVASCRIPT : zzfwr.BEGIN_TO_RENDER;
    }

    private static zzfwo zzp(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 112202875) {
            if (hashCode == 714893483 && str.equals("nativeDisplay")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("video")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            return zzfwo.HTML_DISPLAY;
        }
        if (c == 1) {
            return zzfwo.NATIVE_DISPLAY;
        }
        if (c != 2) {
            return null;
        }
        return zzfwo.VIDEO;
    }

    private static final Object zzq(zzemr zzemrVar) {
        try {
            return zzemrVar.zza();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "omid exception");
            return null;
        }
    }

    private static final void zzr(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "omid exception");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final boolean zza(final Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
            Boolean bool = (Boolean) zzq(new zzemr() { // from class: com.google.android.gms.internal.ads.zzemq
                @Override // com.google.android.gms.internal.ads.zzemr
                public final /* synthetic */ Object zza() {
                    if (zzfwd.zzb()) {
                        return Boolean.TRUE;
                    }
                    zzfwd.zza(context);
                    return Boolean.valueOf(zzfwd.zzb());
                }
            });
            return bool != null && bool.booleanValue();
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid flag is disabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final String zzb(Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
            return (String) zzq(zzemh.zza);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final zzemy zzc(final String str, final WebView webView, String str2, String str3, final String str4, final String str5, final zzemv zzemvVar, final zzemu zzemuVar, final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() || !zzfwd.zzb()) {
            return null;
        }
        final String str7 = "";
        final String str8 = "javascript";
        return (zzemy) zzq(new zzemr(str5, str, str8, str4, zzemuVar, webView, str6, str7, zzemvVar) { // from class: com.google.android.gms.internal.ads.zzemj
            private final /* synthetic */ String zza;
            private final /* synthetic */ String zzb;
            private final /* synthetic */ String zzd;
            private final /* synthetic */ zzemu zze;
            private final /* synthetic */ WebView zzf;
            private final /* synthetic */ String zzg;
            private final /* synthetic */ zzemv zzi;
            private final /* synthetic */ String zzc = "javascript";
            private final /* synthetic */ String zzh = "";

            {
                this.zzd = str4;
                this.zze = zzemuVar;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzemvVar;
            }

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                return zzems.zzl(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzd(final zzfwg zzfwgVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
            Objects.requireNonNull(zzfwgVar);
            zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfwg.this.zza();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zze(final zzfwg zzfwgVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwg.this.zzc();
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzf(final zzfwg zzfwgVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeml
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwg.this.zzd(view, zzfwq.NOT_VISIBLE, "Ad overlay");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzg(final zzfwg zzfwgVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwg.this.zzb(view);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final zzfwu zzh(final VersionInfoParcel versionInfoParcel, final WebView webView, boolean z) {
        final boolean z2 = true;
        return (zzfwu) zzq(new zzemr(webView, z2) { // from class: com.google.android.gms.internal.ads.zzemn
            private final /* synthetic */ WebView zzb;

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                VersionInfoParcel versionInfoParcel2 = VersionInfoParcel.this;
                int i = versionInfoParcel2.buddyApkVersion;
                int i2 = versionInfoParcel2.clientJarVersion;
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
                sb.append(i);
                sb.append(".");
                sb.append(i2);
                return zzfwu.zza(zzfww.zza("Google", sb.toString()), this.zzb, true);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzi(final zzfwu zzfwuVar, final zzfwt zzfwtVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemo
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfwu.this.zzb(zzfwtVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzj(final zzfwu zzfwuVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfwu.this.zzd(view, zzfwq.NOT_VISIBLE, "Ad overlay");
            }
        });
    }
}
