package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.safedk.android.analytics.brandsafety.C5573c;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p000.AbstractC8207tz;
import p000.C10381bz2;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C12655pv2;
import p000.C7876pE;
import p000.C8087sD;
import p000.C8093sJ;
import p000.Zu2;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class WorkManagerUtil extends zzbn {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    private static void zza(Context context) {
        try {
            Zu2.m9093f(context.getApplicationContext(), new C8087sD(new C10381bz2(15)));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zze(IObjectWrapper iObjectWrapper, String str, String str2) {
        return zzg(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final void zzf(IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zza(context);
        try {
            Zu2 m9092e = Zu2.m9092e(context);
            m9092e.m9094c("offline_ping_sender_work");
            C7876pE c7876pE = new C7876pE(2, false, false, false, false, -1L, -1L, AbstractC8207tz.m34829y1(new LinkedHashSet()));
            C10647df1 c10647df1 = new C10647df1(OfflinePingSender.class);
            ((C12655pv2) c10647df1.f16771c).f55196j = c7876pE;
            ((LinkedHashSet) c10647df1.f16772d).add("offline_ping_sender_work");
            m9092e.m10457a((C10810ef1) c10647df1.m7862b());
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to instantiate WorkManager.", e);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zzg(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zza(context);
        C7876pE c7876pE = new C7876pE(2, false, false, false, false, -1L, -1L, AbstractC8207tz.m34829y1(new LinkedHashSet()));
        HashMap hashMap = new HashMap();
        hashMap.put("uri", zzaVar.zza);
        hashMap.put("gws_query_id", zzaVar.zzb);
        hashMap.put(C5573c.f39130h, zzaVar.zzc);
        C8093sJ c8093sJ = new C8093sJ(hashMap);
        C8093sJ.m34212e(c8093sJ);
        C10647df1 c10647df1 = new C10647df1(OfflineNotificationPoster.class);
        ((C12655pv2) c10647df1.f16771c).f55196j = c7876pE;
        C10647df1 c10647df12 = (C10647df1) c10647df1.m7867h(c8093sJ);
        ((LinkedHashSet) c10647df12.f16772d).add("offline_notification_work");
        try {
            Zu2.m9092e(context).m10457a((C10810ef1) c10647df12.m7862b());
            return true;
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to instantiate WorkManager.", e);
            return false;
        }
    }
}
