package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzifr extends zzifu {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzifr(byte[] bArr, int i, int i2) {
        super(null);
        zzifx.zzD(i, i + i2, bArr.length);
        this.zzb = bArr;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i, int i2) {
        int zzD = zzifx.zzD(i, i2, this.zzd);
        return zzD == 0 ? zzifx.zza : new zzifr(this.zzb, this.zzc + i, zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i, int i2) {
        int zzD = zzifx.zzD(i, i2, this.zzd);
        return zzD == 0 ? zzifx.zza : new zzifr(this.zzb, this.zzc + i, zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, this.zzc + i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        return ByteBuffer.wrap(this.zzb, this.zzc, this.zzd).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        zzifoVar.zza(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(this.zzb, this.zzc, this.zzd, charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        byte[] bArr = this.zzb;
        int i = this.zzc;
        return zzijw.zzb(bArr, i, this.zzd + i);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        return ((zzifxVar instanceof zzifv) || (zzifxVar instanceof zzifr)) ? zzk(zzifxVar, 0, this.zzd) : zzifxVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifu
    public final boolean zzk(zzifx zzifxVar, int i, int i2) {
        if (i2 > zzifxVar.zzb()) {
            int i3 = this.zzd;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 18 + String.valueOf(i3).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(i3);
            throw new IllegalArgumentException(sb.toString());
        }
        int i4 = i + i2;
        if (i4 > zzifxVar.zzb()) {
            int zzb = zzifxVar.zzb();
            int length = String.valueOf(i).length();
            StringBuilder sb2 = new StringBuilder(length + 24 + String.valueOf(i2).length() + 2 + String.valueOf(zzb).length());
            AbstractC13186t92.m34598p(i, i2, "Ran off end of other: ", ", ", sb2);
            throw new IllegalArgumentException(AbstractC13186t92.m34591i(zzb, ", ", sb2));
        }
        if (zzifxVar instanceof zzifv) {
            return zzifx.zzE(this.zzb, this.zzc, ((zzifv) zzifxVar).zzn(), i, i2);
        }
        if (zzifxVar instanceof zzifr) {
            zzifr zzifrVar = (zzifr) zzifxVar;
            return zzifx.zzE(this.zzb, this.zzc, zzifrVar.zzb, zzifrVar.zzc + i, i2);
        }
        zzifx zzd = zzifxVar.zzd(i, i4);
        int i5 = this.zzc;
        return zzd.equals(zzd(i5, i2 + i5));
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i, int i2, int i3) {
        return zzihp.zzc(i, this.zzb, this.zzc + i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        return zzigb.zzJ(this.zzb, this.zzc, this.zzd, true);
    }

    public final /* synthetic */ byte[] zzn() {
        return this.zzb;
    }

    public final /* synthetic */ int zzo() {
        return this.zzc;
    }
}
