package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaot implements zzaoh {
    private static final byte[] zza = {0, 7, 8, 15};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzaom zzg;
    private final zzaol zzh;
    private final zzaos zzi;
    private Bitmap zzj;

    public zzaot(List list) {
        zzey zzeyVar = new zzey((byte[]) list.get(0));
        int zzt = zzeyVar.zzt();
        int zzt2 = zzeyVar.zzt();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzaom(719, 575, 0, 719, 0, 575);
        this.zzh = new zzaol(0, zzd(), zze(), zzf());
        this.zzi = new zzaos(zzt, zzt2);
    }

    private static zzaol zzb(zzet zzetVar, int i) {
        int zzj;
        int zzj2;
        int i2;
        int i3;
        int i4 = 8;
        int zzj3 = zzetVar.zzj(8);
        zzetVar.zzh(8);
        int[] zzd = zzd();
        int[] zze = zze();
        int[] zzf = zzf();
        int i5 = i - 2;
        while (i5 > 0) {
            int zzj4 = zzetVar.zzj(i4);
            int zzj5 = zzetVar.zzj(i4);
            int[] iArr = (zzj5 & 128) != 0 ? zzd : (zzj5 & 64) != 0 ? zze : zzf;
            if ((zzj5 & 1) != 0) {
                i2 = zzetVar.zzj(i4);
                i3 = zzetVar.zzj(i4);
                zzj = zzetVar.zzj(i4);
                zzj2 = zzetVar.zzj(i4);
                i5 -= 6;
            } else {
                int zzj6 = zzetVar.zzj(6) << 2;
                int zzj7 = zzetVar.zzj(4) << 4;
                i5 -= 4;
                zzj = zzetVar.zzj(4) << 4;
                zzj2 = zzetVar.zzj(2) << 6;
                i2 = zzj6;
                i3 = zzj7;
            }
            if (i2 == 0) {
                zzj2 = 255;
            }
            if (i2 == 0) {
                zzj = 0;
            }
            if (i2 == 0) {
                i3 = 0;
            }
            int i6 = i4;
            double d = i2;
            String str = zzfq.zza;
            double d2 = i3 - 128;
            double d3 = zzj - 128;
            iArr[zzj4] = Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255)) | (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | (((byte) (255 - (zzj2 & 255))) << 24) | (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << 8);
            zzj3 = zzj3;
            i4 = i6;
        }
        return new zzaol(zzj3, zzd, zze, zzf);
    }

    private static zzaon zzc(zzet zzetVar) {
        byte[] bArr;
        int zzj = zzetVar.zzj(16);
        zzetVar.zzh(4);
        int zzj2 = zzetVar.zzj(2);
        boolean zzi = zzetVar.zzi();
        zzetVar.zzh(1);
        byte[] bArr2 = zzfq.zzb;
        if (zzj2 == 1) {
            zzetVar.zzh(zzetVar.zzj(8) * 16);
        } else if (zzj2 == 0) {
            int zzj3 = zzetVar.zzj(16);
            int zzj4 = zzetVar.zzj(16);
            if (zzj3 > 0) {
                bArr2 = new byte[zzj3];
                zzetVar.zzn(bArr2, 0, zzj3);
            }
            if (zzj4 > 0) {
                bArr = new byte[zzj4];
                zzetVar.zzn(bArr, 0, zzj4);
                return new zzaon(zzj, zzi, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new zzaon(zzj, zzi, bArr2, bArr);
    }

    private static int[] zzd() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zze() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            int i2 = i & 4;
            int i3 = i & 2;
            int i4 = i & 1;
            if (i < 8) {
                iArr[i] = ((1 != i4 ? 0 : 255) << 16) | (-16777216) | ((i3 != 0 ? 255 : 0) << 8) | (i2 == 0 ? 0 : 255);
            } else {
                iArr[i] = ((1 != i4 ? 0 : 127) << 16) | (-16777216) | ((i3 != 0 ? 127 : 0) << 8) | (i2 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] zzf() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = (((i & 2) != 0 ? 255 : 0) << 8) | ((1 != (i & 1) ? 0 : 255) << 16) | 1056964608 | ((i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i2 == 0) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = (((((i & 2) != 0 ? 43 : 0) + 127) + ((i & 32) != 0 ? 85 : 0)) << 8) | ((((1 != (i & 1) ? 0 : 43) + 127) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = ((((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0)) << 8) | (((1 != (i & 1) ? 0 : 43) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201 A[LOOP:3: B:85:0x0163->B:98:0x0201, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzg(byte[] r22, int[] r23, int r24, int r25, int r26, android.graphics.Paint r27, android.graphics.Canvas r28) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaot.zzg(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    private static byte[] zzh(int i, int i2, zzet zzetVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) zzetVar.zzj(i2);
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        boolean z;
        zzanz zzanzVar;
        Canvas canvas;
        char c;
        char c2;
        char c3;
        int i3;
        zzaos zzaosVar;
        Canvas canvas2;
        int i4;
        int i5;
        int i6;
        zzaoq zzaoqVar;
        int zzj;
        int zzj2;
        int i7;
        int i8;
        int i9;
        int i10;
        zzet zzetVar = new zzet(bArr, i + i2);
        zzetVar.zzf(i);
        while (true) {
            z = true;
            if (zzetVar.zzc() >= 48 && zzetVar.zzj(8) == 15) {
                zzaos zzaosVar2 = this.zzi;
                int zzj3 = zzetVar.zzj(8);
                int zzj4 = zzetVar.zzj(16);
                int zzj5 = zzetVar.zzj(16);
                int zze = zzetVar.zze() + zzj5;
                if (zzj5 * 8 > zzetVar.zzc()) {
                    zzeh.zzc("DvbParser", "Data field length exceeds limit");
                    zzetVar.zzh(zzetVar.zzc());
                } else {
                    switch (zzj3) {
                        case 16:
                            if (zzj4 == zzaosVar2.zza) {
                                zzaoo zzaooVar = zzaosVar2.zzi;
                                int zzj6 = zzetVar.zzj(8);
                                int zzj7 = zzetVar.zzj(4);
                                int zzj8 = zzetVar.zzj(2);
                                zzetVar.zzh(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i11 = zzj5 - 2; i11 > 0; i11 -= 6) {
                                    int zzj9 = zzetVar.zzj(8);
                                    zzetVar.zzh(8);
                                    sparseArray.put(zzj9, new zzaop(zzetVar.zzj(16), zzetVar.zzj(16)));
                                }
                                zzaoo zzaooVar2 = new zzaoo(zzj6, zzj7, zzj8, sparseArray);
                                if (zzaooVar2.zzb != 0) {
                                    zzaosVar2.zzi = zzaooVar2;
                                    zzaosVar2.zzc.clear();
                                    zzaosVar2.zzd.clear();
                                    zzaosVar2.zze.clear();
                                    break;
                                } else if (zzaooVar != null) {
                                    if (zzaooVar.zza != zzaooVar2.zza) {
                                        zzaosVar2.zzi = zzaooVar2;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 17:
                            zzaoo zzaooVar3 = zzaosVar2.zzi;
                            if (zzj4 == zzaosVar2.zza && zzaooVar3 != null) {
                                int zzj10 = zzetVar.zzj(8);
                                zzetVar.zzh(4);
                                boolean zzi = zzetVar.zzi();
                                zzetVar.zzh(3);
                                int zzj11 = zzetVar.zzj(16);
                                int zzj12 = zzetVar.zzj(16);
                                int zzj13 = zzetVar.zzj(3);
                                int zzj14 = zzetVar.zzj(3);
                                zzetVar.zzh(2);
                                int zzj15 = zzetVar.zzj(8);
                                int zzj16 = zzetVar.zzj(8);
                                int zzj17 = zzetVar.zzj(4);
                                int zzj18 = zzetVar.zzj(2);
                                zzetVar.zzh(2);
                                int i12 = zzj5 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i12 > 0) {
                                    int zzj19 = zzetVar.zzj(16);
                                    int zzj20 = zzetVar.zzj(2);
                                    int zzj21 = zzetVar.zzj(2);
                                    int zzj22 = zzetVar.zzj(12);
                                    zzetVar.zzh(4);
                                    int zzj23 = zzetVar.zzj(12);
                                    int i13 = i12 - 6;
                                    if (zzj20 != 1) {
                                        if (zzj20 == 2) {
                                            zzj20 = 2;
                                        } else {
                                            i12 = i13;
                                            zzj = 0;
                                            zzj2 = 0;
                                            sparseArray2.put(zzj19, new zzaor(zzj20, zzj21, zzj22, zzj23, zzj, zzj2));
                                        }
                                    }
                                    i12 -= 8;
                                    zzj = zzetVar.zzj(8);
                                    zzj2 = zzetVar.zzj(8);
                                    sparseArray2.put(zzj19, new zzaor(zzj20, zzj21, zzj22, zzj23, zzj, zzj2));
                                }
                                zzaoq zzaoqVar2 = new zzaoq(zzj10, zzi, zzj11, zzj12, zzj13, zzj14, zzj15, zzj16, zzj17, zzj18, sparseArray2);
                                if (zzaooVar3.zzb == 0 && (zzaoqVar = (zzaoq) zzaosVar2.zzc.get(zzaoqVar2.zza)) != null) {
                                    int i14 = 0;
                                    while (true) {
                                        SparseArray sparseArray3 = zzaoqVar.zzj;
                                        if (i14 < sparseArray3.size()) {
                                            zzaoqVar2.zzj.put(sparseArray3.keyAt(i14), (zzaor) sparseArray3.valueAt(i14));
                                            i14++;
                                        }
                                    }
                                }
                                zzaosVar2.zzc.put(zzaoqVar2.zza, zzaoqVar2);
                                break;
                            }
                            break;
                        case 18:
                            if (zzj4 == zzaosVar2.zza) {
                                zzaol zzb2 = zzb(zzetVar, zzj5);
                                zzaosVar2.zzd.put(zzb2.zza, zzb2);
                                break;
                            } else if (zzj4 == zzaosVar2.zzb) {
                                zzaol zzb3 = zzb(zzetVar, zzj5);
                                zzaosVar2.zzf.put(zzb3.zza, zzb3);
                                break;
                            }
                            break;
                        case 19:
                            if (zzj4 == zzaosVar2.zza) {
                                zzaon zzc2 = zzc(zzetVar);
                                zzaosVar2.zze.put(zzc2.zza, zzc2);
                                break;
                            } else if (zzj4 == zzaosVar2.zzb) {
                                zzaon zzc3 = zzc(zzetVar);
                                zzaosVar2.zzg.put(zzc3.zza, zzc3);
                                break;
                            }
                            break;
                        case 20:
                            if (zzj4 == zzaosVar2.zza) {
                                zzetVar.zzh(4);
                                boolean zzi2 = zzetVar.zzi();
                                zzetVar.zzh(3);
                                int zzj24 = zzetVar.zzj(16);
                                int zzj25 = zzetVar.zzj(16);
                                if (zzi2) {
                                    int zzj26 = zzetVar.zzj(16);
                                    i7 = zzetVar.zzj(16);
                                    i10 = zzetVar.zzj(16);
                                    i8 = zzetVar.zzj(16);
                                    i9 = zzj26;
                                } else {
                                    i7 = zzj24;
                                    i8 = zzj25;
                                    i9 = 0;
                                    i10 = 0;
                                }
                                zzaosVar2.zzh = new zzaom(zzj24, zzj25, i9, i7, i10, i8);
                                break;
                            }
                            break;
                    }
                    zzetVar.zzo(zze - zzetVar.zze());
                }
            }
        }
        zzaos zzaosVar3 = this.zzi;
        zzaoo zzaooVar4 = zzaosVar3.zzi;
        if (zzaooVar4 == null) {
            zzanzVar = new zzanz(zzgzb.zzi(), C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        } else {
            zzaom zzaomVar = zzaosVar3.zzh;
            if (zzaomVar == null) {
                zzaomVar = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzaomVar.zza + 1 != bitmap.getWidth() || zzaomVar.zzb + 1 != this.zzj.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(zzaomVar.zza + 1, zzaomVar.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = createBitmap;
                this.zzf.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = zzaooVar4.zzc;
            int i15 = 0;
            while (i15 < sparseArray4.size()) {
                Canvas canvas3 = this.zzf;
                canvas3.save();
                zzaop zzaopVar = (zzaop) sparseArray4.valueAt(i15);
                zzaoq zzaoqVar3 = (zzaoq) zzaosVar3.zzc.get(sparseArray4.keyAt(i15));
                int i16 = zzaopVar.zza + zzaomVar.zzc;
                int i17 = zzaopVar.zzb + zzaomVar.zze;
                int i18 = zzaoqVar3.zzc;
                int i19 = i16 + i18;
                boolean z2 = z;
                int min = Math.min(i19, zzaomVar.zzd);
                int i20 = zzaoqVar3.zzd;
                int i21 = i17 + i20;
                canvas3.clipRect(i16, i17, min, Math.min(i21, zzaomVar.zzf));
                int i22 = zzaoqVar3.zzf;
                zzaol zzaolVar = (zzaol) zzaosVar3.zzd.get(i22);
                if (zzaolVar == null && (zzaolVar = (zzaol) zzaosVar3.zzf.get(i22)) == null) {
                    zzaolVar = this.zzh;
                }
                SparseArray sparseArray5 = zzaoqVar3.zzj;
                SparseArray sparseArray6 = sparseArray4;
                int i23 = i15;
                int i24 = 0;
                while (i24 < sparseArray5.size()) {
                    int keyAt = sparseArray5.keyAt(i24);
                    int i25 = i24;
                    zzaor zzaorVar = (zzaor) sparseArray5.valueAt(i24);
                    SparseArray sparseArray7 = sparseArray5;
                    zzaon zzaonVar = (zzaon) zzaosVar3.zze.get(keyAt);
                    if (zzaonVar == null) {
                        zzaonVar = (zzaon) zzaosVar3.zzg.get(keyAt);
                    }
                    if (zzaonVar != null) {
                        Paint paint = zzaonVar.zzb ? null : this.zzd;
                        i5 = i18;
                        int i26 = zzaoqVar3.zze;
                        zzaosVar = zzaosVar3;
                        int i27 = zzaorVar.zza + i16;
                        int i28 = i17 + zzaorVar.zzb;
                        canvas2 = canvas3;
                        i4 = i16;
                        int[] iArr = i26 == 3 ? zzaolVar.zzd : i26 == 2 ? zzaolVar.zzc : zzaolVar.zzb;
                        i6 = i19;
                        zzg(zzaonVar.zzc, iArr, i26, i27, i28, paint, canvas2);
                        zzg(zzaonVar.zzd, iArr, i26, i27, i28 + 1, paint, canvas2);
                    } else {
                        zzaosVar = zzaosVar3;
                        canvas2 = canvas3;
                        i4 = i16;
                        i5 = i18;
                        i6 = i19;
                    }
                    i16 = i4;
                    i19 = i6;
                    i24 = i25 + 1;
                    i18 = i5;
                    canvas3 = canvas2;
                    sparseArray5 = sparseArray7;
                    zzaosVar3 = zzaosVar;
                }
                zzaos zzaosVar4 = zzaosVar3;
                Canvas canvas4 = canvas3;
                int i29 = i16;
                int i30 = i18;
                int i31 = i19;
                float f = i17;
                float f2 = i29;
                if (zzaoqVar3.zzb) {
                    int i32 = zzaoqVar3.zze;
                    if (i32 == 3) {
                        i3 = zzaolVar.zzd[zzaoqVar3.zzg];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i3 = i32 == 2 ? zzaolVar.zzc[zzaoqVar3.zzh] : zzaolVar.zzb[zzaoqVar3.zzi];
                    }
                    Paint paint2 = this.zze;
                    paint2.setColor(i3);
                    float f3 = i31;
                    c2 = c3;
                    c = 3;
                    canvas = canvas4;
                    canvas.drawRect(f2, f, f3, i21, paint2);
                } else {
                    canvas = canvas4;
                    c = 3;
                    c2 = 2;
                }
                zzcx zzcxVar = new zzcx();
                zzcxVar.zzc(Bitmap.createBitmap(this.zzj, i29, i17, i30, i20));
                float f4 = zzaomVar.zza;
                zzcxVar.zzi(f2 / f4);
                zzcxVar.zzj(0);
                float f5 = zzaomVar.zzb;
                zzcxVar.zzf(f / f5, 0);
                zzcxVar.zzg(0);
                zzcxVar.zzm(i30 / f4);
                zzcxVar.zzn(i20 / f5);
                arrayList.add(zzcxVar.zzr());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i15 = i23 + 1;
                z = z2;
                zzaosVar3 = zzaosVar4;
                sparseArray4 = sparseArray6;
            }
            zzanzVar = new zzanz(arrayList, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        }
        zzduVar.zza(zzanzVar);
    }
}
