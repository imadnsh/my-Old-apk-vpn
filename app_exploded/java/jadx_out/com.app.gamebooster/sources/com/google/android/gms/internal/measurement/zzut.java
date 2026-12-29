package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p000.AbstractC12931rf0;
import p000.AbstractC8924Fa2;
import p000.Cg2;
import p000.EnumC1490WT;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;
import p000.InterfaceC8824De0;
import p000.S20;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class zzut {
    private final String zza;
    private final ListenableFuture zzb;
    private final zzuv zzc;
    private final S20 zzd;
    private final zzvm zze;
    private final zzvm zzf;
    private final Object zzg;
    private final zzwb zzh;
    private List zzi;

    public zzut(zzuv zzuvVar, zzvc zzvcVar, ListenableFuture listenableFuture, boolean z, String str) {
        zzul zzulVar = new zzul(this, null);
        EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
        this.zzf = new zzvm(zzulVar, enumC1490WT);
        this.zzg = new Object();
        this.zzi = new ArrayList();
        this.zzc = zzuvVar;
        this.zzb = listenableFuture;
        this.zza = zzuvVar.zzc();
        final zzui zzuiVar = (zzui) zzuvVar;
        this.zze = new zzvm(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zzuh
            @Override // p000.InterfaceC0048Ai
            public final /* synthetic */ ListenableFuture call() {
                return zzui.this.zzd();
            }
        }, enumC1490WT);
        this.zzd = new S20();
        this.zzh = zzwb.zzb();
        zza(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzuq
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzut.this.zzc((zzth) obj);
            }
        });
    }

    public final void zza(InterfaceC0245Di interfaceC0245Di) {
        synchronized (this.zzg) {
            this.zzi.add(interfaceC0245Di);
        }
    }

    public final ListenableFuture zzb(final InterfaceC8824De0 interfaceC8824De0, final Executor executor) {
        final InterfaceC0245Di zzc = zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzuo
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return AbstractC12931rf0.m33869d(InterfaceC8824De0.this.apply(obj));
            }
        });
        AbstractC8924Fa2 zza = zzxh.zza();
        Cg2.m1354z(zza, "ticker");
        zza.read();
        zzwi zza2 = this.zzh.zza("Update ".concat(String.valueOf(this.zza)), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            final ListenableFuture zza3 = this.zzf.zza();
            S20 s20 = this.zzd;
            InterfaceC0048Ai interfaceC0048Ai = new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zzum
                @Override // p000.InterfaceC0048Ai
                public final /* synthetic */ ListenableFuture call() {
                    return ListenableFuture.this;
                }
            };
            EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
            s20.m6603a(interfaceC0048Ai, enumC1490WT);
            ListenableFuture m6603a = s20.m6603a(zzxa.zzb(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zzun
                @Override // p000.InterfaceC0048Ai
                public final /* synthetic */ ListenableFuture call() {
                    final zzut zzutVar = zzut.this;
                    final InterfaceC0245Di interfaceC0245Di = zzc;
                    final Executor executor2 = executor;
                    return AbstractC12931rf0.m33872g(zza3, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzup
                        @Override // p000.InterfaceC0245Di
                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                            return zzut.this.zzd(interfaceC0245Di, executor2, obj);
                        }
                    }), EnumC1490WT.f16950a);
                }
            }), enumC1490WT);
            AbstractC12931rf0.propagateCancellation(m6603a, zza3);
            AbstractC12931rf0.m33870e(this.zzb);
            ListenableFuture zza4 = zzuy.zza(m6603a);
            zza2.zza(zza4);
            zza2.close();
            return zza4;
        } catch (Throwable th) {
            try {
                zza2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final /* synthetic */ ListenableFuture zzc(zzth zzthVar) {
        return this.zze.zza();
    }

    public final /* synthetic */ ListenableFuture zzd(InterfaceC0245Di interfaceC0245Di, Executor executor, Object obj) {
        return this.zzc.zzb(interfaceC0245Di, executor, null);
    }

    public final /* synthetic */ String zze() {
        return this.zza;
    }

    public final /* synthetic */ zzuv zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzvm zzg() {
        return this.zze;
    }

    public final /* synthetic */ Object zzh() {
        return this.zzg;
    }

    public final /* synthetic */ zzwb zzi() {
        return this.zzh;
    }

    public final /* synthetic */ List zzj() {
        return this.zzi;
    }

    public final /* synthetic */ void zzk(List list) {
        this.zzi = list;
    }
}
