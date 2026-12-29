package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziiy extends zzifx {
    static final int[] zzb = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzifx zzd;
    private final zzifx zze;
    private final int zzf;
    private final int zzg;

    public /* synthetic */ zziiy(zzifx zzifxVar, zzifx zzifxVar2, byte[] bArr) {
        this(zzifxVar, zzifxVar2);
    }

    private static zzifx zzG(zzifx zzifxVar, zzifx zzifxVar2) {
        int zzb2 = zzifxVar.zzb();
        int zzb3 = zzifxVar2.zzb();
        byte[] bArr = new byte[zzb2 + zzb3];
        zzifxVar.zzz(bArr, 0, 0, zzb2);
        zzifxVar2.zzz(bArr, 0, zzb2, zzb3);
        return zzifx.zzv(bArr);
    }

    public static zzifx zzk(zzifx zzifxVar, zzifx zzifxVar2) {
        if (zzifxVar2.zzb() == 0) {
            return zzifxVar;
        }
        if (zzifxVar.zzb() == 0) {
            return zzifxVar2;
        }
        int zzb2 = zzifxVar2.zzb() + zzifxVar.zzb();
        if (zzb2 < 128) {
            return zzG(zzifxVar, zzifxVar2);
        }
        if (zzifxVar instanceof zziiy) {
            zziiy zziiyVar = (zziiy) zzifxVar;
            zzifx zzifxVar3 = zziiyVar.zze;
            if (zzifxVar2.zzb() + zzifxVar3.zzb() < 128) {
                return new zziiy(zziiyVar.zzd, zzG(zzifxVar3, zzifxVar2));
            }
            zzifx zzifxVar4 = zziiyVar.zzd;
            if (zzifxVar4.zzp() > zzifxVar3.zzp() && zziiyVar.zzg > zzifxVar2.zzp()) {
                return new zziiy(zzifxVar4, new zziiy(zzifxVar3, zzifxVar2));
            }
        }
        return zzb2 >= zzn(Math.max(zzifxVar.zzp(), zzifxVar2.zzp()) + 1) ? new zziiy(zzifxVar, zzifxVar2) : zziiw.zza(zzifxVar, zzifxVar2, new ArrayDeque());
    }

    public static int zzn(int i) {
        int[] iArr = zzb;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzifx, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zziiv(this);
    }

    public final /* synthetic */ zzifx zzF() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i) {
        int i2 = this.zzf;
        return i < i2 ? this.zzd.zza(i) : this.zze.zza(i - i2);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i, int i2) {
        return zzd(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i, int i2) {
        int i3 = this.zzc;
        int zzD = zzifx.zzD(i, i2, i3);
        if (zzD == 0) {
            return zzifx.zza;
        }
        if (zzD == i3) {
            return this;
        }
        int i4 = this.zzf;
        if (i2 <= i4) {
            return this.zzd.zzc(i, i2);
        }
        int i5 = i2 - i4;
        if (i >= i4) {
            return this.zze.zzc(i - i4, i5);
        }
        zzifx zzifxVar = this.zzd;
        return new zziiy(zzifxVar.zzc(i, zzifxVar.zzb()), this.zze.zzc(0, i5));
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            this.zzd.zze(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.zze.zze(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.zzd.zze(bArr, i, i2, i6);
            this.zze.zze(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        this.zzd.zzg(zzifoVar);
        this.zze.zzg(zzifoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        zziix zziixVar = new zziix(this, null);
        while (zziixVar.hasNext()) {
            if (!zziixVar.next().zzi()) {
                return zzijw.zza(zzA());
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        byte[] bArr = null;
        zziix zziixVar = new zziix(this, bArr);
        zzifu next = zziixVar.next();
        zziix zziixVar2 = new zziix(zzifxVar, bArr);
        zzifu next2 = zziixVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int zzb2 = next.zzb() - i;
            int zzb3 = next2.zzb() - i2;
            int min = Math.min(zzb2, zzb3);
            if (!(i == 0 ? next.zzk(next2, i2, min) : next2.zzk(next, i, min))) {
                return false;
            }
            i3 += min;
            int i4 = this.zzc;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == zzb2) {
                i = 0;
                next = zziixVar.next();
            } else {
                i += min;
                next = next;
            }
            if (min == zzb3) {
                next2 = zziixVar2.next();
                i2 = 0;
            } else {
                i2 += min;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzl(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzl(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzl(this.zzd.zzl(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        ArrayList arrayList = new ArrayList();
        zziix zziixVar = new zziix(this, null);
        while (zziixVar.hasNext()) {
            arrayList.add(zziixVar.next().zzf());
        }
        return zzigb.zzI(new zzihv(arrayList), 4096);
    }

    public final /* synthetic */ zzifx zzo() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzp() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzq() {
        return this.zzc >= zzn(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    /* renamed from: zzr */
    public final zzifs iterator() {
        return new zziiv(this);
    }

    private zziiy(zzifx zzifxVar, zzifx zzifxVar2) {
        this.zzd = zzifxVar;
        this.zze = zzifxVar2;
        int zzb2 = zzifxVar.zzb();
        this.zzf = zzb2;
        this.zzc = zzifxVar2.zzb() + zzb2;
        this.zzg = Math.max(zzifxVar.zzp(), zzifxVar2.zzp()) + 1;
    }
}
