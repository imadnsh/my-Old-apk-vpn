package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzifv extends zzifu {
    private final byte[] zzb;

    public zzifv(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i, int i2) {
        byte[] bArr = this.zzb;
        int zzD = zzifx.zzD(i, i2, bArr.length);
        return zzD == 0 ? zzifx.zza : new zzifr(bArr, i, zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i, int i2) {
        byte[] bArr = this.zzb;
        int zzD = zzifx.zzD(i, i2, bArr.length);
        return zzD == 0 ? zzifx.zza : new zzifr(bArr, i, zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        return ByteBuffer.wrap(this.zzb).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        byte[] bArr = this.zzb;
        zzifoVar.zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(this.zzb, charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        return zzijw.zza(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        return zzifxVar instanceof zzifv ? Arrays.equals(this.zzb, ((zzifv) zzifxVar).zzb) : zzifxVar instanceof zzifr ? zzk(zzifxVar, 0, this.zzb.length) : zzifxVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifu
    public final boolean zzk(zzifx zzifxVar, int i, int i2) {
        if (i2 > zzifxVar.zzb()) {
            byte[] bArr = this.zzb;
            int length = String.valueOf(i2).length();
            int length2 = bArr.length;
            StringBuilder sb = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 <= zzifxVar.zzb()) {
            if (zzifxVar instanceof zzifv) {
                return zzifx.zzE(this.zzb, 0, ((zzifv) zzifxVar).zzb, i, i2);
            }
            if (!(zzifxVar instanceof zzifr)) {
                return zzifxVar.zzd(i, i3).equals(zzd(0, i2));
            }
            zzifr zzifrVar = (zzifr) zzifxVar;
            return zzifx.zzE(this.zzb, 0, zzifrVar.zzn(), zzifrVar.zzo() + i, i2);
        }
        int zzb = zzifxVar.zzb();
        int length3 = String.valueOf(i).length();
        StringBuilder sb2 = new StringBuilder(length3 + 24 + String.valueOf(i2).length() + 2 + String.valueOf(zzb).length());
        AbstractC13186t92.m34598p(i, i2, "Ran off end of other: ", ", ", sb2);
        throw new IllegalArgumentException(AbstractC13186t92.m34591i(zzb, ", ", sb2));
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i, int i2, int i3) {
        return zzihp.zzc(i, this.zzb, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        byte[] bArr = this.zzb;
        return zzigb.zzJ(bArr, 0, bArr.length, true);
    }

    public final /* synthetic */ byte[] zzn() {
        return this.zzb;
    }
}
