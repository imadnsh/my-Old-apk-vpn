package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhdl extends zzhdj {
    private zzhdl() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhdj
    public final void zza(zzhdm zzhdmVar, Set set, Set set2) {
        synchronized (zzhdmVar) {
            try {
                if (zzhdmVar.seenExceptionsField == null) {
                    zzhdmVar.seenExceptionsField = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdj
    public final int zzb(zzhdm zzhdmVar) {
        int i;
        synchronized (zzhdmVar) {
            i = zzhdmVar.remainingField - 1;
            zzhdmVar.remainingField = i;
        }
        return i;
    }

    public /* synthetic */ zzhdl(byte[] bArr) {
        super(null);
    }
}
