package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC1657Z0;
import p000.AbstractC8432xM;
import p000.GD0;
import p000.InterfaceC0048Ai;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzvk extends AbstractC1657Z0 {
    private zzvm zza;
    private final int zzb;

    public zzvk(zzvm zzvmVar, int i, byte[] bArr) {
        this.zza = zzvmVar;
        this.zzb = i;
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        zzvm zzvmVar = this.zza;
        this.zza = null;
        if (zzvmVar != null && zzvmVar.zze()) {
            while (true) {
                zzvl zzvlVar = (zzvl) zzvmVar.zzg().get();
                if (zzvlVar != null) {
                    if (zzvlVar.zza() <= this.zzb) {
                        zzvlVar.cancel(true);
                        AtomicReference zzg = zzvmVar.zzg();
                        while (!zzg.compareAndSet(zzvlVar, null)) {
                            if (zzg.get() != zzvlVar) {
                                break;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        InterfaceC0048Ai zza;
        zzvm zzvmVar = this.zza;
        if (zzvmVar == null || (zza = zzvmVar.zzf().zza()) == null) {
            return null;
        }
        String obj = zza.toString();
        String m2530l = GD0.m2530l("callable=[", obj, new StringBuilder(obj.length() + 11), C5126m4.j.f36039e);
        zzvl zzvlVar = (zzvl) this.zza.zzg().get();
        if (zzvlVar == null) {
            return m2530l;
        }
        int length = m2530l.length();
        String abstractC1657Z0 = zzvlVar.toString();
        return AbstractC8432xM.m35722h(new StringBuilder(abstractC1657Z0.length() + length + 9 + 1), m2530l, ", trial=[", abstractC1657Z0, C5126m4.j.f36039e);
    }

    @Override // p000.AbstractC1657Z0
    public final boolean setFuture(ListenableFuture listenableFuture) {
        return super.setFuture(listenableFuture);
    }
}
