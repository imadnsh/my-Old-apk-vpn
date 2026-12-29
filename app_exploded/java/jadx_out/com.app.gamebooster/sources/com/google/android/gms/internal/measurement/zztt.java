package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import p000.AbstractC12315ns0;
import p000.AbstractC12931rf0;
import p000.AbstractC14007yB2;
import p000.C6538f2;
import p000.Cg2;
import p000.EnumC1490WT;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zztt {
    private final ConcurrentMap zza = new ConcurrentHashMap();
    private final Executor zzb;
    private final zzru zzc;
    private final InterfaceC0245Di zzd;
    private final Map zze;
    private final zzvc zzf;

    public zztt(Executor executor, zzru zzruVar, zzvc zzvcVar, Map map, zzvf zzvfVar) {
        executor.getClass();
        this.zzb = executor;
        zzruVar.getClass();
        this.zzc = zzruVar;
        zzvcVar.getClass();
        this.zzf = zzvcVar;
        map.getClass();
        this.zze = map;
        Cg2.m1348t(!r4.isEmpty());
        this.zzd = zzts.zza;
    }

    public final zztp zza(zztr zztrVar) {
        zztr zztrVar2;
        ConcurrentMap concurrentMap = this.zza;
        Uri zza = zztrVar.zza();
        Pair pair = (Pair) concurrentMap.get(zza);
        if (pair == null) {
            Uri zza2 = zztrVar.zza();
            Cg2.m1350v(zza2.isHierarchical(), "Uri must be hierarchical: %s", zza2);
            String lastPathSegment = zza2.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            int lastIndexOf = lastPathSegment.lastIndexOf(46);
            Cg2.m1350v((lastIndexOf == -1 ? "" : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", zza2);
            Cg2.m1349u(zztrVar.zzc() != null, "Handler cannot be null");
            zzuw zzuwVar = (zzuw) this.zze.get("singleproc");
            Cg2.m1350v(zzuwVar != null, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
            String lastPathSegment2 = zztrVar.zza().getLastPathSegment();
            String str = lastPathSegment2 != null ? lastPathSegment2 : "";
            int lastIndexOf2 = str.lastIndexOf(46);
            if (lastIndexOf2 != -1) {
                str = str.substring(0, lastIndexOf2);
            }
            C6538f2 m33872g = AbstractC12931rf0.m33872g(AbstractC12931rf0.m33869d(zztrVar.zza()), this.zzd, EnumC1490WT.f16950a);
            Executor executor = this.zzb;
            zzru zzruVar = this.zzc;
            zzti zztiVar = zzti.ALLOWED;
            zztrVar2 = zztrVar;
            zztp zztpVar = new zztp(zzuwVar.zzb(zztrVar2, str, executor, zzruVar, zztiVar), this.zzf, m33872g, false, zzuwVar.zza(zztiVar));
            AbstractC12315ns0 zzd = zztrVar2.zzd();
            if (!zzd.isEmpty()) {
                zztpVar.zza(zzto.zza(zzd, executor));
            }
            pair = Pair.create(zztpVar, zztrVar2);
            Pair pair2 = (Pair) concurrentMap.putIfAbsent(zza, pair);
            if (pair2 != null) {
                pair = pair2;
            }
        } else {
            zztrVar2 = zztrVar;
        }
        zztp zztpVar2 = (zztp) pair.first;
        zztr zztrVar3 = (zztr) pair.second;
        if (zztrVar2.equals(zztrVar3)) {
            return zztpVar2;
        }
        String m36007K = AbstractC14007yB2.m36007K("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", zztrVar2.zzb().getClass().getSimpleName(), zztrVar2.zza());
        Cg2.m1350v(zztrVar2.zza().equals(zztrVar3.zza()), m36007K, "uri");
        Cg2.m1350v(zztrVar2.zzb().equals(zztrVar3.zzb()), m36007K, "schema");
        Cg2.m1350v(zztrVar2.zzc().equals(zztrVar3.zzc()), m36007K, "handler");
        Cg2.m1350v(zztrVar2.zzd().equals(zztrVar3.zzd()), m36007K, "migrations");
        Cg2.m1350v(zztrVar2.zze().equals(zztrVar3.zze()), m36007K, "variantConfig");
        Cg2.m1350v(zztrVar2.zzf() == zztrVar3.zzf(), m36007K, "useGeneratedExtensionRegistry");
        zztrVar3.zzg();
        throw new IllegalArgumentException(AbstractC14007yB2.m36007K(m36007K, "unknown"));
    }
}
