package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzija {
    public static final /* synthetic */ int zza = 0;
    private static final zzijk zzb = new zzijm();

    public static int zzA(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((AbstractC8323vk.m35190a(i << 3, 9, 352) >>> 6) + 8) * size;
    }

    @Deprecated
    public static int zzB(int i, zziii zziiiVar, zziiz zziizVar) {
        int numberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return numberOfLeadingZeros + numberOfLeadingZeros + ((zzifg) zziiiVar).zzaT(zziizVar);
    }

    public static zzijk zzC() {
        return zzb;
    }

    public static boolean zzD(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzE(zzign zzignVar, Object obj, Object obj2) {
        if (((zzigy) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzF(zzijk zzijkVar, Object obj, Object obj2) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVar = zzihcVar.zzt;
        zzijl zzijlVar2 = ((zzihc) obj2).zzt;
        if (!zzijl.zza().equals(zzijlVar2)) {
            if (zzijl.zza().equals(zzijlVar)) {
                zzijlVar = zzijl.zzc(zzijlVar, zzijlVar2);
            } else {
                zzijlVar.zzm(zzijlVar2);
            }
        }
        zzihcVar.zzt = zzijlVar;
    }

    public static Object zzG(Object obj, int i, List list, zzihi zzihiVar, Object obj2, zzijk zzijkVar) {
        if (zzihiVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!zzihiVar.zza(intValue)) {
                    obj2 = zzH(obj, i, intValue, obj2, zzijkVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int intValue2 = num.intValue();
            if (zzihiVar.zza(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = zzH(obj, i, intValue2, obj2, zzijkVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object zzH(Object obj, int i, int i2, Object obj2, zzijk zzijkVar) {
        if (obj2 == null) {
            obj2 = zzijm.zzj(obj);
        }
        zzijm.zzi((zzijl) obj2, i, i2);
        return obj2;
    }

    public static void zza(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzC(i, list, z);
    }

    public static void zzb(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzB(i, list, z);
    }

    public static void zzc(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzy(i, list, z);
    }

    public static void zzd(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzz(i, list, z);
    }

    public static void zze(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzL(i, list, z);
    }

    public static void zzf(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzA(i, list, z);
    }

    public static void zzg(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzJ(i, list, z);
    }

    public static void zzh(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzw(i, list, z);
    }

    public static void zzi(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzH(i, list, z);
    }

    public static void zzj(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzK(i, list, z);
    }

    public static void zzk(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzx(i, list, z);
    }

    public static void zzl(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzI(i, list, z);
    }

    public static void zzm(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzD(i, list, z);
    }

    public static void zzn(int i, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzE(i, list, z);
    }

    public static void zzo(int i, List list, zzigi zzigiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzF(i, list);
    }

    public static void zzp(int i, List list, zzigi zzigiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzG(i, list);
    }

    public static void zzq(int i, List list, zzigi zzigiVar, zziiz zziizVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzigiVar.zzr(i, list.get(i2), zziizVar);
        }
    }

    public static void zzr(int i, List list, zzigi zzigiVar, zziiz zziizVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzigiVar.zzs(i, list.get(i2), zziizVar);
        }
    }

    public static int zzs(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        zziia zziiaVar = (zziia) list;
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC8323vk.m35191b(9, 640, zziiaVar.zzc(i)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        zziia zziiaVar = (zziia) list;
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC8323vk.m35191b(9, 640, zziiaVar.zzc(i)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += AbstractC8323vk.m35191b(9, 640, (longValue >> 63) ^ (longValue + longValue)) >>> 6;
                i++;
            }
            return i2;
        }
        zziia zziiaVar = (zziia) list;
        int i3 = 0;
        while (i < size) {
            long zzc = zziiaVar.zzc(i);
            i3 += AbstractC8323vk.m35191b(9, 640, (zzc >> 63) ^ (zzc + zzc)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzv(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC8323vk.m35191b(9, 640, ((Integer) list.get(i)).intValue()) >>> 6;
                i++;
            }
            return i2;
        }
        zzihd zzihdVar = (zzihd) list;
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC8323vk.m35191b(9, 640, zzihdVar.zzf(i)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzw(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC8323vk.m35191b(9, 640, ((Integer) list.get(i)).intValue()) >>> 6;
                i++;
            }
            return i2;
        }
        zzihd zzihdVar = (zzihd) list;
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC8323vk.m35191b(9, 640, zzihdVar.zzf(i)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzx(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int i2 = 0;
            while (i < size) {
                i2 += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        zzihd zzihdVar = (zzihd) list;
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC8323vk.m35190a(zzihdVar.zzf(i), 9, 352) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzy(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += AbstractC8323vk.m35190a((intValue >> 31) ^ (intValue + intValue), 9, 352) >>> 6;
                i++;
            }
            return i2;
        }
        zzihd zzihdVar = (zzihd) list;
        int i3 = 0;
        while (i < size) {
            int zzf = zzihdVar.zzf(i);
            i3 += AbstractC8323vk.m35190a((zzf >> 31) ^ (zzf + zzf), 9, 352) >>> 6;
            i++;
        }
        return i3;
    }

    public static int zzz(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((AbstractC8323vk.m35190a(i << 3, 9, 352) >>> 6) + 4) * size;
    }
}
