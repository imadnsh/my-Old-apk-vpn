package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.net.telnet.TelnetCommand;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzala implements zzago {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final UUID zzf;
    private static final Map zzg;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private boolean zzE;
    private boolean zzF;
    private zzaku zzG;
    private zzakz zzH;
    private boolean zzI;
    private int zzJ;
    private long zzK;
    private final SparseArray zzL;
    private boolean zzM;
    private long zzN;
    private int zzO;
    private long zzP;
    private long zzQ;
    private int zzR;
    private boolean zzS;
    private long zzT;
    private long zzU;
    private long zzV;
    private boolean zzW;
    private long zzX;
    private boolean zzY;
    private long zzZ;
    private boolean zzaa;
    private int zzab;
    private long zzac;
    private long zzad;
    private int zzae;
    private int zzaf;
    private int[] zzag;
    private int zzah;
    private int zzai;
    private int zzaj;
    private int zzak;
    private boolean zzal;
    private long zzam;
    private int zzan;
    private int zzao;
    private int zzap;
    private boolean zzaq;
    private boolean zzar;
    private boolean zzas;
    private int zzat;
    private byte zzau;
    private boolean zzav;
    private zzagr zzaw;
    private final zzaks zzax;
    private final zzalc zzh;
    private final SparseArray zzi;
    private final LongSparseArray zzj;
    private final boolean zzk;
    private final boolean zzl;
    private final boolean zzm;
    private final zzaof zzn;
    private final zzey zzo;
    private final zzey zzp;
    private final zzey zzq;
    private final zzey zzr;
    private final zzey zzs;
    private final zzey zzt;
    private final zzey zzu;
    private final zzey zzv;
    private final zzey zzw;
    private final zzey zzx;
    private ByteBuffer zzy;
    private long zzz;

    static {
        String str = zzfq.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", 270);
        zzg = Collections.unmodifiableMap(hashMap);
    }

    @Deprecated
    public zzala() {
        this(new zzaks(), 2, zzaof.zza);
    }

    private final long zzA(long j) throws zzat {
        long j2 = this.zzB;
        if (j2 != C1848C.TIME_UNSET) {
            return zzfq.zzw(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw zzat.zzb("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static int[] zzB(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    private final void zzC() {
        if (!this.zzF) {
            return;
        }
        if (this.zzV != -1 && !this.zzY) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i >= sparseArray.size()) {
                zzagr zzagrVar = this.zzaw;
                zzagrVar.getClass();
                zzagrVar.zzw();
                this.zzF = false;
                return;
            }
            if (((zzakz) sparseArray.valueAt(i)).zzW) {
                return;
            } else {
                i++;
            }
        }
    }

    private final void zzD(zzakz zzakzVar) {
        zzakzVar.zzc(this.zzj);
        zzakzVar.zzb(this.zzL, this.zzD, this.zzA, this.zzz);
    }

    private final void zzq(int i) throws zzat {
        if (this.zzG != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in an EditionEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzr(int i) throws zzat {
        if (this.zzH != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzs(int i) throws zzat {
        if (this.zzM) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a Cues");
        throw zzat.zzb(sb.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzt(com.google.android.gms.internal.ads.zzakz r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzt(com.google.android.gms.internal.ads.zzakz, long, int, int, int):void");
    }

    private final void zzu(zzagp zzagpVar, int i) throws IOException {
        zzey zzeyVar = this.zzq;
        if (zzeyVar.zze() >= i) {
            return;
        }
        if (zzeyVar.zzj() < i) {
            int zzj = zzeyVar.zzj();
            zzeyVar.zzc(Math.max(zzj + zzj, i));
        }
        zzagpVar.zzc(zzeyVar.zzi(), zzeyVar.zze(), i - zzeyVar.zze());
        zzeyVar.zzf(i);
    }

    private final int zzv(zzagp zzagpVar, zzakz zzakzVar, int i, boolean z) throws IOException {
        int i2;
        String str = zzakzVar.zzc;
        if ("S_TEXT/UTF8".equals(str)) {
            zzx(zzagpVar, zzb, i);
            int i3 = this.zzao;
            zzw();
            return i3;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            zzx(zzagpVar, zzd, i);
            int i4 = this.zzao;
            zzw();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            zzx(zzagpVar, zze, i);
            int i5 = this.zzao;
            zzw();
            return i5;
        }
        if (zzakzVar.zzW) {
            zzv zzvVar = zzakzVar.zzaa;
            zzvVar.getClass();
            zzv zzi = zzagn.zzi(zzagpVar, i, zzvVar);
            zzakzVar.zzaa = zzi;
            zzakzVar.zzZ.zzD(zzi);
            zzakzVar.zzW = false;
            zzC();
        }
        zzaia zzaiaVar = zzakzVar.zzZ;
        if (!this.zzaq) {
            if (zzakzVar.zzi) {
                this.zzaj &= -1073741825;
                if (!this.zzar) {
                    zzey zzeyVar = this.zzq;
                    zzagpVar.zzc(zzeyVar.zzi(), 0, 1);
                    this.zzan++;
                    if ((zzeyVar.zzi()[0] & 128) == 128) {
                        throw zzat.zzb("Extension bit is set in signal byte", null);
                    }
                    this.zzau = zzeyVar.zzi()[0];
                    this.zzar = true;
                }
                byte b = this.zzau;
                if ((b & 1) == 1) {
                    int i6 = b & 2;
                    this.zzaj |= 1073741824;
                    if (!this.zzav) {
                        zzey zzeyVar2 = this.zzv;
                        zzagpVar.zzc(zzeyVar2.zzi(), 0, 8);
                        this.zzan += 8;
                        this.zzav = true;
                        zzey zzeyVar3 = this.zzq;
                        zzeyVar3.zzi()[0] = (byte) ((i6 != 2 ? 0 : 128) | 8);
                        zzeyVar3.zzh(0);
                        zzaiaVar.zzd(zzeyVar3, 1, 1);
                        this.zzao++;
                        zzeyVar2.zzh(0);
                        zzaiaVar.zzd(zzeyVar2, 8, 1);
                        this.zzao += 8;
                    }
                    if (i6 == 2) {
                        if (!this.zzas) {
                            zzey zzeyVar4 = this.zzq;
                            zzagpVar.zzc(zzeyVar4.zzi(), 0, 1);
                            this.zzan++;
                            zzeyVar4.zzh(0);
                            this.zzat = zzeyVar4.zzs();
                            this.zzas = true;
                        }
                        int i7 = this.zzat * 4;
                        zzey zzeyVar5 = this.zzq;
                        zzeyVar5.zza(i7);
                        zzagpVar.zzc(zzeyVar5.zzi(), 0, i7);
                        this.zzan += i7;
                        int i8 = (this.zzat >> 1) + 1;
                        int i9 = (i8 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzy;
                        if (byteBuffer == null || byteBuffer.capacity() < i9) {
                            this.zzy = ByteBuffer.allocate(i9);
                        }
                        this.zzy.position(0);
                        this.zzy.putShort((short) i8);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            i2 = this.zzat;
                            if (i10 >= i2) {
                                break;
                            }
                            int zzH = zzeyVar5.zzH();
                            int i12 = zzH - i11;
                            if (i10 % 2 == 0) {
                                this.zzy.putShort((short) i12);
                            } else {
                                this.zzy.putInt(i12);
                            }
                            i10++;
                            i11 = zzH;
                        }
                        int i13 = (i - this.zzan) - i11;
                        if ((i2 & 1) == 1) {
                            this.zzy.putInt(i13);
                        } else {
                            this.zzy.putShort((short) i13);
                            this.zzy.putInt(0);
                        }
                        zzey zzeyVar6 = this.zzw;
                        zzeyVar6.zzb(this.zzy.array(), i9);
                        zzaiaVar.zzd(zzeyVar6, i9, 1);
                        this.zzao += i9;
                    }
                }
            } else {
                byte[] bArr = zzakzVar.zzj;
                if (bArr != null) {
                    this.zzt.zzb(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(zzakzVar.zzc) ? zzakzVar.zzh > 0 : z) {
                this.zzaj |= 268435456;
                this.zzx.zza(0);
                int zze2 = (this.zzt.zze() + i) - this.zzan;
                zzey zzeyVar7 = this.zzq;
                zzeyVar7.zza(4);
                zzeyVar7.zzi()[0] = (byte) ((zze2 >> 24) & 255);
                zzeyVar7.zzi()[1] = (byte) ((zze2 >> 16) & 255);
                zzeyVar7.zzi()[2] = (byte) ((zze2 >> 8) & 255);
                zzeyVar7.zzi()[3] = (byte) (zze2 & 255);
                zzaiaVar.zzd(zzeyVar7, 4, 2);
                this.zzao += 4;
            }
            this.zzaq = true;
        }
        zzey zzeyVar8 = this.zzt;
        int zze3 = zzeyVar8.zze() + i;
        String str2 = zzakzVar.zzc;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (zzakzVar.zzV != null) {
                zzgvz.zzh(zzeyVar8.zze() == 0);
                zzakzVar.zzV.zzb(zzagpVar);
            }
            while (true) {
                int i14 = this.zzan;
                if (i14 >= zze3) {
                    break;
                }
                int zzz = zzz(zzagpVar, zzaiaVar, zze3 - i14);
                this.zzan += zzz;
                this.zzao += zzz;
            }
        } else {
            zzey zzeyVar9 = this.zzp;
            byte[] zzi2 = zzeyVar9.zzi();
            zzi2[0] = 0;
            zzi2[1] = 0;
            zzi2[2] = 0;
            int i15 = zzakzVar.zzab;
            int i16 = 4 - i15;
            while (this.zzan < zze3) {
                int i17 = this.zzap;
                if (i17 == 0) {
                    int min = Math.min(i15, zzeyVar8.zzd());
                    zzagpVar.zzc(zzi2, i16 + min, i15 - min);
                    if (min > 0) {
                        zzeyVar8.zzm(zzi2, i16, min);
                    }
                    this.zzan += i15;
                    zzeyVar9.zzh(0);
                    this.zzap = zzeyVar9.zzH();
                    zzey zzeyVar10 = this.zzo;
                    zzeyVar10.zzh(0);
                    zzaiaVar.zzc(zzeyVar10, 4);
                    this.zzao += 4;
                } else {
                    int zzz2 = zzz(zzagpVar, zzaiaVar, i17);
                    this.zzan += zzz2;
                    this.zzao += zzz2;
                    this.zzap -= zzz2;
                }
            }
        }
        if ("A_VORBIS".equals(zzakzVar.zzc)) {
            zzey zzeyVar11 = this.zzr;
            zzeyVar11.zzh(0);
            zzaiaVar.zzc(zzeyVar11, 4);
            this.zzao += 4;
        }
        int i18 = this.zzao;
        zzw();
        return i18;
    }

    private final void zzw() {
        this.zzan = 0;
        this.zzao = 0;
        this.zzap = 0;
        this.zzaq = false;
        this.zzar = false;
        this.zzas = false;
        this.zzat = 0;
        this.zzau = (byte) 0;
        this.zzav = false;
        this.zzt.zza(0);
    }

    private final void zzx(zzagp zzagpVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        int i2 = length + i;
        zzey zzeyVar = this.zzu;
        if (zzeyVar.zzj() < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2 + i);
            zzeyVar.zzb(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzeyVar.zzi(), 0, length);
        }
        zzagpVar.zzc(zzeyVar.zzi(), length, i);
        zzeyVar.zzh(0);
        zzeyVar.zzf(i2);
    }

    private static byte[] zzy(long j, String str, long j2) {
        zzgvz.zza(j != C1848C.TIME_UNSET);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer valueOf = Integer.valueOf(i);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer valueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / C1848C.MICROS_PER_SECOND);
        String format = String.format(locale, str, valueOf, valueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * C1848C.MICROS_PER_SECOND)) / j2)));
        String str2 = zzfq.zza;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    private final int zzz(zzagp zzagpVar, zzaia zzaiaVar, int i) throws IOException {
        zzey zzeyVar = this.zzt;
        int zzd2 = zzeyVar.zzd();
        if (zzd2 <= 0) {
            return zzaiaVar.zza(zzagpVar, i, false);
        }
        int min = Math.min(i, zzd2);
        zzaiaVar.zzc(zzeyVar, min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return new zzalb().zza(zzagpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if (this.zzm) {
            zzagrVar = new zzaoi(zzagrVar, this.zzn);
        }
        this.zzaw = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        int i = 0;
        this.zzaa = false;
        while (!this.zzaa) {
            boolean zzc2 = this.zzax.zzc(zzagpVar);
            if (zzc2) {
                long zzn = zzagpVar.zzn();
                if (this.zzW) {
                    this.zzX = zzn;
                    zzahoVar.zza = this.zzV;
                    this.zzW = false;
                    return 1;
                }
                if (this.zzY) {
                    long j = this.zzX;
                    if (j != -1) {
                        zzahoVar.zza = j;
                        this.zzX = -1L;
                        return 1;
                    }
                }
                long zzn2 = zzagpVar.zzn();
                if (this.zzS) {
                    this.zzU = zzn2;
                    zzahoVar.zza = this.zzT;
                    this.zzS = false;
                    return 1;
                }
                if (this.zzI) {
                    long j2 = this.zzU;
                    if (j2 != -1) {
                        zzahoVar.zza = j2;
                        this.zzU = -1L;
                        return 1;
                    }
                }
            }
            if (!zzc2) {
                while (true) {
                    SparseArray sparseArray = this.zzi;
                    if (i >= sparseArray.size()) {
                        return -1;
                    }
                    zzakz zzakzVar = (zzakz) sparseArray.valueAt(i);
                    zzakzVar.zzd();
                    zzaib zzaibVar = zzakzVar.zzV;
                    if (zzaibVar != null) {
                        zzaibVar.zzd(zzakzVar.zzZ, zzakzVar.zzk);
                    }
                    i++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzZ = C1848C.TIME_UNSET;
        int i = 0;
        this.zzab = 0;
        this.zzax.zzb();
        this.zzh.zza();
        zzw();
        this.zzM = false;
        this.zzN = C1848C.TIME_UNSET;
        this.zzO = -1;
        this.zzP = -1L;
        this.zzQ = -1L;
        if (!this.zzI) {
            this.zzL.clear();
        }
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i >= sparseArray.size()) {
                return;
            }
            zzaib zzaibVar = ((zzakz) sparseArray.valueAt(i)).zzV;
            if (zzaibVar != null) {
                zzaibVar.zza();
            }
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public final void zzh(int i, long j, long j2) throws zzat {
        zzagr zzagrVar = this.zzaw;
        zzagrVar.getClass();
        if (i == 128) {
            zzq(i);
            this.zzG.zzh = null;
            zzq(i);
            this.zzG.zzi = null;
            return;
        }
        if (i == 160) {
            this.zzal = false;
            this.zzam = 0L;
            return;
        }
        if (i == 174) {
            zzakz zzakzVar = new zzakz();
            this.zzH = zzakzVar;
            zzakzVar.zza = this.zzE;
            return;
        }
        if (i == 187) {
            if (this.zzI) {
                return;
            }
            zzs(i);
            this.zzN = C1848C.TIME_UNSET;
            return;
        }
        if (i == 19899) {
            this.zzJ = -1;
            this.zzK = -1L;
            return;
        }
        if (i == 20533) {
            zzr(i);
            this.zzH.zzi = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.zzA;
            if (j3 != -1 && j3 != j) {
                throw zzat.zzb("Multiple Segment elements not supported", null);
            }
            this.zzA = j;
            this.zzz = j2;
            return;
        }
        if (i == 475249515) {
            if (this.zzI) {
                return;
            }
            this.zzM = true;
            return;
        }
        if (i != 524531317) {
            if (i == 182) {
                this.zzG = new zzaku();
                return;
            }
            if (i == 183 && !this.zzI) {
                zzs(i);
                this.zzO = -1;
                this.zzP = -1L;
                this.zzQ = -1L;
                return;
            }
            return;
        }
        if (this.zzV != -1 && !this.zzY) {
            this.zzW = true;
        }
        if (this.zzI) {
            return;
        }
        if (this.zzk && this.zzT != -1) {
            this.zzS = true;
        } else {
            zzagrVar.zzx(new zzahq(this.zzD, 0L));
            this.zzI = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x02b5, code lost:
    
        if (r2.equals("V_MPEGH/ISO/HEVC") != false) goto L266;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(int r28) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 1402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzi(int):void");
    }

    public final void zzj(int i, long j) throws zzat {
        boolean z;
        if (i == 136) {
            z = j == 1;
            zzr(i);
            this.zzH.zzY = z;
            return;
        }
        if (i == 137) {
            zzq(i);
            this.zzG.zze = j;
            return;
        }
        if (i == 145) {
            zzq(i);
            this.zzG.zzb = j;
            return;
        }
        if (i == 146) {
            zzq(i);
            this.zzG.zzc = j;
            return;
        }
        if (i == 240) {
            if (this.zzI) {
                return;
            }
            zzs(i);
            if (this.zzQ == -1) {
                this.zzQ = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (this.zzI) {
                return;
            }
            zzs(i);
            if (this.zzP == -1) {
                this.zzP = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw zzat.zzb(sb2.toString(), null);
        }
        if (i == 29636) {
            zzq(i);
            this.zzG.zza = j;
            return;
        }
        if (i == 29637) {
            zzr(i);
            this.zzH.zze = j;
            return;
        }
        switch (i) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                int i2 = (int) j;
                if (i2 == 1) {
                    zzr(i);
                    this.zzH.zzf = 2;
                    return;
                }
                if (i2 == 2) {
                    zzr(i);
                    this.zzH.zzf = 1;
                    return;
                } else if (i2 == 17) {
                    zzr(i);
                    this.zzH.zzf = 3;
                    return;
                } else if (i2 != 33) {
                    zzr(i);
                    this.zzH.zzf = -1;
                    return;
                } else {
                    zzr(i);
                    this.zzH.zzf = 5;
                    return;
                }
            case 152:
                z = j == 1;
                zzq(i);
                this.zzG.zzd = z;
                return;
            case 155:
                this.zzad = zzA(j);
                return;
            case 159:
                zzr(i);
                this.zzH.zzP = (int) j;
                return;
            case 176:
                zzr(i);
                this.zzH.zzn = (int) j;
                return;
            case 179:
                if (this.zzI) {
                    return;
                }
                zzs(i);
                this.zzN = zzA(j);
                return;
            case 186:
                zzr(i);
                this.zzH.zzo = (int) j;
                return;
            case 215:
                zzr(i);
                this.zzH.zzd = (int) j;
                return;
            case NNTPReply.NEW_NEWSGROUP_LIST_FOLLOWS /* 231 */:
                this.zzZ = zzA(j);
                return;
            case TelnetCommand.ABORT /* 238 */:
                this.zzak = (int) j;
                return;
            case TelnetCommand.f54355EC /* 247 */:
                if (this.zzI) {
                    return;
                }
                zzs(i);
                this.zzO = (int) j;
                return;
            case 251:
                this.zzal = true;
                return;
            case 16871:
                zzr(i);
                this.zzH.zzf((int) j);
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 30);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw zzat.zzb(sb3.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 33);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw zzat.zzb(sb4.toString(), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 30);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw zzat.zzb(sb5.toString(), null);
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j).length() + 29);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw zzat.zzb(sb6.toString(), null);
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(j).length() + 36);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw zzat.zzb(sb7.toString(), null);
            case 21420:
                this.zzK = j + this.zzA;
                return;
            case 21432:
                int i3 = (int) j;
                zzr(i);
                if (i3 == 0) {
                    this.zzH.zzy = 0;
                    return;
                }
                if (i3 == 1) {
                    this.zzH.zzy = 2;
                    return;
                } else if (i3 == 3) {
                    this.zzH.zzy = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.zzH.zzy = 3;
                    return;
                }
            case 21680:
                zzr(i);
                this.zzH.zzq = (int) j;
                return;
            case 21682:
                zzr(i);
                this.zzH.zzs = (int) j;
                return;
            case 21690:
                zzr(i);
                this.zzH.zzr = (int) j;
                return;
            case 21930:
                z = j == 1;
                zzr(i);
                this.zzH.zzX = z;
                return;
            case 21938:
                zzr(i);
                this.zzH.zzp = (int) j;
                return;
            case 21998:
                zzr(i);
                this.zzH.zzh = (int) j;
                return;
            case 22186:
                zzr(i);
                this.zzH.zzT = j;
                return;
            case 22203:
                zzr(i);
                this.zzH.zzU = j;
                return;
            case 25188:
                zzr(i);
                this.zzH.zzQ = (int) j;
                return;
            case 30114:
                this.zzam = j;
                return;
            case 30321:
                int i4 = (int) j;
                zzr(i);
                if (i4 == 0) {
                    this.zzH.zzt = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzH.zzt = 1;
                    return;
                } else if (i4 == 2) {
                    this.zzH.zzt = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.zzH.zzt = 3;
                    return;
                }
            case 2352003:
                zzr(i);
                this.zzH.zzg = (int) j;
                return;
            case 2807729:
                this.zzB = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i5 = (int) j;
                        zzr(i);
                        if (i5 == 1) {
                            this.zzH.zzB = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.zzH.zzB = 1;
                            return;
                        }
                    case 21946:
                        zzr(i);
                        int zzc2 = zzi.zzc((int) j);
                        if (zzc2 != -1) {
                            this.zzH.zzA = zzc2;
                            return;
                        }
                        return;
                    case 21947:
                        zzr(i);
                        int zzb2 = zzi.zzb((int) j);
                        if (zzb2 != -1) {
                            this.zzH.zzz = zzb2;
                            return;
                        }
                        return;
                    case 21948:
                        zzr(i);
                        this.zzH.zzC = (int) j;
                        return;
                    case 21949:
                        zzr(i);
                        this.zzH.zzD = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void zzk(int i, double d) throws zzat {
        if (i == 181) {
            zzr(i);
            this.zzH.zzS = (int) d;
            return;
        }
        if (i == 17545) {
            this.zzC = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                zzr(i);
                this.zzH.zzE = (float) d;
                break;
            case 21970:
                zzr(i);
                this.zzH.zzF = (float) d;
                break;
            case 21971:
                zzr(i);
                this.zzH.zzG = (float) d;
                break;
            case 21972:
                zzr(i);
                this.zzH.zzH = (float) d;
                break;
            case 21973:
                zzr(i);
                this.zzH.zzI = (float) d;
                break;
            case 21974:
                zzr(i);
                this.zzH.zzJ = (float) d;
                break;
            case 21975:
                zzr(i);
                this.zzH.zzK = (float) d;
                break;
            case 21976:
                zzr(i);
                this.zzH.zzL = (float) d;
                break;
            case 21977:
                zzr(i);
                this.zzH.zzM = (float) d;
                break;
            case 21978:
                zzr(i);
                this.zzH.zzN = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        zzr(i);
                        this.zzH.zzu = (float) d;
                        break;
                    case 30324:
                        zzr(i);
                        this.zzH.zzv = (float) d;
                        break;
                    case 30325:
                        zzr(i);
                        this.zzH.zzw = (float) d;
                        break;
                }
        }
    }

    public final void zzl(int i, String str) throws zzat {
        if (i == 133) {
            zzq(i);
            this.zzG.zzh = str;
            return;
        }
        if (i == 134) {
            zzr(i);
            this.zzH.zzc = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                this.zzE = Objects.equals(str, "webm");
                return;
            }
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i == 17276) {
            zzq(i);
            this.zzG.zzi = str;
        } else if (i == 21358) {
            zzr(i);
            this.zzH.zzb = str;
        } else {
            if (i != 2274716) {
                return;
            }
            zzr(i);
            this.zzH.zzg(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0287, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzm(int r26, int r27, com.google.android.gms.internal.ads.zzagp r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzm(int, int, com.google.android.gms.internal.ads.zzagp):void");
    }

    public zzala(zzaks zzaksVar, int i, zzaof zzaofVar) {
        this.zzA = -1L;
        this.zzB = C1848C.TIME_UNSET;
        this.zzC = C1848C.TIME_UNSET;
        this.zzD = C1848C.TIME_UNSET;
        this.zzN = C1848C.TIME_UNSET;
        this.zzO = -1;
        this.zzP = -1L;
        this.zzQ = -1L;
        this.zzR = -1;
        this.zzT = -1L;
        this.zzU = -1L;
        this.zzV = -1L;
        this.zzX = -1L;
        this.zzZ = C1848C.TIME_UNSET;
        this.zzax = zzaksVar;
        zzaksVar.zza(new zzakv(this, null));
        this.zzn = zzaofVar;
        this.zzL = new SparseArray();
        this.zzk = 1 == ((i & 1) ^ 1);
        this.zzm = (i & 2) == 0;
        this.zzl = true;
        this.zzh = new zzalc();
        this.zzj = new LongSparseArray();
        this.zzi = new SparseArray();
        this.zzq = new zzey(4);
        this.zzr = new zzey(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzs = new zzey(4);
        this.zzo = new zzey(zzgv.zza);
        this.zzp = new zzey(4);
        this.zzt = new zzey();
        this.zzu = new zzey();
        this.zzv = new zzey(8);
        this.zzw = new zzey();
        this.zzx = new zzey();
        this.zzag = new int[1];
        this.zzF = true;
    }

    public zzala(zzaof zzaofVar, int i) {
        this(new zzaks(), 0, zzaofVar);
    }
}
