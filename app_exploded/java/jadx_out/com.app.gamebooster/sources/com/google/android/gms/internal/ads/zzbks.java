package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.media3.common.C1848C;
import java.util.List;
import p000.AbstractC0411GI;
import p000.AbstractServiceConnectionC1087QI;
import p000.C1155RI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbks {
    private C1155RI zza;
    private AbstractC0411GI zzb;
    private AbstractServiceConnectionC1087QI zzc;
    private zzbkr zzd;

    public static boolean zza(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
            if (queryIntentActivities != null && resolveActivity != null) {
                for (int i = 0; i < queryIntentActivities.size(); i++) {
                    if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i).activityInfo.name)) {
                        return resolveActivity.activityInfo.packageName.equals(zzipv.zza(context));
                    }
                }
            }
        }
        return false;
    }

    public final void zzb(Activity activity) {
        AbstractServiceConnectionC1087QI abstractServiceConnectionC1087QI = this.zzc;
        if (abstractServiceConnectionC1087QI == null) {
            return;
        }
        activity.unbindService(abstractServiceConnectionC1087QI);
        this.zzb = null;
        this.zza = null;
        this.zzc = null;
    }

    public final C1155RI zzc() {
        AbstractC0411GI abstractC0411GI = this.zzb;
        if (abstractC0411GI == null) {
            this.zza = null;
        } else if (this.zza == null) {
            this.zza = abstractC0411GI.m2546c(null);
        }
        return this.zza;
    }

    public final void zzd(zzbkr zzbkrVar) {
        this.zzd = zzbkrVar;
    }

    public final void zze(Activity activity) {
        String zza;
        if (this.zzb == null && (zza = zzipv.zza(activity)) != null) {
            zzipw zzipwVar = new zzipw(this);
            this.zzc = zzipwVar;
            AbstractC0411GI.m2544a(activity, zza, zzipwVar);
        }
    }

    public final void zzf(AbstractC0411GI abstractC0411GI) {
        this.zzb = abstractC0411GI;
        abstractC0411GI.m2547d();
        zzbkr zzbkrVar = this.zzd;
        if (zzbkrVar != null) {
            zzbkrVar.zza();
        }
    }

    public final void zzg() {
        this.zzb = null;
        this.zza = null;
    }
}
