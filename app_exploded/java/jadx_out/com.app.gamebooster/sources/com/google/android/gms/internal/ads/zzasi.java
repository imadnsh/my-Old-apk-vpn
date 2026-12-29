package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.ironsource.InterfaceC5284s1;
import com.vungle.ads.internal.protos.Sdk;
import java.math.RoundingMode;
import org.apache.commons.net.imap.IMAP;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzasi implements zzasj {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, IMAP.DEFAULT_PORT, 157, 173, 190, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, TelnetCommand.f54354DO, 279, 307, 337, 371, InterfaceC5284s1.a.b.f37203h, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzagr zzc;
    private final zzaia zzd;
    private final zzasn zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzey zzh;
    private final int zzi;
    private final zzv zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzasi(zzagr zzagrVar, zzaia zzaiaVar, zzasn zzasnVar) throws zzat {
        this.zzc = zzagrVar;
        this.zzd = zzaiaVar;
        this.zze = zzasnVar;
        int max = Math.max(1, zzasnVar.zzc / 10);
        this.zzi = max;
        zzey zzeyVar = new zzey(zzasnVar.zzf);
        zzeyVar.zzu();
        int zzu = zzeyVar.zzu();
        this.zzf = zzu;
        int i = zzasnVar.zzb;
        int i2 = zzasnVar.zzd;
        int m4798e = AbstractC9327Mm1.m4798e(i2 - (i * 4), 8, zzasnVar.zze * i, 1);
        if (zzu != m4798e) {
            throw zzat.zzb(AbstractC9327Mm1.m4804k(m4798e, zzu, "Expected frames per block: ", "; got: ", new StringBuilder(String.valueOf(m4798e).length() + 34 + String.valueOf(zzu).length())), null);
        }
        String str = zzfq.zza;
        int i3 = ((max + zzu) - 1) / zzu;
        this.zzg = new byte[i2 * i3];
        this.zzh = new zzey((zzu + zzu) * i * i3);
        int i4 = ((zzasnVar.zzc * zzasnVar.zzd) * 8) / zzu;
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.AUDIO_RAW);
        zztVar.zzi(i4);
        zztVar.zzj(i4);
        zztVar.zzp((max + max) * i);
        zztVar.zzH(zzasnVar.zzb);
        zztVar.zzI(zzfx.zzb(zzasnVar.zzg));
        zztVar.zzJ(zzasnVar.zzc);
        zztVar.zzK(2);
        this.zzj = zztVar.zzQ();
    }

    private final void zzd(int i) {
        long zzw = this.zzl + zzfq.zzw(this.zzn, C1848C.MICROS_PER_SECOND, this.zze.zzc, RoundingMode.DOWN);
        int zzf = zzf(i);
        this.zzd.zze(zzw, 1, zzf, this.zzm - zzf, null);
        this.zzn += i;
        this.zzm -= zzf;
    }

    private final int zze(int i) {
        int i2 = this.zze.zzb;
        return i / (i2 + i2);
    }

    private final int zzf(int i) {
        return (i + i) * this.zze.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zza(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zzb(int i, long j) {
        zzasq zzasqVar = new zzasq(this.zze, this.zzf, i, j);
        this.zzc.zzx(zzasqVar);
        zzaia zzaiaVar = this.zzd;
        zzaiaVar.zzD(this.zzj);
        zzaiaVar.zzU(zzasqVar.zza());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003c -> B:3:0x0021). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzasj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzagp r25, long r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzasi.zzc(com.google.android.gms.internal.ads.zzagp, long):boolean");
    }
}
