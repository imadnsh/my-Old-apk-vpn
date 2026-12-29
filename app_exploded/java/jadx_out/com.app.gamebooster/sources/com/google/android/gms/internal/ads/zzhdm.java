package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhcz;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class zzhdm extends zzhcz.zzf {
    private static final zzhdj zzbt;
    private static final zzhep zzbu = new zzhep(zzhdm.class);
    volatile int remainingField;
    volatile Set<Throwable> seenExceptionsField = null;

    static {
        Throwable th;
        zzhdj zzhdlVar;
        try {
            zzhdlVar = new zzhdk(null);
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzhdlVar = new zzhdl(null);
        }
        zzbt = zzhdlVar;
        if (th != null) {
            zzbu.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zzhdm(int i) {
        this.remainingField = i;
    }

    public final Set zzB() {
        Set<Throwable> set = this.seenExceptionsField;
        if (set != null) {
            return set;
        }
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zzf(newSetFromMap);
        zzbt.zza(this, null, newSetFromMap);
        Set<Throwable> set2 = this.seenExceptionsField;
        Objects.requireNonNull(set2);
        return set2;
    }

    public final int zzC() {
        return zzbt.zzb(this);
    }

    public abstract void zzf(Set set);
}
