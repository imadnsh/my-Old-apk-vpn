package com.google.android.gms.internal.ads;

import java.util.Comparator;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxf implements Comparator {
    private final boolean zza;

    public zzaxf(boolean z) {
        this.zza = z;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparator comparator;
        Object zzn;
        Object zzn2;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int m4671t = MA2.m4671t((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        int i9 = i8 % 496612959;
        zzaxj zzaxjVar = (zzaxj) obj;
        zzaxj zzaxjVar2 = (zzaxj) obj2;
        int i10 = zzaxjVar.zza;
        if (i10 != zzaxjVar2.zza) {
            throw new IllegalArgumentException();
        }
        int i11 = i9 ^ m4671t;
        try {
            if (i10 == 0) {
                throw null;
            }
            switch (i10 + i11) {
                case 0:
                    return 0;
                case 1:
                    if (this.zza) {
                        return zzaxjVar.zzl() != zzaxjVar2.zzl() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(zzaxjVar.zzm(), zzaxjVar2.zzm());
                case 3:
                    comparator = zzawn.zzc;
                    zzn = zzaxjVar.zzn();
                    zzn2 = zzaxjVar2.zzn();
                    break;
                case 4:
                    zzn = zzaxjVar.zzo();
                    zzn2 = zzaxjVar2.zzo();
                    comparator = zzgyl.zza(this);
                    break;
                case 5:
                    if (this.zza) {
                        return zzaxjVar.zzp() != zzaxjVar2.zzp() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 6:
                    return Double.compare(zzaxjVar.zzq(), zzaxjVar2.zzq());
                default:
                    return 0;
            }
            return comparator.compare(zzn, zzn2);
        } catch (zzaxg e) {
            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
        }
    }
}
