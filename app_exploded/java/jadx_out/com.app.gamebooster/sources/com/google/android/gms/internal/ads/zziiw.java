package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziiw {
    public static final /* synthetic */ zzifx zza(zzifx zzifxVar, zzifx zzifxVar2, ArrayDeque arrayDeque) {
        zzb(zzifxVar, arrayDeque);
        zzb(zzifxVar2, arrayDeque);
        zzifx zzifxVar3 = (zzifx) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzifxVar3 = new zziiy((zzifx) arrayDeque.pop(), zzifxVar3, null);
        }
        return zzifxVar3;
    }

    private static final void zzb(zzifx zzifxVar, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (!zzifxVar.zzq()) {
            if (!(zzifxVar instanceof zziiy)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzifxVar.getClass())));
            }
            zziiy zziiyVar = (zziiy) zzifxVar;
            zzb(zziiyVar.zzo(), arrayDeque);
            zzb(zziiyVar.zzF(), arrayDeque);
            return;
        }
        int zzc = zzc(zzifxVar.zzb(), arrayDeque);
        int zzn = zziiy.zzn(zzc + 1);
        if (arrayDeque.isEmpty() || ((zzifx) arrayDeque.peek()).zzb() >= zzn) {
            arrayDeque.push(zzifxVar);
            return;
        }
        int zzn2 = zziiy.zzn(zzc);
        zzifx zzifxVar2 = (zzifx) arrayDeque.pop();
        while (true) {
            bArr = null;
            if (arrayDeque.isEmpty() || ((zzifx) arrayDeque.peek()).zzb() >= zzn2) {
                break;
            } else {
                zzifxVar2 = new zziiy((zzifx) arrayDeque.pop(), zzifxVar2, bArr);
            }
        }
        zziiy zziiyVar2 = new zziiy(zzifxVar2, zzifxVar, bArr);
        while (!arrayDeque.isEmpty()) {
            if (((zzifx) arrayDeque.peek()).zzb() >= zziiy.zzn(zzc(zziiyVar2.zzb(), arrayDeque) + 1)) {
                break;
            } else {
                zziiyVar2 = new zziiy((zzifx) arrayDeque.pop(), zziiyVar2, bArr);
            }
        }
        arrayDeque.push(zziiyVar2);
    }

    private static final int zzc(int i, ArrayDeque arrayDeque) {
        int binarySearch = Arrays.binarySearch(zziiy.zzb, i);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }
}
