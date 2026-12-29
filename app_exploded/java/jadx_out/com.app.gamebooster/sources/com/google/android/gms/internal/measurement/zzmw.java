package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.HashMap;
import p000.AbstractC10075a61;
import p000.AbstractC12970rs0;
import p000.AbstractC13186t92;
import p000.AbstractC13434uj2;
import p000.AbstractC14110ys0;
import p000.AbstractC8432xM;
import p000.C11663js0;
import p000.C12222nG1;
import p000.C12807qs0;
import p000.C13948xs0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzmw {
    private static final zzmw zza;
    private final AbstractC14110ys0 zzb;

    static {
        int i = AbstractC14110ys0.f61459f;
        zza = new zzmw(C12222nG1.f53087h);
    }

    public zzmw(AbstractC14110ys0 abstractC14110ys0) {
        this.zzb = abstractC14110ys0;
    }

    public static zzmw zza(zzmw zzmwVar, AbstractC12970rs0 abstractC12970rs0) {
        long j;
        if (abstractC12970rs0.isEmpty()) {
            return zzmwVar;
        }
        HashMap hashMap = new HashMap(abstractC12970rs0);
        AbstractC14110ys0 abstractC14110ys0 = zzmwVar.zzb;
        C13948xs0 c13948xs0 = new C13948xs0();
        AbstractC13434uj2 it = abstractC14110ys0.iterator();
        while (true) {
            C11663js0 c11663js0 = (C11663js0) it;
            if (!c11663js0.hasNext()) {
                for (String str : hashMap.keySet()) {
                    Object obj = hashMap.get(str);
                    int length = str.length();
                    if (length <= 19 && length != 0) {
                        boolean z = false;
                        long charAt = str.charAt(0) - '0';
                        if (charAt >= 1 && charAt <= 9) {
                            int i = 1;
                            while (true) {
                                if (i < length) {
                                    int charAt2 = str.charAt(i) - '0';
                                    if ((charAt2 > 9) || (charAt2 < 0 ? true : z)) {
                                        break;
                                    }
                                    charAt = (charAt * 10) + charAt2;
                                    i++;
                                    z = false;
                                } else if (charAt >= 0 && charAt <= 2305843009213693951L) {
                                    j = charAt;
                                }
                            }
                        }
                    }
                    j = 0;
                    String str2 = j == 0 ? str : null;
                    if (obj instanceof String) {
                        c13948xs0.m29208a(new zzmv(j, str2, 4, 0L, obj));
                    } else if (obj instanceof byte[]) {
                        c13948xs0.m29208a(new zzmv(j, str2, 5, 0L, obj));
                    } else if (obj instanceof Boolean) {
                        c13948xs0.m29208a(new zzmv(j, str2, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                    } else if (obj instanceof Long) {
                        c13948xs0.m29208a(new zzmv(j, str2, 2, ((Long) obj).longValue(), null));
                    } else {
                        if (!(obj instanceof Double)) {
                            String valueOf = String.valueOf(obj);
                            throw new IllegalStateException(AbstractC8432xM.m35722h(new StringBuilder(str.length() + 28 + valueOf.length()), "Cannot serialize override ", str, ": ", valueOf));
                        }
                        c13948xs0.m29208a(new zzmv(j, str2, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                    }
                }
                return new zzmw(c13948xs0.m35888i());
            }
            zzmv zzmvVar = (zzmv) c11663js0.next();
            Object remove = hashMap.remove(zzmvVar.zza());
            if (remove == null) {
                c13948xs0.m29208a(zzmvVar);
            } else if (remove instanceof String) {
                c13948xs0.m29208a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 4, 0L, remove));
            } else if (remove instanceof byte[]) {
                c13948xs0.m29208a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 5, 0L, remove));
            } else if (remove instanceof Boolean) {
                c13948xs0.m29208a(new zzmv(zzmvVar.zza, zzmvVar.zzb, ((Boolean) remove).booleanValue() ? 1 : 0, 0L, null));
            } else if (remove instanceof Long) {
                c13948xs0.m29208a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 2, ((Long) remove).longValue(), null));
            } else {
                if (!(remove instanceof Double)) {
                    String zza2 = zzmvVar.zza();
                    String obj2 = remove.toString();
                    throw new IllegalStateException(AbstractC8432xM.m35722h(new StringBuilder(MA2.m4657f(46, zza2) + obj2.length()), "Cannot serialize override for existing flag ", zza2, ": ", obj2));
                }
                c13948xs0.m29208a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 3, Double.doubleToRawLongBits(((Double) remove).doubleValue()), null));
            }
        }
    }

    public static zzmw zzb() {
        return zza;
    }

    public static zzmw zzd(zzacv zzacvVar) throws IOException {
        long j;
        String str;
        zzmv zzmvVar;
        int zzx = zzacvVar.zzx();
        if (zzx < 0) {
            throw new zzaeh("Negative number of flags");
        }
        int i = AbstractC14110ys0.f61459f;
        C13948xs0 c13948xs0 = new C13948xs0();
        long j2 = 0;
        for (int i2 = 0; i2 < zzx; i2++) {
            long zzz = zzacvVar.zzz();
            int i3 = (int) zzz;
            long j3 = zzz >>> 3;
            if (j3 == 0) {
                j = 0;
                str = zzacvVar.zzl();
            } else {
                long j4 = j3 + j2;
                if (j4 > 2305843009213693951L) {
                    throw new zzaeh("Flag name larger than max size");
                }
                j = j4;
                str = null;
            }
            int i4 = i3 & 7;
            if (i4 == 0 || i4 == 1) {
                zzmvVar = new zzmv(j, str, i4, 0L, null);
            } else if (i4 == 2) {
                zzmvVar = new zzmv(j, str, i4, zzacvVar.zzz(), null);
            } else if (i4 == 3) {
                zzmvVar = new zzmv(j, str, i4, Double.doubleToRawLongBits(zzacvVar.zzd()), null);
            } else if (i4 == 4) {
                zzmvVar = new zzmv(j, str, i4, 0L, zzacvVar.zzl());
            } else {
                if (i4 != 5) {
                    throw new zzaeh(AbstractC13186t92.m34591i(i4, "Unrecognized flag type ", new StringBuilder(String.valueOf(i4).length() + 23)));
                }
                zzmvVar = new zzmv(j, str, i4, 0L, zzacvVar.zzo());
            }
            long j5 = zzmvVar.zza;
            if (j5 != 0) {
                j2 = j5;
            }
            c13948xs0.m29208a(zzmvVar);
        }
        return new zzmw(c13948xs0.m35888i());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzmw) {
            return this.zzb.equals(((zzmw) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        AbstractC14110ys0 abstractC14110ys0 = this.zzb;
        abstractC14110ys0.getClass();
        return AbstractC10075a61.m9155S(abstractC14110ys0);
    }

    public final void zzc(C12807qs0 c12807qs0) {
        AbstractC13434uj2 it = this.zzb.iterator();
        while (true) {
            C11663js0 c11663js0 = (C11663js0) it;
            if (!c11663js0.hasNext()) {
                return;
            }
            zzmv zzmvVar = (zzmv) c11663js0.next();
            c12807qs0.m33705b(zzmvVar.zza(), zzmvVar.zzb());
        }
    }

    public final AbstractC14110ys0 zze() {
        return this.zzb;
    }

    public final int zzf() {
        return this.zzb.size();
    }
}
