package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC12931rf0;
import p000.C10195as0;
import p000.C12083mS1;
import p000.EnumC1490WT;
import p000.ExecutorC14199zQ1;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;
import p000.MA2;
import p000.Xe2;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzvm {
    private final zzvg zza;
    private final AtomicLong zzb = new AtomicLong(zzi(Integer.MIN_VALUE, Integer.MIN_VALUE));
    private final AtomicReference zzc = new AtomicReference(null);
    private final AtomicReference zzd = new AtomicReference(null);
    private final Executor zze;
    private final C12083mS1 zzf;

    public zzvm(InterfaceC0048Ai interfaceC0048Ai, Executor executor) {
        EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
        this.zze = new ExecutorC14199zQ1(enumC1490WT);
        C12083mS1 c12083mS1 = new C12083mS1();
        this.zzf = c12083mS1;
        zzvg zzvgVar = new zzvg(interfaceC0048Ai, executor);
        this.zza = zzvgVar;
        c12083mS1.addListener(zzvgVar, enumC1490WT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture zzd(int i) {
        Executor zzb;
        AtomicLong atomicLong = this.zzb;
        if (((int) (atomicLong.get() >>> 32)) > i) {
            C10195as0 c10195as0 = C10195as0.f21550a;
            return c10195as0 != null ? c10195as0 : new C10195as0();
        }
        zzvl zzvlVar = new zzvl(i);
        while (true) {
            AtomicReference atomicReference = this.zzc;
            zzvl zzvlVar2 = (zzvl) atomicReference.get();
            if (zzvlVar2 != null && zzvlVar2.zza() > i) {
                C10195as0 c10195as02 = C10195as0.f21550a;
                return c10195as02 != null ? c10195as02 : new C10195as0();
            }
            while (!atomicReference.compareAndSet(zzvlVar2, zzvlVar)) {
                if (atomicReference.get() != zzvlVar2) {
                    break;
                }
            }
            if (((int) (atomicLong.get() >>> 32)) > i) {
                zzvlVar.cancel(true);
                while (!atomicReference.compareAndSet(zzvlVar, null) && atomicReference.get() == zzvlVar) {
                }
                return zzvlVar;
            }
            zzvg zzvgVar = this.zza;
            InterfaceC0048Ai zza = zzvgVar.zza();
            if (zza == null || (zzb = zzvgVar.zzb()) == null) {
                zzvlVar.setFuture(this.zzf);
                return zzvlVar;
            }
            InterfaceC0048Ai zzb2 = zzxa.zzb(zza);
            Ye2 ye2 = new Ye2();
            ye2.f18740b = new Xe2(ye2, zzb2);
            zzb.execute(ye2);
            zzvlVar.setFuture(ye2);
            return zzvlVar;
        }
    }

    private static long zzi(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public final ListenableFuture zza() {
        AtomicLong atomicLong;
        long j;
        final int i;
        ListenableFuture listenableFuture;
        Executor executor = EnumC1490WT.f16950a;
        C12083mS1 c12083mS1 = this.zzf;
        if (c12083mS1.isDone()) {
            return c12083mS1;
        }
        do {
            atomicLong = this.zzb;
            j = atomicLong.get();
            i = (int) (j >>> 32);
        } while (!atomicLong.compareAndSet(j, zzi(i, ((int) j) + 1)));
        AtomicReference atomicReference = this.zzd;
        final C12083mS1 c12083mS12 = new C12083mS1();
        ListenableFuture listenableFuture2 = (ListenableFuture) atomicReference.getAndSet(c12083mS12);
        if (listenableFuture2 == null) {
            InterfaceC0048Ai zzb = zzxa.zzb(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zzvi
                @Override // p000.InterfaceC0048Ai
                public final /* synthetic */ ListenableFuture call() {
                    return zzvm.this.zzd(i);
                }
            });
            Ye2 ye2 = new Ye2();
            ye2.f18740b = new Xe2(ye2, zzb);
            executor.execute(ye2);
            listenableFuture = ye2;
        } else {
            listenableFuture = AbstractC12931rf0.m33866a(listenableFuture2, Throwable.class, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzvh
                @Override // p000.InterfaceC0245Di
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return zzvm.this.zzc(i, (Throwable) obj);
                }
            }), this.zze);
        }
        c12083mS12.setFuture(listenableFuture);
        final zzvk zzvkVar = new zzvk(this, i, null);
        c12083mS12.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzvj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzvm.this.zzb(c12083mS12, zzvkVar);
            }
        }, executor);
        return zzvkVar;
    }

    public final /* synthetic */ void zzb(C12083mS1 c12083mS1, zzvk zzvkVar) {
        try {
            Object m33867b = AbstractC12931rf0.m33867b(c12083mS1);
            C12083mS1 c12083mS12 = this.zzf;
            c12083mS12.set(m33867b);
            zzvkVar.setFuture(c12083mS12);
        } catch (Throwable unused) {
            zzvkVar.setFuture(c12083mS1);
        }
    }

    public final /* synthetic */ ListenableFuture zzc(int i, Throwable th) {
        return zzd(i);
    }

    public final /* synthetic */ boolean zze() {
        AtomicLong atomicLong;
        long j;
        int i;
        int i2;
        boolean z;
        do {
            atomicLong = this.zzb;
            j = atomicLong.get();
            i = (int) j;
            long j2 = j >>> 32;
            if (i == Integer.MIN_VALUE) {
                throw new AssertionError(MA2.m4661j(j, "Refcount is: ", new StringBuilder(String.valueOf(j).length() + 13)));
            }
            i2 = (int) j2;
            z = i == -2147483647;
            if (z) {
                i2++;
            }
        } while (!atomicLong.compareAndSet(j, zzi(i2, i - 1)));
        return z;
    }

    public final /* synthetic */ zzvg zzf() {
        return this.zza;
    }

    public final /* synthetic */ AtomicReference zzg() {
        return this.zzc;
    }
}
