package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzji;
import p000.C0788Lk;
import p000.C13908xe2;
import p000.C8532ys;
import p000.InterfaceC13256te2;
import p000.L00;
import p000.Nd2;
import p000.O02;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcn {
    private boolean zza;
    private InterfaceC13256te2 zzb;

    public zzcn(Context context) {
        try {
            C13908xe2.m35816b(context);
            this.zzb = C13908xe2.m35815a().m35817c(C8532ys.f61455e).m35490a("PLAY_BILLING_LIBRARY", new L00("proto"), new Nd2() { // from class: com.android.billingclient.api.zzcm
                @Override // p000.Nd2
                public final Object apply(Object obj) {
                    return ((zzji) obj).zzM();
                }
            });
        } catch (Throwable unused) {
            this.zza = true;
        }
    }

    public final void zza(zzji zzjiVar) {
        if (this.zza) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((O02) this.zzb).m5101j(new C0788Lk(zzjiVar, null));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "logging failed.");
        }
    }
}
