package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.internal.ads.zzbkr;
import com.google.android.gms.internal.ads.zzbks;
import com.google.android.gms.internal.ads.zzipv;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.Objects;
import p000.C0954OI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzk implements zzbkr {
    final /* synthetic */ zzbks zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ Uri zzd;

    public zzk(zzs zzsVar, zzbks zzbksVar, Bundle bundle, Context context, Uri uri) {
        this.zza = zzbksVar;
        this.zzb = bundle;
        this.zzc = context;
        this.zzd = uri;
        Objects.requireNonNull(zzsVar);
    }

    /* renamed from: safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91 */
    public static void m16302x5025ccdc(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, C5666h.f41169h);
        p0.launchUrl(p1, p2);
    }

    @Override // com.google.android.gms.internal.ads.zzbkr
    public final void zza() {
        zzbks zzbksVar = this.zza;
        C0954OI c0954oi = new C0954OI(zzbksVar.zzc());
        zzs.zzai(c0954oi, this.zzb);
        CustomTabsIntent m5191a = c0954oi.m5191a();
        Intent intent = m5191a.intent;
        Context context = this.zzc;
        intent.setPackage(zzipv.zza(context));
        m16302x5025ccdc(m5191a, context, this.zzd);
        zzbksVar.zzb((Activity) context);
    }
}
