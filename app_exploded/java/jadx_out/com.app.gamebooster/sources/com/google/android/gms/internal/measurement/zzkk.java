package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Pair;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.safedk.android.analytics.brandsafety.C5626m;
import p000.EnumC1490WT;

@ShowFirstParty
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzkk extends GoogleApi {
    public static final /* synthetic */ int zza = 0;

    static {
        Pair.create(zzkm.zza(0L), Tasks.forResult(null));
    }

    public zzkk(Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) zzjx.zza, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public final Task zza(final String str, int i, final String[] strArr, byte[] bArr) {
        final int i2 = 0;
        final byte[] bArr2 = null;
        return doRead(TaskApiCall.builder().run(new RemoteCall(str, i2, strArr, bArr2) { // from class: com.google.android.gms.internal.measurement.zzki
            private final /* synthetic */ String zza;
            private final /* synthetic */ String[] zzb;

            {
                this.zzb = strArr;
            }

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                int i3 = zzkk.zza;
                zzkj zzkjVar = new zzkj((TaskCompletionSource) obj2, null);
                ((zzkt) ((zzku) obj).getService()).zze(zzkjVar, this.zza, 0, this.zzb, null);
            }
        }).build());
    }

    public final Task zzb(final String str, String str2, String str3) {
        final String str4 = null;
        final String str5 = "";
        return doRead(TaskApiCall.builder().run(new RemoteCall(str, str5, str4) { // from class: com.google.android.gms.internal.measurement.zzkb
            private final /* synthetic */ String zza;
            private final /* synthetic */ String zzb = "";

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                int i = zzkk.zza;
                ((zzkt) ((zzku) obj).getService()).zzf(new zzkj((TaskCompletionSource) obj2, null), this.zza, this.zzb, null);
            }
        }).build());
    }

    public final Task zzc(final String str) {
        return doRead(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.measurement.zzkc
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                int i = zzkk.zza;
                ((zzkt) ((zzku) obj).getService()).zzg(new zzkj((TaskCompletionSource) obj2, null), str);
            }
        }).build());
    }

    public final Task zzd(final zzme zzmeVar) {
        zzmeVar.getClass();
        return doRead(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.measurement.zzkd
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                int i = zzkk.zza;
                ((zzkt) ((zzku) obj).getService()).zzh(new zzkj((TaskCompletionSource) obj2, null), zzme.this.zzcd());
            }
        }).setFeatures(zzjn.zza).setAutoResolveMissingFeatures(false).build()).continueWithTask(EnumC1490WT.f16950a, new Continuation() { // from class: com.google.android.gms.internal.measurement.zzke
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                boolean z = task.getException() instanceof UnsupportedApiCallException;
                zzme zzmeVar2 = zzmeVar;
                zzkk zzkkVar = zzkk.this;
                if (z) {
                    return zzkkVar.zzc(zzmeVar2.zza());
                }
                if (!(task.getException() instanceof ApiException)) {
                    return task;
                }
                ApiException apiException = (ApiException) task.getException();
                apiException.getClass();
                return apiException.getStatusCode() == 29514 ? zzkkVar.zzc(zzmeVar2.zza()) : task;
            }
        });
    }

    public final Task zze() {
        return doRead(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.measurement.zzkf
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                ((zzkt) ((zzku) obj).getService()).zzi(new zzjy(zzkk.this, (TaskCompletionSource) obj2));
            }
        }).setFeatures(zzjn.zzi).setAutoResolveMissingFeatures(false).build());
    }

    public final Task zzf(zzpm zzpmVar) {
        final String sb;
        final ListenerHolder registerListener = registerListener(zzpmVar, "zzku");
        String myProcessName = ProcessUtils.getMyProcessName();
        if (myProcessName == null) {
            sb = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = myProcessName.length() + 1;
            int identityHashCode = System.identityHashCode(zzku.class);
            StringBuilder sb2 = new StringBuilder(length + String.valueOf(identityHashCode).length());
            sb2.append(myProcessName);
            sb2.append(C5626m.f40461ad);
            sb2.append(identityHashCode);
            sb = sb2.toString();
        }
        RemoteCall remoteCall = new RemoteCall() { // from class: com.google.android.gms.internal.measurement.zzkg
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                ((zzkt) ((zzku) obj).getService()).zzj(sb, new zzka(zzkk.this, registerListener));
            }
        };
        return doRegisterEventListener(RegistrationMethods.builder().withHolder(registerListener).register(remoteCall).unregister(zzkh.zza).setFeatures(zzjn.zzd).setAutoResolveMissingFeatures(false).build());
    }
}
