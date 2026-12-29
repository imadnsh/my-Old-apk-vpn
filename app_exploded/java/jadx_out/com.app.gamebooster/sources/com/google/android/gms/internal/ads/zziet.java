package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziet extends AbstractMap implements Serializable {
    zzies zza;
    int zzb;
    int zzc;
    final zzies zzd;
    private final boolean zze;
    private zzieo zzf;
    private zzieq zzg;

    public zziet() {
        this(null, true);
    }

    private final void zzf(zzies zziesVar, zzies zziesVar2) {
        zzies zziesVar3 = zziesVar.zza;
        zziesVar.zza = null;
        if (zziesVar2 != null) {
            zziesVar2.zza = zziesVar3;
        }
        if (zziesVar3 == null) {
            this.zza = zziesVar2;
        } else if (zziesVar3.zzb == zziesVar) {
            zziesVar3.zzb = zziesVar2;
        } else {
            zziesVar3.zzc = zziesVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r10 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
    
        if (r10 == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzg(com.google.android.gms.internal.ads.zzies r9, boolean r10) {
        /*
            r8 = this;
        L0:
            if (r9 == 0) goto L84
            com.google.android.gms.internal.ads.zzies r0 = r9.zzb
            com.google.android.gms.internal.ads.zzies r1 = r9.zzc
            r2 = 0
            if (r0 == 0) goto Lc
            int r3 = r0.zzi
            goto Ld
        Lc:
            r3 = r2
        Ld:
            if (r1 == 0) goto L12
            int r4 = r1.zzi
            goto L13
        L12:
            r4 = r2
        L13:
            int r5 = r3 - r4
            r6 = -2
            r7 = 1
            if (r5 != r6) goto L42
            com.google.android.gms.internal.ads.zzies r0 = r1.zzb
            com.google.android.gms.internal.ads.zzies r3 = r1.zzc
            if (r3 == 0) goto L22
            int r3 = r3.zzi
            goto L23
        L22:
            r3 = r2
        L23:
            if (r0 == 0) goto L28
            int r0 = r0.zzi
            goto L29
        L28:
            r0 = r2
        L29:
            int r0 = r0 - r3
            r3 = -1
            if (r0 == r3) goto L3a
            if (r0 != 0) goto L32
            if (r10 != 0) goto L33
            goto L3b
        L32:
            r7 = r10
        L33:
            r8.zzi(r1)
            r8.zzh(r9)
            goto L3f
        L3a:
            r2 = r10
        L3b:
            r8.zzh(r9)
            r7 = r2
        L3f:
            if (r7 != 0) goto L84
            goto L80
        L42:
            r1 = 2
            if (r5 != r1) goto L6d
            com.google.android.gms.internal.ads.zzies r1 = r0.zzb
            com.google.android.gms.internal.ads.zzies r3 = r0.zzc
            if (r3 == 0) goto L4e
            int r3 = r3.zzi
            goto L4f
        L4e:
            r3 = r2
        L4f:
            if (r1 == 0) goto L54
            int r1 = r1.zzi
            goto L55
        L54:
            r1 = r2
        L55:
            int r1 = r1 - r3
            if (r1 == r7) goto L65
            if (r1 != 0) goto L5d
            if (r10 != 0) goto L5e
            goto L66
        L5d:
            r7 = r10
        L5e:
            r8.zzh(r0)
            r8.zzi(r9)
            goto L6a
        L65:
            r2 = r10
        L66:
            r8.zzi(r9)
            r7 = r2
        L6a:
            if (r7 == 0) goto L80
            goto L84
        L6d:
            if (r5 != 0) goto L76
            int r3 = r3 + 1
            r9.zzi = r3
            if (r10 == 0) goto L80
            goto L84
        L76:
            int r0 = java.lang.Math.max(r3, r4)
            int r0 = r0 + r7
            r9.zzi = r0
            if (r10 != 0) goto L80
            goto L84
        L80:
            com.google.android.gms.internal.ads.zzies r9 = r9.zza
            goto L0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziet.zzg(com.google.android.gms.internal.ads.zzies, boolean):void");
    }

    private final void zzh(zzies zziesVar) {
        zzies zziesVar2 = zziesVar.zzb;
        zzies zziesVar3 = zziesVar.zzc;
        zzies zziesVar4 = zziesVar3.zzb;
        zzies zziesVar5 = zziesVar3.zzc;
        zziesVar.zzc = zziesVar4;
        if (zziesVar4 != null) {
            zziesVar4.zza = zziesVar;
        }
        zzf(zziesVar, zziesVar3);
        zziesVar3.zzb = zziesVar;
        zziesVar.zza = zziesVar3;
        int max = Math.max(zziesVar2 != null ? zziesVar2.zzi : 0, zziesVar4 != null ? zziesVar4.zzi : 0) + 1;
        zziesVar.zzi = max;
        zziesVar3.zzi = Math.max(max, zziesVar5 != null ? zziesVar5.zzi : 0) + 1;
    }

    private final void zzi(zzies zziesVar) {
        zzies zziesVar2 = zziesVar.zzb;
        zzies zziesVar3 = zziesVar.zzc;
        zzies zziesVar4 = zziesVar2.zzb;
        zzies zziesVar5 = zziesVar2.zzc;
        zziesVar.zzb = zziesVar5;
        if (zziesVar5 != null) {
            zziesVar5.zza = zziesVar;
        }
        zzf(zziesVar, zziesVar2);
        zziesVar2.zzc = zziesVar;
        zziesVar.zza = zziesVar2;
        int max = Math.max(zziesVar3 != null ? zziesVar3.zzi : 0, zziesVar5 != null ? zziesVar5.zzi : 0) + 1;
        zziesVar.zzi = max;
        zziesVar2.zzi = Math.max(max, zziesVar4 != null ? zziesVar4.zzi : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.zza = null;
        this.zzb = 0;
        this.zzc++;
        zzies zziesVar = this.zzd;
        zziesVar.zze = zziesVar;
        zziesVar.zzd = zziesVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return zzb(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzieo zzieoVar = this.zzf;
        if (zzieoVar != null) {
            return zzieoVar;
        }
        zzieo zzieoVar2 = new zzieo(this);
        this.zzf = zzieoVar2;
        return zzieoVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzies zzb = zzb(obj);
        if (zzb != null) {
            return zzb.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzieq zzieqVar = this.zzg;
        if (zzieqVar != null) {
            return zzieqVar;
        }
        zzieq zzieqVar2 = new zzieq(this);
        this.zzg = zzieqVar2;
        return zzieqVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.zze) {
            throw new NullPointerException("value == null");
        }
        zzies zza = zza(obj, true);
        Object obj3 = zza.zzh;
        zza.zzh = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzies zze = zze(obj);
        if (zze != null) {
            return zze.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb;
    }

    public final zzies zza(Object obj, boolean z) {
        int i;
        zzies zziesVar;
        zzies zziesVar2 = this.zza;
        if (zziesVar2 != null) {
            Comparable comparable = (Comparable) obj;
            while (true) {
                i = comparable.compareTo(zziesVar2.zzf);
                if (i == 0) {
                    return zziesVar2;
                }
                zzies zziesVar3 = i < 0 ? zziesVar2.zzb : zziesVar2.zzc;
                if (zziesVar3 == null) {
                    break;
                }
                zziesVar2 = zziesVar3;
            }
        } else {
            i = 0;
        }
        zzies zziesVar4 = zziesVar2;
        if (!z) {
            return null;
        }
        zzies zziesVar5 = this.zzd;
        if (zziesVar4 != null) {
            zzies zziesVar6 = new zzies(this.zze, zziesVar4, obj, zziesVar5, zziesVar5.zze);
            if (i < 0) {
                zziesVar4.zzb = zziesVar6;
            } else {
                zziesVar4.zzc = zziesVar6;
            }
            zzg(zziesVar4, true);
            zziesVar = zziesVar6;
        } else {
            if (!(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            zziesVar = new zzies(this.zze, null, obj, zziesVar5, zziesVar5.zze);
            this.zza = zziesVar;
        }
        this.zzb++;
        this.zzc++;
        return zziesVar;
    }

    public final zzies zzb(Object obj) {
        if (obj != null) {
            try {
                return zza(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final zzies zzc(Map.Entry entry) {
        zzies zzb = zzb(entry.getKey());
        if (zzb == null || !Objects.equals(zzb.zzh, entry.getValue())) {
            return null;
        }
        return zzb;
    }

    public final void zzd(zzies zziesVar, boolean z) {
        zzies zziesVar2;
        zzies zziesVar3;
        int i;
        if (z) {
            zzies zziesVar4 = zziesVar.zze;
            zziesVar4.zzd = zziesVar.zzd;
            zziesVar.zzd.zze = zziesVar4;
        }
        zzies zziesVar5 = zziesVar.zzb;
        zzies zziesVar6 = zziesVar.zzc;
        zzies zziesVar7 = zziesVar.zza;
        int i2 = 0;
        if (zziesVar5 == null || zziesVar6 == null) {
            if (zziesVar5 != null) {
                zzf(zziesVar, zziesVar5);
                zziesVar.zzb = null;
            } else if (zziesVar6 != null) {
                zzf(zziesVar, zziesVar6);
                zziesVar.zzc = null;
            } else {
                zzf(zziesVar, null);
            }
            zzg(zziesVar7, false);
            this.zzb--;
            this.zzc++;
            return;
        }
        if (zziesVar5.zzi > zziesVar6.zzi) {
            do {
                zziesVar3 = zziesVar5;
                zziesVar5 = zziesVar5.zzc;
            } while (zziesVar5 != null);
        } else {
            do {
                zziesVar2 = zziesVar6;
                zziesVar6 = zziesVar6.zzb;
            } while (zziesVar6 != null);
            zziesVar3 = zziesVar2;
        }
        zzd(zziesVar3, false);
        zzies zziesVar8 = zziesVar.zzb;
        if (zziesVar8 != null) {
            i = zziesVar8.zzi;
            zziesVar3.zzb = zziesVar8;
            zziesVar8.zza = zziesVar3;
            zziesVar.zzb = null;
        } else {
            i = 0;
        }
        zzies zziesVar9 = zziesVar.zzc;
        if (zziesVar9 != null) {
            i2 = zziesVar9.zzi;
            zziesVar3.zzc = zziesVar9;
            zziesVar9.zza = zziesVar3;
            zziesVar.zzc = null;
        }
        zziesVar3.zzi = Math.max(i, i2) + 1;
        zzf(zziesVar, zziesVar3);
    }

    public final zzies zze(Object obj) {
        zzies zzb = zzb(obj);
        if (zzb != null) {
            zzd(zzb, true);
        }
        return zzb;
    }

    public zziet(Comparator comparator, boolean z) {
        this.zzb = 0;
        this.zzc = 0;
        this.zze = z;
        this.zzd = new zzies(z);
    }
}
