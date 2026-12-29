package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0411GI;
import p000.AbstractServiceConnectionC1087QI;
import p000.C1155RI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbkq extends AbstractServiceConnectionC1087QI {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private Context zzc;
    private zzeaw zzd;
    private C1155RI zze;
    private AbstractC0411GI zzf;

    private final void zzf(Context context) {
        String m2545b;
        if (this.zzf != null || context == null || (m2545b = AbstractC0411GI.m2545b(context, null, false)) == null || m2545b.equals(context.getPackageName())) {
            return;
        }
        AbstractC0411GI.m2544a(context, m2545b, this);
    }

    @Override // p000.AbstractServiceConnectionC1087QI
    public final void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI) {
        this.zzf = abstractC0411GI;
        abstractC0411GI.m2547d();
        this.zze = abstractC0411GI.m2546c(new zzbkn(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    public final void zza(Context context, zzeaw zzeawVar) {
        if (this.zzb.getAndSet(true)) {
            return;
        }
        this.zzc = context;
        this.zzd = zzeawVar;
        zzf(context);
    }

    public final C1155RI zzb() {
        if (this.zze == null) {
            zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbkp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzbkq.this.zzd();
                }
            });
        }
        return this.zze;
    }

    public final void zzc(final int i) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfO)).booleanValue() || this.zzd == null) {
            return;
        }
        zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbko
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbkq.this.zze(i);
            }
        });
    }

    public final /* synthetic */ void zzd() {
        zzf(this.zzc);
    }

    public final /* synthetic */ void zze(int i) {
        zzeaw zzeawVar = this.zzd;
        if (zzeawVar != null) {
            zzeav zza2 = zzeawVar.zza();
            zza2.zzc("action", "cct_nav");
            zza2.zzc("cct_navs", String.valueOf(i));
            zza2.zzd();
        }
    }
}
