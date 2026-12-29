package com.google.android.gms.internal.measurement;

import com.ironsource.C5126m4;
import p000.AbstractC13622vs0;
import p000.C10456cU1;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class zzwl {
    private static final zzwj zza = zzwj.zza(Boolean.class);
    private final zzwl zzb;
    private final C10456cU1 zzc;
    private boolean zzd = false;

    public /* synthetic */ zzwl(zzwl zzwlVar, C10456cU1 c10456cU1, byte[] bArr) {
        if (zzwlVar != null) {
            Cg2.m1348t(zzwlVar.zzd);
        }
        this.zzb = zzwlVar;
        this.zzc = c10456cU1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzwl zza(zzwl zzwlVar, zzwl zzwlVar2) {
        if (zzwlVar.zzc()) {
            return zzwlVar2;
        }
        if (zzwlVar2.zzc()) {
            return zzwlVar;
        }
        AbstractC13622vs0<zzwl> m35232n = AbstractC13622vs0.m35232n(2, zzwlVar, zzwlVar2);
        if (m35232n.isEmpty()) {
            return zzwk.zza;
        }
        if (m35232n.size() == 1) {
            return (zzwl) m35232n.iterator().next();
        }
        int i = 0;
        for (zzwl zzwlVar3 : m35232n) {
            do {
                i += zzwlVar3.zzc.f22544c;
                zzwlVar3 = zzwlVar3.zzb;
            } while (zzwlVar3 != null);
        }
        if (i == 0) {
            return zzwk.zza;
        }
        C10456cU1 c10456cU1 = new C10456cU1(i);
        for (zzwl zzwlVar4 : m35232n) {
            do {
                int i2 = 0;
                while (true) {
                    C10456cU1 c10456cU12 = zzwlVar4.zzc;
                    if (i2 >= c10456cU12.f22544c) {
                        break;
                    }
                    Cg2.m1350v(c10456cU1.put((zzwj) c10456cU12.m11054f(i2), c10456cU12.m11055j(i2)) == null, "Duplicate bindings: %s", c10456cU12.m11054f(i2));
                    i2++;
                }
                zzwlVar4 = zzwlVar4.zzb;
            } while (zzwlVar4 != null);
        }
        return new zzwk(null, c10456cU1, 0 == true ? 1 : 0).zzb();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (zzwl zzwlVar = this; zzwlVar != null; zzwlVar = zzwlVar.zzb) {
            for (int i = 0; i < zzwlVar.zzc.f22544c; i++) {
                sb.append(C5126m4.j.f36037d);
                sb.append(this.zzc.m11055j(i));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }

    public final zzwl zzb() {
        if (this.zzd) {
            throw new IllegalStateException("Already frozen");
        }
        this.zzd = true;
        zzwl zzwlVar = this.zzb;
        return (zzwlVar == null || !this.zzc.isEmpty()) ? this : zzwlVar;
    }

    public final boolean zzc() {
        return this == zzwk.zza;
    }

    public final boolean zzd(zzwj zzwjVar) {
        if (this.zzc.containsKey(zzwjVar)) {
            return true;
        }
        zzwl zzwlVar = this.zzb;
        return zzwlVar != null && zzwlVar.zzd(zzwjVar);
    }

    public final boolean zze() {
        return this.zzd;
    }

    public final /* synthetic */ C10456cU1 zzg() {
        return this.zzc;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzd;
    }
}
