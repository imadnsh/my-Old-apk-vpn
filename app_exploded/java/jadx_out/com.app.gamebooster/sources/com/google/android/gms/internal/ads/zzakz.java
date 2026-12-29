package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzakz {
    public byte[] zzO;
    public zzaib zzV;
    public boolean zzX;
    public zzaia zzZ;
    public boolean zza;
    public zzv zzaa;
    public int zzab;
    private int zzac;
    private boolean zzad;
    private boolean zzae;
    public String zzb;
    public String zzc;
    public int zzd;
    public long zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public boolean zzi;
    public byte[] zzj;
    public zzahz zzk;
    public byte[] zzl;
    public zzq zzm;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = -1;
    public int zzs = 0;
    public int zzt = -1;
    public float zzu = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float zzv = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float zzw = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public byte[] zzx = null;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = -1;
    public int zzC = 1000;
    public int zzD = 200;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public float zzN = -1.0f;
    public int zzP = 1;
    public int zzQ = -1;
    public int zzR = -1;
    public int zzS = 8000;
    public long zzT = 0;
    public long zzU = 0;
    public boolean zzW = false;
    public boolean zzY = true;
    private String zzaf = "eng";

    private static Pair zzh(zzey zzeyVar) throws zzat {
        try {
            zzeyVar.zzk(16);
            long zzA = zzeyVar.zzA();
            if (zzA == 1482049860) {
                return new Pair(MimeTypes.VIDEO_DIVX, null);
            }
            if (zzA == 859189832) {
                return new Pair(MimeTypes.VIDEO_H263, null);
            }
            if (zzA != 826496599) {
                zzeh.zzc("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
            }
            int zzg = zzeyVar.zzg() + 20;
            byte[] zzi = zzeyVar.zzi();
            while (true) {
                int length = zzi.length;
                if (zzg >= length - 4) {
                    throw zzat.zzb("Failed to find FourCC VC1 initialization data", null);
                }
                int i = zzg + 1;
                if (zzi[zzg] == 0 && zzi[i] == 0 && zzi[zzg + 2] == 1 && zzi[zzg + 3] == 15) {
                    return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(zzi, zzg, length)));
                }
                zzg = i;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing FourCC private data", null);
        }
    }

    private static List zzi(byte[] bArr) throws zzat {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i3 = 0;
            int i4 = 1;
            while (true) {
                int i5 = bArr[i4];
                i4++;
                i = i5 & 255;
                if (i != 255) {
                    break;
                }
                i3 += 255;
            }
            int i6 = i3 + i;
            int i7 = 0;
            while (true) {
                int i8 = bArr[i4];
                i4++;
                i2 = i8 & 255;
                if (i2 != 255) {
                    break;
                }
                i7 += 255;
            }
            int i9 = i7 + i2;
            if (bArr[i4] != 1) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i4, bArr2, 0, i6);
            int i10 = i4 + i6;
            if (bArr[i10] != 3) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing vorbis codec private", null);
        }
    }

    private final boolean zzj(zzey zzeyVar) throws zzat {
        UUID uuid;
        UUID uuid2;
        try {
            int zzu = zzeyVar.zzu();
            if (zzu == 1) {
                return true;
            }
            if (zzu == 65534) {
                zzeyVar.zzh(20);
                int zzI = zzeyVar.zzI();
                if (zzfx.zza(zzI, this.zzP)) {
                    this.zzR = zzfx.zzb(zzI);
                }
                long zzD = zzeyVar.zzD();
                uuid = zzala.zzf;
                if (zzD == uuid.getMostSignificantBits()) {
                    long zzD2 = zzeyVar.zzD();
                    uuid2 = zzala.zzf;
                    if (zzD2 == uuid2.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing MS/ACM codec private", null);
        }
    }

    private final byte[] zzk(String str) throws zzat {
        byte[] bArr = this.zzl;
        if (bArr != null) {
            return bArr;
        }
        throw zzat.zzb("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0300, code lost:
    
        if (r2 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0307, code lost:
    
        r4 = r1;
        r1 = r2;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x031f, code lost:
    
        if (r2 == 0) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x04e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(int r25) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 2052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakz.zza(int):void");
    }

    public final /* synthetic */ void zzb(SparseArray sparseArray, long j, long j2, long j3) {
        char c;
        long j4;
        long zza;
        long zza2;
        long j5;
        zzap zzg;
        if (this.zzf != 2) {
            return;
        }
        List list = (List) sparseArray.get(this.zzd);
        if (this.zzae || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            c = 0;
            zza = C1848C.TIME_UNSET;
            j4 = C1848C.TIME_UNSET;
        } else {
            int min = Math.min(list.size(), 20);
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            int i = -1;
            int i2 = 0;
            while (i2 < min) {
                zzakx zzakxVar = (zzakx) list.get(i2);
                if (zzakxVar.zza() > 10000000) {
                    break;
                }
                int i3 = i2 + 1;
                if (i2 < list.size() - 1) {
                    zzakx zzakxVar2 = (zzakx) list.get(i3);
                    long zzb = zzakxVar2.zzb() + zzakxVar2.zzc();
                    long zzb2 = zzakxVar.zzb() + zzakxVar.zzc();
                    zza2 = zzakxVar2.zza() - zzakxVar.zza();
                    j5 = zzb - zzb2;
                } else {
                    long zzb3 = zzakxVar.zzb() + zzakxVar.zzc();
                    zza2 = j - zzakxVar.zza();
                    j5 = (j2 + j3) - zzb3;
                }
                long j6 = zza2;
                if (j6 > 0) {
                    double d2 = j5 / j6;
                    if (d2 > d) {
                        i = i2;
                        d = d2;
                    }
                }
                i2 = i3;
            }
            c = 0;
            j4 = C1848C.TIME_UNSET;
            zza = i == -1 ? -9223372036854775807L : ((zzakx) list.get(i)).zza();
        }
        if (zza != j4) {
            zzv zzvVar = this.zzaa;
            zzvVar.getClass();
            zzap zzapVar = zzvVar.zzl;
            zzajr zzajrVar = new zzajr(zza);
            if (zzapVar == null) {
                zzao[] zzaoVarArr = new zzao[1];
                zzaoVarArr[c] = zzajrVar;
                zzg = new zzap(j4, zzaoVarArr);
            } else {
                zzao[] zzaoVarArr2 = new zzao[1];
                zzaoVarArr2[c] = zzajrVar;
                zzg = zzapVar.zzg(zzaoVarArr2);
            }
            zzt zza3 = this.zzaa.zza();
            zza3.zzl(zzg);
            this.zzaa = zza3.zzQ();
            this.zzae = true;
        }
    }

    public final /* synthetic */ void zzc(LongSparseArray longSparseArray) {
        if (this.zzad || longSparseArray.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zzaku zzakuVar = (zzaku) longSparseArray.valueAt(i);
            long j = zzakuVar.zze;
            if (j == 0 || j == this.zze) {
                zzajm zzajmVar = new zzajm();
                zzajmVar.zza(zzfq.zzr(zzakuVar.zzb));
                zzajmVar.zzb(zzfq.zzr(zzakuVar.zzc));
                zzajmVar.zzc(zzakuVar.zzd);
                if (zzakuVar.zzf != null) {
                    zzajmVar.zzd(new zzx(zzakuVar.zzg, zzakuVar.zzf));
                }
                arrayList.add(zzajmVar.zze());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        zzv zzvVar = this.zzaa;
        zzvVar.getClass();
        zzt zza = zzvVar.zza();
        zzap zzapVar = zzvVar.zzl;
        zza.zzl(zzapVar != null ? zzapVar.zzg((zzao[]) arrayList.toArray(new zzajn[0])) : new zzap(arrayList));
        this.zzaa = zza.zzQ();
        this.zzad = true;
    }

    public final /* synthetic */ void zzd() {
        this.zzZ.getClass();
    }

    public final /* synthetic */ int zze() {
        return this.zzac;
    }

    public final /* synthetic */ void zzf(int i) {
        this.zzac = i;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzaf = str;
    }
}
