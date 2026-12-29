package com.google.android.gms.ads.internal.client.hsdp;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.client.zzp;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcbc;
import com.google.android.gms.internal.ads.zzcbe;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p000.C13029sB2;
import p000.GL1;
import p000.InterfaceC12706qC2;
import p000.InterfaceC13112sl0;
import p000.NB2;
import p000.RunnableC8478y4;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class HsdpDeepLinkServiceWrapper extends IHsdpDeepLinkServiceWrapper.Stub {
    private zzcbe zza;
    private zzcbe zzb;
    private InterfaceC13112sl0 zzc;

    private final void zza(Context context, Throwable th, String str) {
        if (context == null) {
            zzo.zzg("Context is null, unable to report exception for method: ".concat(str), th);
            return;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzoS)).booleanValue()) {
            if (this.zzb == null) {
                this.zzb = zzcbc.zzc(context);
            }
            this.zzb.zzh(th, "HsdpDeepLinkServiceWrapperUnsampled.".concat(str));
        } else {
            if (this.zza == null) {
                this.zza = zzcbc.zza(context);
            }
            this.zza.zzh(th, "HsdpDeepLinkServiceWrapper.".concat(str));
        }
    }

    private final InterfaceC13112sl0 zzb(Context context) {
        if (this.zzc == null) {
            this.zzc = HsdpDeepLinkServiceFactory.create(context);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void endSession(IObjectWrapper iObjectWrapper, String str) {
        Throwable th;
        Context context;
        try {
            context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    ((GL1) zzb(context)).m2557a(str);
                } catch (Throwable th2) {
                    th = th2;
                    zza(context, th, "endSession");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void open(IObjectWrapper iObjectWrapper, String str, String str2, Bundle bundle, boolean z, IHsdpServiceCallback iHsdpServiceCallback) {
        Throwable th;
        Context context;
        try {
            context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    InterfaceC13112sl0 zzb = zzb(context);
                    Map zzb2 = zzp.zzb(bundle);
                    if (str2 == null) {
                        str2 = "";
                    }
                    ((GL1) zzb).m2558b(str, str2, new zzb(this, iHsdpServiceCallback), zzb2, z);
                } catch (Throwable th2) {
                    th = th2;
                    zza(context, th, "open");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void prewarm(IObjectWrapper iObjectWrapper, List<Bundle> list, IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) {
        Throwable th;
        Context context = null;
        try {
            Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapper);
            if (context2 == null) {
                return;
            }
            try {
                InterfaceC13112sl0 zzb = zzb(context2);
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Bundle bundle : list) {
                        String string = bundle.getString("targetPackage");
                        if (!TextUtils.isEmpty(string)) {
                            IBinder binder = bundle.getBinder("window_token");
                            String string2 = bundle.getString(Constants.REFERRER);
                            Map zzb2 = zzp.zzb(bundle.getBundle("extra_query_params"));
                            if (Collections.EMPTY_MAP == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string == null) {
                                throw new NullPointerException("Null targetAppPackageName");
                            }
                            if (zzb2 == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string2 == null) {
                                string2 = null;
                            }
                            if (binder == null) {
                                binder = null;
                            }
                            if (string2 == null) {
                                StringBuilder sb = new StringBuilder();
                                if (string2 == null) {
                                    sb.append(" referrer");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                            }
                            arrayList.add(new NB2(string, string2, zzb2, binder));
                        }
                    }
                }
                zza zzaVar = new zza(this, iHsdpPrewarmServiceCallback);
                C13029sB2 c13029sB2 = (C13029sB2) ((InterfaceC12706qC2) ((zzg) ((GL1) zzb).f4907f).zza());
                c13029sB2.getClass();
                c13029sB2.f56793b.m2505a(new RunnableC8478y4(c13029sB2, arrayList, zzaVar, false, 11));
            } catch (Throwable th2) {
                th = th2;
                context = context2;
                zza(context, th, "prewarm");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
