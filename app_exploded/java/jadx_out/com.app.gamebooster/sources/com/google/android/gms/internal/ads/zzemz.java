package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import p000.AbstractC13888xX0;
import p000.C13725wX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzemz {
    private AbstractC13888xX0 zza;
    private final Context zzb;

    public zzemz(Context context) {
        this.zzb = context;
    }

    public final ListenableFuture zza() {
        try {
            C13725wX0 m35773a = AbstractC13888xX0.m35773a(this.zzb);
            this.zza = m35773a;
            return m35773a == null ? zzheh.zzc(new IllegalStateException("MeasurementManagerFutures is null")) : m35773a.mo35401b();
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }

    public final ListenableFuture zzb(Uri uri, InputEvent inputEvent) {
        try {
            AbstractC13888xX0 abstractC13888xX0 = this.zza;
            Objects.requireNonNull(abstractC13888xX0);
            return abstractC13888xX0.mo35402c(uri, inputEvent);
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }
}
