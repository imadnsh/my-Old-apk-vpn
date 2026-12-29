package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzigr {
    private static final zzigr zzd = new zzigr(true);
    final zzije zza = new zzije();
    boolean zzb;
    boolean zzc;

    private zzigr() {
    }

    public static zzigr zza() {
        return zzd;
    }

    public static void zze(zzigh zzighVar, zzijx zzijxVar, int i, Object obj) throws IOException {
        if (zzijxVar == zzijx.zzj) {
            zzighVar.zzb(i, 3);
            ((zziii) obj).zzcY(zzighVar);
            zzighVar.zzb(i, 4);
            return;
        }
        zzighVar.zzb(i, zzijxVar.zzb());
        zzijy zzijyVar = zzijy.INT;
        switch (zzijxVar.ordinal()) {
            case 0:
                zzighVar.zzu(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzighVar.zzs(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzighVar.zzt(((Long) obj).longValue());
                break;
            case 3:
                zzighVar.zzt(((Long) obj).longValue());
                break;
            case 4:
                zzighVar.zzq(((Integer) obj).intValue());
                break;
            case 5:
                zzighVar.zzu(((Long) obj).longValue());
                break;
            case 6:
                zzighVar.zzs(((Integer) obj).intValue());
                break;
            case 7:
                zzighVar.zzp(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzifx)) {
                    zzighVar.zzw((String) obj);
                    break;
                } else {
                    zzighVar.zzk((zzifx) obj);
                    break;
                }
            case 9:
                ((zziii) obj).zzcY(zzighVar);
                break;
            case 10:
                zzighVar.zzo((zziii) obj);
                break;
            case 11:
                if (!(obj instanceof zzifx)) {
                    byte[] bArr = (byte[]) obj;
                    zzighVar.zzl(bArr, 0, bArr.length);
                    break;
                } else {
                    zzighVar.zzk((zzifx) obj);
                    break;
                }
            case 12:
                zzighVar.zzr(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzihg)) {
                    zzighVar.zzq(((Integer) obj).intValue());
                    break;
                } else {
                    zzighVar.zzq(((zzihg) obj).zza());
                    break;
                }
            case 14:
                zzighVar.zzs(((Integer) obj).intValue());
                break;
            case 15:
                zzighVar.zzu(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                zzighVar.zzr((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                zzighVar.zzt((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public static int zzf(zzijx zzijxVar, int i, Object obj) {
        int m35190a = AbstractC8323vk.m35190a(i << 3, 9, 352) >>> 6;
        if (zzijxVar == zzijx.zzj) {
            m35190a += m35190a;
        }
        return m35190a + zzg(zzijxVar, obj);
    }

    public static int zzg(zzijx zzijxVar, Object obj) {
        int zzc;
        int m35190a;
        zzijx zzijxVar2 = zzijx.zza;
        zzijy zzijyVar = zzijy.INT;
        switch (zzijxVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 3:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 4:
                return AbstractC8323vk.m35191b(9, 640, ((Integer) obj).intValue()) >>> 6;
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                if (!(obj instanceof zzifx)) {
                    zzc = zzijw.zzc((String) obj);
                    m35190a = AbstractC8323vk.m35190a(zzc, 9, 352);
                    break;
                } else {
                    zzc = ((zzifx) obj).zzb();
                    m35190a = AbstractC8323vk.m35190a(zzc, 9, 352);
                    break;
                }
            case 9:
                return ((zziii) obj).zzbr();
            case 10:
                if (!(obj instanceof zzihs)) {
                    return zzigh.zzF((zziii) obj);
                }
                zzc = ((zzihs) obj).zzb();
                m35190a = AbstractC8323vk.m35190a(zzc, 9, 352);
                break;
            case 11:
                if (!(obj instanceof zzifx)) {
                    zzc = ((byte[]) obj).length;
                    m35190a = AbstractC8323vk.m35190a(zzc, 9, 352);
                    break;
                } else {
                    zzc = ((zzifx) obj).zzb();
                    m35190a = AbstractC8323vk.m35190a(zzc, 9, 352);
                    break;
                }
            case 12:
                return (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
            case 13:
                return obj instanceof zzihg ? AbstractC8323vk.m35191b(9, 640, ((zzihg) obj).zza()) >>> 6 : AbstractC8323vk.m35191b(9, 640, ((Integer) obj).intValue()) >>> 6;
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return AbstractC8323vk.m35190a((intValue >> 31) ^ (intValue + intValue), 9, 352) >>> 6;
            case 17:
                long longValue = ((Long) obj).longValue();
                return AbstractC8323vk.m35191b(9, 640, (longValue >> 63) ^ (longValue + longValue)) >>> 6;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return (m35190a >>> 6) + zzc;
    }

    public static int zzh(zzigq zzigqVar, Object obj) {
        zzijx zzb = zzigqVar.zzb();
        int zza = zzigqVar.zza();
        if (!zzigqVar.zzd()) {
            return zzf(zzb, zza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzigqVar.zze()) {
            int i2 = 0;
            while (i < size) {
                i2 += zzf(zzb, zza, list.get(i));
                i++;
            }
            return i2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zzg(zzb, list.get(i));
            i++;
        }
        return (AbstractC8323vk.m35190a(zza << 3, 9, 352) >>> 6) + i3 + (AbstractC8323vk.m35190a(i3, 9, 352) >>> 6);
    }

    private static boolean zzi(Object obj) {
        if (obj instanceof zziij) {
            return ((zziij) obj).zzbi();
        }
        if (obj instanceof zzihs) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzj(com.google.android.gms.internal.ads.zzigq r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.ads.zzijx r0 = r2.zzb()
            r3.getClass()
            com.google.android.gms.internal.ads.zzijx r1 = com.google.android.gms.internal.ads.zzijx.zza
            com.google.android.gms.internal.ads.zzijy r1 = com.google.android.gms.internal.ads.zzijy.INT
            com.google.android.gms.internal.ads.zzijy r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L41;
                case 1: goto L3e;
                case 2: goto L3b;
                case 3: goto L38;
                case 4: goto L35;
                case 5: goto L32;
                case 6: goto L29;
                case 7: goto L20;
                case 8: goto L17;
                default: goto L16;
            }
        L16:
            goto L46
        L17:
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zziii
            if (r0 != 0) goto L1f
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzihs
            if (r0 == 0) goto L46
        L1f:
            return
        L20:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L28
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzihg
            if (r0 == 0) goto L46
        L28:
            return
        L29:
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzifx
            if (r0 != 0) goto L31
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L46
        L31:
            return
        L32:
            boolean r0 = r3 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r3 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r3 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r3 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r3 instanceof java.lang.Integer
        L43:
            if (r0 == 0) goto L46
            return
        L46:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.ads.zzijx r2 = r2.zzb()
            com.google.android.gms.internal.ads.zzijy r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzigr.zzj(com.google.android.gms.internal.ads.zzigq, java.lang.Object):void");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzigr zzigrVar = new zzigr();
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry zzb = zzijeVar.zzb(i);
            zzigq zza = ((zzijb) zzb).zza();
            Object value = zzb.getValue();
            if (!zza.zzd()) {
                zzj(zza, value);
            } else {
                if (!(value instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                List list = (List) value;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i2 = 0; i2 < size2; i2++) {
                    Object obj = list.get(i2);
                    zzj(zza, obj);
                    arrayList.add(obj);
                }
                value = arrayList;
            }
            if (value instanceof zzihs) {
                zzigrVar.zzc = true;
            }
            zzigrVar.zza.zzc(zza, value);
        }
        zzigrVar.zzc = this.zzc;
        return zzigrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzigr)) {
            return false;
        }
        zzije zzijeVar = this.zza;
        zzije zzijeVar2 = ((zzigr) obj).zza;
        if (zzijeVar.size() != zzijeVar2.size() || !zzijeVar.keySet().equals(zzijeVar2.keySet())) {
            return false;
        }
        for (Map.Entry entry : zzijeVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = zzijeVar2.get(key);
            if (!(value == obj2 ? true : (value == null || obj2 == null) ? false : value instanceof zzihs ? value.equals(obj2) : obj2 instanceof zzihs ? obj2.equals(value) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i = 0; i < size; i++) {
            Object value = zzijeVar.zzb(i).getValue();
            if (value instanceof zzihc) {
                ((zzihc) value).zzbm();
            }
        }
        zzijeVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzije zzijeVar = this.zza;
        return zzijeVar.isEmpty() ? Collections.emptyIterator() : this.zzc ? new zzihr(zzijeVar.entrySet().iterator()) : zzijeVar.entrySet().iterator();
    }

    public final boolean zzd() {
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry zzb = zzijeVar.zzb(i);
            zzigq zza = ((zzijb) zzb).zza();
            if (zza.zzc() == zzijy.MESSAGE) {
                if (zza.zzd()) {
                    List list = (List) zzb.getValue();
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (!zzi(list.get(i2))) {
                            return false;
                        }
                    }
                } else if (!zzi(zzb.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    private zzigr(boolean z) {
        zzb();
        zzb();
    }
}
