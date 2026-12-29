package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.sentry.android.core.AbstractC6925S;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdp extends zzeo {
    final /* synthetic */ Context zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ zzez zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdp(zzez zzezVar, Context context, Bundle bundle) {
        super(zzezVar, true);
        this.zza = context;
        this.zzb = bundle;
        Objects.requireNonNull(zzezVar);
        this.zzc = zzezVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzeo
    public final void zza() {
        try {
            Context context = this.zza;
            Preconditions.checkNotNull(context);
            com.google.firebase.analytics.zzg.zza().zzb();
            String zza = com.google.android.gms.measurement.internal.zzhu.zza(context);
            Preconditions.checkNotNull(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(zza)) {
                zza = com.google.android.gms.measurement.internal.zzhu.zza(context);
            }
            Boolean zzc = com.google.android.gms.measurement.internal.zzhu.zzc("google_analytics_force_disable_updates", resources, zza);
            zzez zzezVar = this.zzc;
            zzezVar.zzT(zzezVar.zzc(context, zzc == null || !zzc.booleanValue()));
            if (zzezVar.zzS() == null) {
                AbstractC6925S.m30769z(zzezVar.zzQ(), "Failed to connect to measurement client.");
                return;
            }
            int localVersion = DynamiteModule.getLocalVersion(context, ModuleDescriptor.MODULE_ID);
            int remoteVersion = DynamiteModule.getRemoteVersion(context, ModuleDescriptor.MODULE_ID);
            int max = Math.max(localVersion, remoteVersion);
            boolean z = Boolean.TRUE.equals(zzc) || remoteVersion < localVersion;
            long j = max;
            zzezVar.zzU(j);
            zzdb zzdbVar = new zzdb(161000L, j, z, this.zzb, com.google.android.gms.measurement.internal.zzhu.zza(context));
            if (zzezVar.zzO()) {
                ((zzcp) Preconditions.checkNotNull(zzezVar.zzS())).initializeWithElapsedTime(ObjectWrapper.wrap(context), zzdbVar, this.zzi, this.zzj);
            } else {
                ((zzcp) Preconditions.checkNotNull(zzezVar.zzS())).initialize(ObjectWrapper.wrap(context), zzdbVar, this.zzi);
            }
        } catch (Exception e) {
            this.zzc.zzN(e, true, false);
        }
    }
}
