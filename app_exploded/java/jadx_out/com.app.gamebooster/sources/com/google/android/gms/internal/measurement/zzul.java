package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import p000.AbstractC12315ns0;
import p000.AbstractC12931rf0;
import p000.C8285vA;
import p000.C8351wA;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzul implements InterfaceC0048Ai {
    final /* synthetic */ zzut zza;
    private List zzb;

    public /* synthetic */ zzul(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // p000.InterfaceC0048Ai
    public final ListenableFuture call() throws Exception {
        zzut zzutVar = this.zza;
        zzwi zza = zzutVar.zzi().zza("Initialize ".concat(String.valueOf(zzutVar.zze())), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (zzutVar.zzh()) {
                try {
                    if (this.zzb == null) {
                        this.zzb = zzutVar.zzj();
                        zzutVar.zzk(Collections.EMPTY_LIST);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.zzb.size());
            zzus zzusVar = new zzus(this.zza, null);
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((InterfaceC0245Di) it.next()).apply(zzusVar));
                } catch (Exception e) {
                    arrayList.add(AbstractC12931rf0.m33868c(e));
                }
            }
            AbstractC12315ns0 m32842o = AbstractC12315ns0.m32842o(arrayList);
            Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.zzuk
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzul.this.zza();
                    return null;
                }
            };
            C8351wA c8351wA = new C8351wA(m32842o, true);
            c8351wA.f59562g = new C8285vA(c8351wA, callable);
            c8351wA.m35326j();
            zza.zza(c8351wA);
            zza.close();
            return c8351wA;
        } catch (Throwable th2) {
            try {
                zza.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final /* synthetic */ Object zza() {
        synchronized (this.zza.zzh()) {
            this.zzb = null;
        }
        return null;
    }
}
