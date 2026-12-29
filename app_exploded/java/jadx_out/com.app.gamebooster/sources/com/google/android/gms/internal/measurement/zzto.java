package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p000.AbstractC12315ns0;
import p000.AbstractC12931rf0;
import p000.C8285vA;
import p000.C8351wA;
import p000.CallableC7919pt;
import p000.EnumC1490WT;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzto implements InterfaceC0245Di {
    public static final /* synthetic */ int zza = 0;
    private final List zzb;
    private final Executor zzc;

    private zzto(List list, Executor executor) {
        this.zzb = list;
        this.zzc = executor;
    }

    public static zzto zza(List list, Executor executor) {
        return new zzto(list, executor);
    }

    @Override // p000.InterfaceC0245Di
    public final /* bridge */ /* synthetic */ ListenableFuture apply(Object obj) throws Exception {
        List list = this.zzb;
        zzth zzthVar = (zzth) obj;
        final int size = list.size();
        final ArrayList arrayList = new ArrayList(size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zztj) it.next()).zza());
        }
        InterfaceC0245Di zzc = zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zztn
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return zzto.this.zzb(arrayList, size, (zzafc) obj2);
            }
        });
        EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
        return AbstractC12931rf0.m33872g(zzthVar.zza(zzc, enumC1490WT), zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zztk
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return zzto.this.zzc(size, arrayList, obj2);
            }
        }), enumC1490WT);
    }

    public final ListenableFuture zzb(final List list, final int i, final zzafc zzafcVar) {
        AbstractC12315ns0 m32842o = AbstractC12315ns0.m32842o(list);
        InterfaceC0048Ai zzb = zzxa.zzb(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zztl
            @Override // p000.InterfaceC0048Ai
            public final /* synthetic */ ListenableFuture call() {
                return zzto.this.zzd(zzafcVar, i, list);
            }
        });
        Executor executor = this.zzc;
        C8351wA c8351wA = new C8351wA(m32842o, false);
        c8351wA.f59562g = new C8285vA(c8351wA, zzb, executor);
        c8351wA.m35326j();
        return c8351wA;
    }

    public final ListenableFuture zzc(int i, List list, Object obj) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) AbstractC12931rf0.m33867b((Future) list.get(i2))).booleanValue()) {
                arrayList.add(((zztj) this.zzb.get(i2)).zzb());
            }
        }
        AbstractC12315ns0 m32842o = AbstractC12315ns0.m32842o(arrayList);
        CallableC7919pt callableC7919pt = new CallableC7919pt(0);
        C8351wA c8351wA = new C8351wA(m32842o, true);
        c8351wA.f59562g = new C8285vA(c8351wA, callableC7919pt);
        c8351wA.m35326j();
        return c8351wA;
    }

    public final /* synthetic */ ListenableFuture zzd(zzafc zzafcVar, int i, List list) {
        ListenableFuture m33869d = AbstractC12931rf0.m33869d(zzafcVar);
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) AbstractC12931rf0.m33867b((Future) list.get(i2))).booleanValue()) {
                final zztj zztjVar = (zztj) this.zzb.get(i2);
                m33869d = AbstractC12931rf0.m33872g(m33869d, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zztm
                    @Override // p000.InterfaceC0245Di
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zztj.this.zzc();
                    }
                }), EnumC1490WT.f16950a);
            }
        }
        return m33869d;
    }
}
