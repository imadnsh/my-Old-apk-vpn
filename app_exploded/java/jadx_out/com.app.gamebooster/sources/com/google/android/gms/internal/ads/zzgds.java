package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.io.OutputStream;
import p000.AbstractC10379bz0;
import p000.InterfaceC8489yF;
import p000.KQ1;
import p000.Ti2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgds implements KQ1 {
    public static final zzgds zza = new zzgds();
    private static final zzgdp zzb;

    static {
        zzgdp zzd = zzgdp.zzd();
        AbstractC10379bz0.m10864p(zzd, "getDefaultInstance(...)");
        zzb = zzd;
    }

    private zzgds() {
    }

    @Override // p000.KQ1
    public final /* synthetic */ Object getDefaultValue() {
        return zzb;
    }

    @Override // p000.KQ1
    public final Object readFrom(InputStream inputStream, InterfaceC8489yF interfaceC8489yF) {
        try {
            zzgdp zzc = zzgdp.zzc(inputStream);
            AbstractC10379bz0.m10862n(zzc);
            return zzc;
        } catch (Exception unused) {
            return zzb;
        }
    }

    @Override // p000.KQ1
    public final /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, InterfaceC8489yF interfaceC8489yF) {
        ((zzgdp) obj).zzaO(outputStream);
        return Ti2.f14964a;
    }
}
