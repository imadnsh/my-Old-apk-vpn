package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbwc;
import com.google.android.gms.internal.ads.zzbzy;
import com.safedk.android.analytics.brandsafety.C5573c;
import p000.AP0;
import p000.C13872xP0;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class OfflineNotificationPoster extends Worker {
    private final zzbzy zza;

    public OfflineNotificationPoster(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.zza = zzay.zzb().zzj(context, new zzbwc());
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        try {
            this.zza.zzj(ObjectWrapper.wrap(getApplicationContext()), new zza(getInputData().m34215d("uri"), getInputData().m34215d("gws_query_id"), getInputData().m34215d(C5573c.f39130h)));
            return AP0.m171a();
        } catch (RemoteException unused) {
            return new C13872xP0();
        }
    }
}
