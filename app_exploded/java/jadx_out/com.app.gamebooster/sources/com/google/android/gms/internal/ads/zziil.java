package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.MA2;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zziil<T> implements zziiz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzijr.zzn();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zziii zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzijk zzm;
    private final zzign zzn;

    private zziil(int[] iArr, Object[] objArr, int i, int i2, zziii zziiiVar, boolean z, int[] iArr2, int i3, int i4, zziio zziioVar, zzihy zzihyVar, zzijk zzijkVar, zzign zzignVar, zziie zziieVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zziiiVar instanceof zzihc;
        boolean z2 = false;
        if (zzignVar != null && (zziiiVar instanceof zzigy)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzijkVar;
        this.zzn = zzignVar;
        this.zzg = zziiiVar;
    }

    private final int zzA(int i) {
        return this.zzc[i + 1];
    }

    private final int zzB(int i) {
        return this.zzc[i + 2];
    }

    private static boolean zzC(int i) {
        return (i & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    private static boolean zzD(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzihc) {
            return ((zzihc) obj).zzaX();
        }
        return true;
    }

    private static void zzE(Object obj) {
        if (!zzD(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static int zzF(Object obj, long j) {
        return ((Integer) zzijr.zzl(obj, j)).intValue();
    }

    private static long zzG(Object obj, long j) {
        return ((Long) zzijr.zzl(obj, j)).longValue();
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzJ(obj, i) == zzJ(obj2, i);
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzJ(obj, i) : (i3 & i4) != 0;
    }

    private final boolean zzJ(Object obj, int i) {
        int zzB = zzB(i);
        long j = zzB & 1048575;
        if (j != 1048575) {
            return (zzijr.zzb(obj, j) & (1 << (zzB >>> 20))) != 0;
        }
        int zzA = zzA(i);
        long j2 = zzA & 1048575;
        switch ((zzA >>> 20) & 255) {
            case 0:
                return Double.doubleToRawLongBits(zzijr.zzj(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzijr.zzh(obj, j2)) != 0;
            case 2:
                return zzijr.zzd(obj, j2) != 0;
            case 3:
                return zzijr.zzd(obj, j2) != 0;
            case 4:
                return zzijr.zzb(obj, j2) != 0;
            case 5:
                return zzijr.zzd(obj, j2) != 0;
            case 6:
                return zzijr.zzb(obj, j2) != 0;
            case 7:
                return zzijr.zzf(obj, j2);
            case 8:
                Object zzl = zzijr.zzl(obj, j2);
                return zzl instanceof String ? !((String) zzl).isEmpty() : zzl instanceof zzifx ? !zzifx.zza.equals(zzl) : zzQ();
            case 9:
                return zzijr.zzl(obj, j2) != null;
            case 10:
                return !zzifx.zza.equals(zzijr.zzl(obj, j2));
            case 11:
                return zzijr.zzb(obj, j2) != 0;
            case 12:
                return zzijr.zzb(obj, j2) != 0;
            case 13:
                return zzijr.zzb(obj, j2) != 0;
            case 14:
                return zzijr.zzd(obj, j2) != 0;
            case 15:
                return zzijr.zzb(obj, j2) != 0;
            case 16:
                return zzijr.zzd(obj, j2) != 0;
            case 17:
                return zzijr.zzl(obj, j2) != null;
            default:
                return zzQ();
        }
    }

    private final void zzK(Object obj, int i) {
        int zzB = zzB(i);
        long j = 1048575 & zzB;
        if (j == 1048575) {
            return;
        }
        zzijr.zzc(obj, j, (1 << (zzB >>> 20)) | zzijr.zzb(obj, j));
    }

    private final boolean zzL(Object obj, int i, int i2) {
        return zzijr.zzb(obj, (long) (zzB(i2) & 1048575)) == i;
    }

    private final boolean zzM(Object obj, Object obj2, int i) {
        long zzB = zzB(i) & 1048575;
        return zzijr.zzb(obj, zzB) == zzijr.zzb(obj2, zzB);
    }

    private final void zzN(Object obj, int i, int i2) {
        zzijr.zzc(obj, zzB(i2) & 1048575, i);
    }

    private final int zzO(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzP(i, 0);
    }

    private final int zzP(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private boolean zzQ() {
        throw new IllegalArgumentException();
    }

    private static final int zzR(byte[] bArr, int i, int i2, zzijx zzijxVar, Class cls, zzifl zziflVar) throws IOException {
        zzijx zzijxVar2 = zzijx.zza;
        switch (zzijxVar.ordinal()) {
            case 0:
                int i3 = i + 8;
                zziflVar.zzc = Double.valueOf(Double.longBitsToDouble(zzifm.zzf(bArr, i)));
                return i3;
            case 1:
                int i4 = i + 4;
                zziflVar.zzc = Float.valueOf(Float.intBitsToFloat(zzifm.zze(bArr, i)));
                return i4;
            case 2:
            case 3:
                int zzd = zzifm.zzd(bArr, i, zziflVar);
                zziflVar.zzc = Long.valueOf(zziflVar.zzb);
                return zzd;
            case 4:
            case 12:
            case 13:
                int zza2 = zzifm.zza(bArr, i, zziflVar);
                zziflVar.zzc = Integer.valueOf(zziflVar.zza);
                return zza2;
            case 5:
            case 15:
                int i5 = i + 8;
                zziflVar.zzc = Long.valueOf(zzifm.zzf(bArr, i));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                zziflVar.zzc = Integer.valueOf(zzifm.zze(bArr, i));
                return i6;
            case 7:
                int zzd2 = zzifm.zzd(bArr, i, zziflVar);
                zziflVar.zzc = Boolean.valueOf(zziflVar.zzb != 0);
                return zzd2;
            case 8:
                return zzifm.zzg(bArr, i, zziflVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return zzifm.zzi(zziis.zza().zzb(cls), bArr, i, i2, zziflVar);
            case 11:
                return zzifm.zzh(bArr, i, zziflVar);
            case 16:
                int zza3 = zzifm.zza(bArr, i, zziflVar);
                int i7 = zziflVar.zza;
                zziflVar.zzc = Integer.valueOf((-(i7 & 1)) ^ (i7 >>> 1));
                return zza3;
            case 17:
                int zzd3 = zzifm.zzd(bArr, i, zziflVar);
                long j = zziflVar.zzb;
                zziflVar.zzc = Long.valueOf((-(j & 1)) ^ (j >>> 1));
                return zzd3;
        }
    }

    private static final void zzS(int i, Object obj, zzigi zzigiVar) throws IOException {
        if (obj instanceof String) {
            zzigiVar.zzm(i, (String) obj);
        } else {
            zzigiVar.zzn(i, (zzifx) obj);
        }
    }

    public static zzijl zzh(Object obj) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVar = zzihcVar.zzt;
        if (zzijlVar != zzijl.zza()) {
            return zzijlVar;
        }
        zzijl zzb2 = zzijl.zzb();
        zzihcVar.zzt = zzb2;
        return zzb2;
    }

    public static zziil zzm(Class cls, zziig zziigVar, zziio zziioVar, zzihy zzihyVar, zzijk zzijkVar, zzign zzignVar, zziie zziieVar) {
        int i;
        int charAt;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char charAt2;
        int i8;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int objectFieldOffset;
        int i21;
        String str;
        char c;
        int i22;
        int i23;
        Field zzn;
        int i24;
        char charAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field zzn2;
        Field zzn3;
        int i31;
        char charAt10;
        int i32;
        char charAt11;
        int i33;
        char charAt12;
        int i34;
        char charAt13;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(zziigVar instanceof zziiu)) {
            throw null;
        }
        zziiu zziiuVar = (zziiu) zziigVar;
        String zzd = zziiuVar.zzd();
        int length = zzd.length();
        int i35 = 0;
        char c2 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i = i36 + 1;
                if (zzd.charAt(i36) < 55296) {
                    break;
                }
                i36 = i;
            }
        } else {
            i = 1;
        }
        int i37 = i + 1;
        int charAt14 = zzd.charAt(i);
        if (charAt14 >= 55296) {
            int i38 = charAt14 & 8191;
            int i39 = 13;
            while (true) {
                i34 = i37 + 1;
                charAt13 = zzd.charAt(i37);
                if (charAt13 < 55296) {
                    break;
                }
                i38 |= (charAt13 & 8191) << i39;
                i39 += 13;
                i37 = i34;
            }
            charAt14 = i38 | (charAt13 << i39);
            i37 = i34;
        }
        if (charAt14 == 0) {
            charAt = 0;
            i5 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i3 = 0;
        } else {
            int i40 = i37 + 1;
            int charAt15 = zzd.charAt(i37);
            if (charAt15 >= 55296) {
                int i41 = charAt15 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    charAt8 = zzd.charAt(i40);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i41 |= (charAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                charAt15 = i41 | (charAt8 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int charAt16 = zzd.charAt(i40);
            if (charAt16 >= 55296) {
                int i44 = charAt16 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    charAt7 = zzd.charAt(i43);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i44 |= (charAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                charAt16 = i44 | (charAt7 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int charAt17 = zzd.charAt(i43);
            if (charAt17 >= 55296) {
                int i47 = charAt17 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    charAt6 = zzd.charAt(i46);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i47 |= (charAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                charAt17 = i47 | (charAt6 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            int charAt18 = zzd.charAt(i46);
            if (charAt18 >= 55296) {
                int i50 = charAt18 & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    charAt5 = zzd.charAt(i49);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i50 |= (charAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                charAt18 = i50 | (charAt5 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            charAt = zzd.charAt(i49);
            if (charAt >= 55296) {
                int i53 = charAt & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    charAt4 = zzd.charAt(i52);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i53 |= (charAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                charAt = i53 | (charAt4 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int charAt19 = zzd.charAt(i52);
            if (charAt19 >= 55296) {
                int i56 = charAt19 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    charAt3 = zzd.charAt(i55);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i56 |= (charAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                charAt19 = i56 | (charAt3 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            if (zzd.charAt(i55) >= 55296) {
                while (true) {
                    i8 = i58 + 1;
                    if (zzd.charAt(i58) < 55296) {
                        break;
                    }
                    i58 = i8;
                }
                i58 = i8;
            }
            int i59 = i58 + 1;
            int charAt20 = zzd.charAt(i58);
            if (charAt20 >= 55296) {
                int i60 = charAt20 & 8191;
                int i61 = 13;
                while (true) {
                    i7 = i59 + 1;
                    charAt2 = zzd.charAt(i59);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i60 |= (charAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i7;
                }
                charAt20 = i60 | (charAt2 << i61);
                i59 = i7;
            }
            i2 = charAt15 + charAt15 + charAt16;
            i35 = charAt15;
            iArr = new int[charAt20 + charAt19 + charAt15];
            i3 = charAt19;
            i37 = i59;
            i4 = charAt20;
            i5 = charAt17;
            i6 = charAt18;
        }
        Object[] zze = zziiuVar.zze();
        Class<?> cls2 = zziiuVar.zzb().getClass();
        int i62 = i4 + i3;
        int i63 = charAt + charAt;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i4;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i37 < length) {
            int i68 = i37 + 1;
            int charAt21 = zzd.charAt(i37);
            if (charAt21 >= c2) {
                int i69 = charAt21 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    charAt12 = zzd.charAt(i70);
                    if (charAt12 < c2) {
                        break;
                    }
                    i69 |= (charAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                charAt21 = i69 | (charAt12 << i71);
                i15 = i33;
            } else {
                i15 = i68;
            }
            int i72 = i15 + 1;
            int charAt22 = zzd.charAt(i15);
            if (charAt22 >= c2) {
                int i73 = charAt22 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    charAt11 = zzd.charAt(i74);
                    if (charAt11 < c2) {
                        break;
                    }
                    i73 |= (charAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                }
                charAt22 = i73 | (charAt11 << i75);
                i16 = i32;
            } else {
                i16 = i72;
            }
            if ((charAt22 & 1024) != 0) {
                iArr[i67] = i66;
                i67++;
            }
            int i76 = charAt22 & 255;
            zziiu zziiuVar2 = zziiuVar;
            int i77 = charAt22 & 2048;
            if (i76 >= 51) {
                int i78 = i16 + 1;
                int charAt23 = zzd.charAt(i16);
                char c3 = 55296;
                if (charAt23 >= 55296) {
                    int i79 = charAt23 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i31 = i80 + 1;
                        charAt10 = zzd.charAt(i80);
                        if (charAt10 < c3) {
                            break;
                        }
                        i79 |= (charAt10 & 8191) << i81;
                        i81 += 13;
                        i80 = i31;
                        c3 = 55296;
                    }
                    charAt23 = i79 | (charAt10 << i81);
                    i29 = i31;
                } else {
                    i29 = i78;
                }
                int i82 = i29;
                int i83 = i76 - 51;
                i17 = length;
                if (i83 == 9 || i83 == 17) {
                    objArr[MA2.m4673v(i66, 3, 1)] = zze[i2];
                    i30 = i77;
                    i2++;
                } else {
                    if (i83 == 12) {
                        if (zziiuVar2.zzc() == 1 || i77 != 0) {
                            objArr[MA2.m4673v(i66, 3, 1)] = zze[i2];
                            i2++;
                        } else {
                            i30 = 0;
                        }
                    }
                    i30 = i77;
                }
                int i84 = charAt23 + charAt23;
                Object obj = zze[i84];
                int i85 = i30;
                if (obj instanceof Field) {
                    zzn2 = (Field) obj;
                } else {
                    zzn2 = zzn(cls2, (String) obj);
                    zze[i84] = zzn2;
                    iArr[i65] = i66;
                    i65++;
                }
                int i86 = i35;
                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzn2);
                int i87 = i84 + 1;
                Object obj2 = zze[i87];
                i18 = i86;
                if (obj2 instanceof Field) {
                    zzn3 = (Field) obj2;
                } else {
                    zzn3 = zzn(cls2, (String) obj2);
                    zze[i87] = zzn3;
                }
                str = zzd;
                i16 = i82;
                i23 = 0;
                c = 55296;
                i19 = i2;
                i20 = charAt21;
                i21 = (int) unsafe.objectFieldOffset(zzn3);
                objectFieldOffset = objectFieldOffset2;
                i22 = i85;
            } else {
                i17 = length;
                i18 = i35;
                int i88 = i2 + 1;
                Field zzn4 = zzn(cls2, (String) zze[i2]);
                if (i76 == 9 || i76 == 17) {
                    i19 = i88;
                    objArr[MA2.m4673v(i66, 3, 1)] = zzn4.getType();
                } else {
                    if (i76 == 27) {
                        i25 = i88;
                        i26 = 1;
                        i27 = 3;
                        i28 = i2 + 2;
                    } else if (i76 == 49) {
                        i28 = i2 + 2;
                        i25 = i88;
                        i26 = 1;
                        i27 = 3;
                    } else {
                        if (i76 == 12 || i76 == 30 || i76 == 44) {
                            i19 = i88;
                            if (zziiuVar2.zzc() == 1 || i77 != 0) {
                                i28 = i2 + 2;
                                objArr[MA2.m4673v(i66, 3, 1)] = zze[i19];
                                i19 = i28;
                            } else {
                                i20 = charAt21;
                                i77 = 0;
                            }
                        } else if (i76 == 50) {
                            int i89 = i2 + 2;
                            int i90 = i64 + 1;
                            iArr[i64] = i66;
                            int i91 = i66 / 3;
                            int i92 = i91 + i91;
                            objArr[i92] = zze[i88];
                            if (i77 != 0) {
                                int i93 = i2 + 3;
                                objArr[i92 + 1] = zze[i89];
                                i20 = charAt21;
                                i64 = i90;
                                i19 = i93;
                            } else {
                                i20 = charAt21;
                                i64 = i90;
                                i77 = 0;
                                i19 = i89;
                            }
                        } else {
                            i19 = i88;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                        i21 = 1048575;
                        if ((charAt22 & 4096) != 0 || i76 > 17) {
                            str = zzd;
                            c = 55296;
                            i22 = i77;
                            i23 = 0;
                        } else {
                            int i94 = i16 + 1;
                            int charAt24 = zzd.charAt(i16);
                            if (charAt24 >= 55296) {
                                int i95 = charAt24 & 8191;
                                int i96 = 13;
                                while (true) {
                                    i24 = i94 + 1;
                                    charAt9 = zzd.charAt(i94);
                                    if (charAt9 < 55296) {
                                        break;
                                    }
                                    i95 |= (charAt9 & 8191) << i96;
                                    i96 += 13;
                                    i94 = i24;
                                }
                                charAt24 = i95 | (charAt9 << i96);
                                i94 = i24;
                            }
                            int i97 = (charAt24 / 32) + i18 + i18;
                            Object obj3 = zze[i97];
                            if (obj3 instanceof Field) {
                                zzn = (Field) obj3;
                            } else {
                                zzn = zzn(cls2, (String) obj3);
                                zze[i97] = zzn;
                            }
                            str = zzd;
                            int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzn);
                            i16 = i94;
                            i23 = charAt24 % 32;
                            i22 = i77;
                            c = 55296;
                            i21 = objectFieldOffset3;
                            objectFieldOffset = objectFieldOffset;
                        }
                    }
                    objArr[MA2.m4673v(i66, i27, i26)] = zze[i25];
                    i19 = i28;
                }
                i20 = charAt21;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                i21 = 1048575;
                if ((charAt22 & 4096) != 0) {
                }
                str = zzd;
                c = 55296;
                i22 = i77;
                i23 = 0;
            }
            int i98 = i66 + 1;
            iArr2[i66] = i20;
            int i99 = i66 + 2;
            iArr2[i98] = ((charAt22 & 512) != 0 ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((charAt22 & 256) != 0 ? 268435456 : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20) | objectFieldOffset;
            i66 += 3;
            iArr2[i99] = (i23 << 20) | i21;
            i37 = i16;
            zzd = str;
            zziiuVar = zziiuVar2;
            i2 = i19;
            c2 = c;
            length = i17;
            i35 = i18;
        }
        return new zziil(iArr2, objArr, i5, i6, zziiuVar.zzb(), false, iArr, i4, i62, zziioVar, zzihyVar, zzijkVar, zzignVar, zziieVar);
    }

    private static Field zzn(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(MA2.m4657f(11, str) + name.length() + 29 + String.valueOf(arrays).length());
            AbstractC8323vk.m35210u(sb, "Field ", str, " for ", name);
            throw new RuntimeException(AbstractC0804Lz.m4595l(" not found. Known fields are ", arrays, sb), e);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        if (zzJ(obj2, i)) {
            int zzA = zzA(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(MA2.m4652a(i2, 38) + obj3.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            zziiz zzq = zzq(i);
            if (!zzJ(obj, i)) {
                if (zzD(object)) {
                    Object zza2 = zzq.zza();
                    zzq.zzd(zza2, object);
                    unsafe.putObject(obj, j, zza2);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzD(object2)) {
                Object zza3 = zzq.zza();
                zzq.zzd(zza3, object2);
                unsafe.putObject(obj, j, zza3);
                object2 = zza3;
            }
            zzq.zzd(object2, object);
        }
    }

    private final void zzp(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzL(obj2, i2, i)) {
            int zzA = zzA(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(MA2.m4652a(i3, 38) + obj3.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            zziiz zzq = zzq(i);
            if (!zzL(obj, i2, i)) {
                if (zzD(object)) {
                    Object zza2 = zzq.zza();
                    zzq.zzd(zza2, object);
                    unsafe.putObject(obj, j, zza2);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzN(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzD(object2)) {
                Object zza3 = zzq.zza();
                zzq.zzd(zza3, object2);
                unsafe.putObject(obj, j, zza3);
                object2 = zza3;
            }
            zzq.zzd(object2, object);
        }
    }

    private final zziiz zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zziiz zziizVar = (zziiz) objArr[i3];
        if (zziizVar != null) {
            return zziizVar;
        }
        zziiz zzb2 = zziis.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzihi zzs(int i) {
        int i2 = i / 3;
        return (zzihi) this.zzd[i2 + i2 + 1];
    }

    private final Object zzt(Object obj, int i) {
        zziiz zzq = zzq(i);
        int zzA = zzA(i) & 1048575;
        if (!zzJ(obj, i)) {
            return zzq.zza();
        }
        Object object = zzb.getObject(obj, zzA);
        if (zzD(object)) {
            return object;
        }
        Object zza2 = zzq.zza();
        if (object != null) {
            zzq.zzd(zza2, object);
        }
        return zza2;
    }

    private final void zzu(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzA(i) & 1048575, obj2);
        zzK(obj, i);
    }

    private final Object zzv(Object obj, int i, int i2) {
        zziiz zzq = zzq(i2);
        if (!zzL(obj, i, i2)) {
            return zzq.zza();
        }
        Object object = zzb.getObject(obj, zzA(i2) & 1048575);
        if (zzD(object)) {
            return object;
        }
        Object zza2 = zzq.zza();
        if (object != null) {
            zzq.zzd(zza2, object);
        }
        return zza2;
    }

    private final void zzw(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzA(i2) & 1048575, obj2);
        zzN(obj, i, i2);
    }

    private final Object zzx(Object obj, int i, Object obj2, zzijk zzijkVar, Object obj3) {
        zzihi zzs;
        int i2 = this.zzc[i];
        Object zzl = zzijr.zzl(obj, zzA(i) & 1048575);
        if (zzl == null || (zzs = zzs(i)) == null) {
            return obj2;
        }
        zziib zze = ((zziic) zzr(i)).zze();
        Iterator it = ((zziid) zzl).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzijm.zzj(obj3);
                }
                int zzc = zziic.zzc(zze, entry.getKey(), entry.getValue());
                zzifx zzifxVar = zzifx.zza;
                byte[] bArr = new byte[zzc];
                zzigd zzigdVar = new zzigd(bArr, 0, zzc, null);
                try {
                    zziic.zzb(zzigdVar, zze, entry.getKey(), entry.getValue());
                    ((zzijl) obj2).zzk((i2 << 3) | 2, zzift.zza(zzigdVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private static boolean zzy(Object obj, int i, zziiz zziizVar) {
        return zziizVar.zzl(zzijr.zzl(obj, i & 1048575));
    }

    private final void zzz(Object obj, int i, zzigc zzigcVar) throws IOException {
        long j = i & 1048575;
        if (zzC(i)) {
            zzijr.zzm(obj, j, zzigcVar.zzn());
        } else if (this.zzi) {
            zzijr.zzm(obj, j, zzigcVar.zzm());
        } else {
            zzijr.zzm(obj, j, zzigcVar.zzq());
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final Object zza() {
        return ((zzihc) this.zzg).zzbg();
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x01bf, code lost:
    
        continue;
     */
    @Override // com.google.android.gms.internal.ads.zziiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzb(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziil.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zzc(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int zzb2;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int zzA = zzA(i5);
            int i6 = (zzA >>> 20) & 255;
            if (i6 <= 50 || i6 >= 69) {
                long j = zzA & 1048575;
                int i7 = 37;
                switch (i6) {
                    case 0:
                        i = i4 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzijr.zzj(obj, j));
                        byte[] bArr = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 1:
                        i2 = i4 * 53;
                        floatToIntBits = Float.floatToIntBits(zzijr.zzh(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    case 2:
                        i = i4 * 53;
                        doubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr2 = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 3:
                        i = i4 * 53;
                        doubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr3 = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 4:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 5:
                        i = i4 * 53;
                        doubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr4 = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 6:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 7:
                        i2 = i4 * 53;
                        floatToIntBits = zzihp.zzb(zzijr.zzf(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    case 8:
                        i2 = i4 * 53;
                        floatToIntBits = ((String) zzijr.zzl(obj, j)).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 9:
                        i3 = i4 * 53;
                        Object zzl = zzijr.zzl(obj, j);
                        if (zzl != null) {
                            i7 = zzl.hashCode();
                        }
                        i4 = i3 + i7;
                        break;
                    case 10:
                        i2 = i4 * 53;
                        floatToIntBits = zzijr.zzl(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 11:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 12:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 13:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 14:
                        i = i4 * 53;
                        doubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr5 = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 15:
                        i = i4 * 53;
                        zzb2 = zzijr.zzb(obj, j);
                        i4 = i + zzb2;
                        break;
                    case 16:
                        i = i4 * 53;
                        doubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr6 = zzihp.zza;
                        zzb2 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzb2;
                        break;
                    case 17:
                        i3 = i4 * 53;
                        Object zzl2 = zzijr.zzl(obj, j);
                        if (zzl2 != null) {
                            i7 = zzl2.hashCode();
                        }
                        i4 = i3 + i7;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    case 42:
                    case 43:
                    case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    case SDK_INIT_API_VALUE:
                    case AD_START_EVENT_VALUE:
                    case AD_CLICK_EVENT_VALUE:
                    case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                        i2 = i4 * 53;
                        floatToIntBits = zzijr.zzl(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 50:
                        i2 = i4 * 53;
                        floatToIntBits = zzijr.zzl(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                }
            }
        }
        int i8 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i8 >= iArr.length) {
                int hashCode = ((zzihc) obj).zzt.hashCode() + (i4 * 53);
                return this.zzh ? (hashCode * 53) + ((zzigy) obj).zza.zza.hashCode() : hashCode;
            }
            if (!zzL(obj, 0, iArr[i8])) {
                i4 = zzijr.zzl(obj, zzA(r3) & 1048575).hashCode() + (i4 * 53);
            }
            i8++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzd(Object obj, Object obj2) {
        zzE(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzija.zzF(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzija.zzE(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int zzA = zzA(i);
            int i2 = iArr[i];
            long j = 1048575 & zzA;
            switch ((zzA >>> 20) & 255) {
                case 0:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzk(obj, j, zzijr.zzj(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 1:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzi(obj, j, zzijr.zzh(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 2:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 3:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 4:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 5:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 6:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 7:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzg(obj, j, zzijr.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 8:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 9:
                    zzo(obj, obj2, i);
                    break;
                case 10:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 11:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 12:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 13:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 14:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 15:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 16:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 17:
                    zzo(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case 42:
                case 43:
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                case SDK_INIT_API_VALUE:
                case AD_START_EVENT_VALUE:
                case AD_CLICK_EVENT_VALUE:
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    zziho zzihoVar = (zziho) zzijr.zzl(obj, j);
                    zziho zzihoVar2 = (zziho) zzijr.zzl(obj2, j);
                    int size = zzihoVar.size();
                    int size2 = zzihoVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzihoVar.zza()) {
                            zzihoVar = zzihoVar.zzh(size2 + size);
                        }
                        zzihoVar.addAll(zzihoVar2);
                    }
                    if (size > 0) {
                        zzihoVar2 = zzihoVar;
                    }
                    zzijr.zzm(obj, j, zzihoVar2);
                    break;
                case 50:
                    int i3 = zzija.zza;
                    zzijr.zzm(obj, j, zziie.zzb(zzijr.zzl(obj, j), zzijr.zzl(obj2, j)));
                    break;
                case AD_REWARD_USER_VALUE:
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                case AD_VISIBILITY_VALUE:
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (!zzL(obj2, i2, i)) {
                        break;
                    } else {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzN(obj, i2, i);
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    zzp(obj, obj2, i);
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (!zzL(obj2, i2, i)) {
                        break;
                    } else {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzN(obj, i2, i);
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    zzp(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zze(Object obj) {
        int i;
        int m35190a;
        int numberOfLeadingZeros;
        int numberOfLeadingZeros2;
        int m35190a2;
        int m35190a3;
        int numberOfLeadingZeros3;
        int zzc;
        int m35190a4;
        int numberOfLeadingZeros4;
        int zzaT;
        int m35190a5;
        int numberOfLeadingZeros5;
        int numberOfLeadingZeros6;
        int i2;
        int i3;
        int zzB;
        int size;
        int zzt;
        int m35190a6;
        int numberOfLeadingZeros7;
        int zzc2;
        int m35190a7;
        int zzc3;
        int m35190a8;
        int m35190a9;
        int i4;
        int i5;
        int m35190a10;
        int m35190a11;
        int numberOfLeadingZeros8;
        int numberOfLeadingZeros9;
        int m35190a12;
        int numberOfLeadingZeros10;
        int numberOfLeadingZeros11;
        int i6;
        int i7;
        zziil<T> zziilVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (true) {
            int[] iArr = zziilVar.zzc;
            if (i9 >= iArr.length) {
                int zzi = ((zzihc) obj).zzt.zzi() + i11;
                if (!zziilVar.zzh) {
                    return zzi;
                }
                zzije zzijeVar = ((zzigy) obj).zza.zza;
                int size2 = zzijeVar.size();
                int i13 = 0;
                for (int i14 = 0; i14 < size2; i14++) {
                    Map.Entry zzb2 = zzijeVar.zzb(i14);
                    i13 += zzigr.zzh(((zzijb) zzb2).zza(), zzb2.getValue());
                }
                return zzi + i13;
            }
            int zzA = zziilVar.zzA(i9);
            int i15 = iArr[i9];
            int i16 = iArr[i9 + 2];
            int i17 = i16 & i8;
            int i18 = (zzA >>> 20) & 255;
            if (i18 <= 17) {
                if (i17 != i12) {
                    i10 = i17 == i8 ? 0 : unsafe.getInt(obj2, i17);
                    i12 = i17;
                }
                i = 1 << (i16 >>> 20);
            } else {
                i = 0;
            }
            int i19 = zzA & i8;
            if (i18 >= zzigs.zzJ.zza()) {
                zzigs.zzW.zza();
            }
            long j = i19;
            switch (i18) {
                case 0:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        i11 += (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6) + 8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a3 = (m35190a >>> 6) + 4;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 2:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(j2);
                        i2 = (352 - numberOfLeadingZeros) >>> 6;
                        i3 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 3:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(j3);
                        i2 = (352 - numberOfLeadingZeros) >>> 6;
                        i3 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 4:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i20 = unsafe.getInt(obj2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(i20);
                        i2 = (352 - numberOfLeadingZeros) >>> 6;
                        i3 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 5:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a2 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a3 = (m35190a2 >>> 6) + 8;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 6:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a3 = (m35190a >>> 6) + 4;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 7:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a3 = (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6) + 1;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 8:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i21 = i15 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzifx) {
                            numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i21) * 9;
                            zzc = ((zzifx) object).zzb();
                            m35190a4 = AbstractC8323vk.m35190a(zzc, 9, 352);
                        } else {
                            numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i21) * 9;
                            zzc = zzijw.zzc((String) object);
                            m35190a4 = AbstractC8323vk.m35190a(zzc, 9, 352);
                        }
                        m35190a3 = ((352 - numberOfLeadingZeros3) >>> 6) + (m35190a4 >>> 6) + zzc;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 9:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i22 = i15 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        zziiz zzq = zziilVar.zzq(i9);
                        int i23 = zzija.zza;
                        numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i22) * 9;
                        zzaT = ((zzifg) object2).zzaT(zzq);
                        m35190a5 = AbstractC8323vk.m35190a(zzaT, 9, 352);
                        m35190a12 = ((352 - numberOfLeadingZeros4) >>> 6) + (m35190a5 >>> 6) + zzaT;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        zzifx zzifxVar = (zzifx) unsafe.getObject(obj2, j);
                        numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        zzc = zzifxVar.zzb();
                        m35190a4 = AbstractC8323vk.m35190a(zzc, 9, 352);
                        m35190a3 = ((352 - numberOfLeadingZeros3) >>> 6) + (m35190a4 >>> 6) + zzc;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 11:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i24 = unsafe.getInt(obj2, j);
                        numberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i24);
                        i2 = (352 - numberOfLeadingZeros5) >>> 6;
                        i3 = (352 - (numberOfLeadingZeros6 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 12:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i25 = unsafe.getInt(obj2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(i25);
                        i2 = (352 - numberOfLeadingZeros) >>> 6;
                        i3 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 13:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a3 = (m35190a >>> 6) + 4;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 14:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        m35190a2 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a3 = (m35190a2 >>> 6) + 8;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 15:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        int i26 = unsafe.getInt(obj2, j);
                        numberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros((i26 >> 31) ^ (i26 + i26));
                        i2 = (352 - numberOfLeadingZeros5) >>> 6;
                        i3 = (352 - (numberOfLeadingZeros6 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 16:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        long j4 = unsafe.getLong(obj2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        i2 = (352 - numberOfLeadingZeros) >>> 6;
                        i3 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        m35190a3 = i2 + i3;
                        i11 += m35190a3;
                    }
                    zziilVar = this;
                    break;
                case 17:
                    if (zziilVar.zzI(obj2, i9, i12, i10, i)) {
                        zzB = zzija.zzB(i15, (zziii) unsafe.getObject(obj2, j), zziilVar.zzq(i9));
                        i11 += zzB;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzB = zzija.zzA(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 19:
                    zzB = zzija.zzz(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i27 = zzija.zza;
                    zzB = list.size() == 0 ? 0 : (list.size() * (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6)) + zzija.zzs(list);
                    i11 += zzB;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzija.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzt = zzija.zzt(list2);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzija.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzt = zzija.zzw(list3);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 23:
                    zzB = zzija.zzA(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 24:
                    zzB = zzija.zzz(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzija.zza;
                    int size3 = list4.size();
                    i11 += size3 == 0 ? 0 : ((AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i31 = zzija.zza;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        boolean z = list5 instanceof zzihx;
                        numberOfLeadingZeros7 = ((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6) * size4;
                        if (z) {
                            zzihx zzihxVar = (zzihx) list5;
                            for (int i32 = 0; i32 < size4; i32++) {
                                Object zzc4 = zzihxVar.zzc();
                                if (zzc4 instanceof zzifx) {
                                    zzc3 = ((zzifx) zzc4).zzb();
                                    m35190a8 = AbstractC8323vk.m35190a(zzc3, 9, 352);
                                } else {
                                    zzc3 = zzijw.zzc((String) zzc4);
                                    m35190a8 = AbstractC8323vk.m35190a(zzc3, 9, 352);
                                }
                                numberOfLeadingZeros7 = (m35190a8 >>> 6) + zzc3 + numberOfLeadingZeros7;
                            }
                        } else {
                            for (int i33 = 0; i33 < size4; i33++) {
                                Object obj3 = list5.get(i33);
                                if (obj3 instanceof zzifx) {
                                    zzc2 = ((zzifx) obj3).zzb();
                                    m35190a7 = AbstractC8323vk.m35190a(zzc2, 9, 352);
                                } else {
                                    zzc2 = zzijw.zzc((String) obj3);
                                    m35190a7 = AbstractC8323vk.m35190a(zzc2, 9, 352);
                                }
                                numberOfLeadingZeros7 = (m35190a7 >>> 6) + zzc2 + numberOfLeadingZeros7;
                            }
                        }
                        i11 += numberOfLeadingZeros7;
                        break;
                    }
                    numberOfLeadingZeros7 = 0;
                    i11 += numberOfLeadingZeros7;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zziiz zzq2 = zziilVar.zzq(i9);
                    int i34 = zzija.zza;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        numberOfLeadingZeros7 = (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6) * size5;
                        for (int i35 = 0; i35 < size5; i35++) {
                            int zzaT2 = ((zzifg) list6.get(i35)).zzaT(zzq2);
                            numberOfLeadingZeros7 = (AbstractC8323vk.m35190a(zzaT2, 9, 352) >>> 6) + zzaT2 + numberOfLeadingZeros7;
                        }
                        i11 += numberOfLeadingZeros7;
                        break;
                    }
                    numberOfLeadingZeros7 = 0;
                    i11 += numberOfLeadingZeros7;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i36 = zzija.zza;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        m35190a9 = size6 * (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6);
                        for (int i37 = 0; i37 < list7.size(); i37++) {
                            int zzb3 = ((zzifx) list7.get(i37)).zzb();
                            m35190a9 += (AbstractC8323vk.m35190a(zzb3, 9, 352) >>> 6) + zzb3;
                        }
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i38 = zzija.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzt = zzija.zzx(list8);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i39 = zzija.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzt = zzija.zzv(list9);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 31:
                    zzB = zzija.zzz(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 32:
                    zzB = zzija.zzA(i15, (List) unsafe.getObject(obj2, j), false);
                    i11 += zzB;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i40 = zzija.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzt = zzija.zzy(list10);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i41 = zzija.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzt = zzija.zzu(list11);
                        m35190a6 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a9 = (size * (m35190a6 >>> 6)) + zzt;
                        i11 += m35190a9;
                        break;
                    }
                    m35190a9 = 0;
                    i11 += m35190a9;
                case 35:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i42 = zzija.zza;
                    int size7 = list12.size() * 8;
                    if (size7 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size7) * 9)) >>> 6, size7, i11);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    int i43 = zzija.zza;
                    int size8 = list13.size() * 4;
                    if (size8 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size8) * 9)) >>> 6, size8, i11);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int zzs = zzija.zzs((List) unsafe.getObject(obj2, j));
                    if (zzs > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzs) * 9)) >>> 6, zzs, i11);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int zzt2 = zzija.zzt((List) unsafe.getObject(obj2, j));
                    if (zzt2 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzt2) * 9)) >>> 6, zzt2, i11);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int zzw = zzija.zzw((List) unsafe.getObject(obj2, j));
                    if (zzw > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzw) * 9)) >>> 6, zzw, i11);
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    List list14 = (List) unsafe.getObject(obj2, j);
                    int i44 = zzija.zza;
                    int size9 = list14.size() * 8;
                    if (size9 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size9) * 9)) >>> 6, size9, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    List list15 = (List) unsafe.getObject(obj2, j);
                    int i45 = zzija.zza;
                    int size10 = list15.size() * 4;
                    if (size10 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size10) * 9)) >>> 6, size10, i11);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(obj2, j);
                    int i46 = zzija.zza;
                    int size11 = list16.size();
                    if (size11 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size11) * 9)) >>> 6, size11, i11);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int zzx = zzija.zzx((List) unsafe.getObject(obj2, j));
                    if (zzx > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzx) * 9)) >>> 6, zzx, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    int zzv = zzija.zzv((List) unsafe.getObject(obj2, j));
                    if (zzv > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzv) * 9)) >>> 6, zzv, i11);
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    List list17 = (List) unsafe.getObject(obj2, j);
                    int i47 = zzija.zza;
                    int size12 = list17.size() * 4;
                    if (size12 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size12) * 9)) >>> 6, size12, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    List list18 = (List) unsafe.getObject(obj2, j);
                    int i48 = zzija.zza;
                    int size13 = list18.size() * 8;
                    if (size13 > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size13) * 9)) >>> 6, size13, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    int zzy = zzija.zzy((List) unsafe.getObject(obj2, j));
                    if (zzy > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzy) * 9)) >>> 6, zzy, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    int zzu = zzija.zzu((List) unsafe.getObject(obj2, j));
                    if (zzu > 0) {
                        i11 = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(i15 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(zzu) * 9)) >>> 6, zzu, i11);
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list19 = (List) unsafe.getObject(obj2, j);
                    zziiz zzq3 = zziilVar.zzq(i9);
                    int i49 = zzija.zza;
                    int size14 = list19.size();
                    if (size14 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i50 = 0; i50 < size14; i50++) {
                            i4 += zzija.zzB(i15, (zziii) list19.get(i50), zzq3);
                        }
                    }
                    i11 += i4;
                    break;
                case 50:
                    zziid zziidVar = (zziid) unsafe.getObject(obj2, j);
                    zziic zziicVar = (zziic) zziilVar.zzr(i9);
                    if (zziidVar.isEmpty()) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (Map.Entry entry : zziidVar.entrySet()) {
                            i5 += zziicVar.zzd(i15, entry.getKey(), entry.getValue());
                        }
                    }
                    i11 += i5;
                    break;
                case AD_REWARD_USER_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a10 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a10 >>> 6) + 8;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a11 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a11 >>> 6) + 4;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        long zzG = zzG(obj2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros9 = Long.numberOfLeadingZeros(zzG);
                        i6 = (352 - numberOfLeadingZeros8) >>> 6;
                        i7 = 640 - (numberOfLeadingZeros9 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        long zzG2 = zzG(obj2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros9 = Long.numberOfLeadingZeros(zzG2);
                        i6 = (352 - numberOfLeadingZeros8) >>> 6;
                        i7 = 640 - (numberOfLeadingZeros9 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int zzF = zzF(obj2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros9 = Long.numberOfLeadingZeros(zzF);
                        i6 = (352 - numberOfLeadingZeros8) >>> 6;
                        i7 = 640 - (numberOfLeadingZeros9 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a10 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a10 >>> 6) + 8;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a11 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a11 >>> 6) + 4;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a12 = (AbstractC8323vk.m35190a(i15 << 3, 9, 352) >>> 6) + 1;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int i51 = i15 << 3;
                        Object object3 = unsafe.getObject(obj2, j);
                        if (object3 instanceof zzifx) {
                            numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i51) * 9;
                            zzaT = ((zzifx) object3).zzb();
                            m35190a5 = AbstractC8323vk.m35190a(zzaT, 9, 352);
                        } else {
                            numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i51) * 9;
                            zzaT = zzijw.zzc((String) object3);
                            m35190a5 = AbstractC8323vk.m35190a(zzaT, 9, 352);
                        }
                        m35190a12 = ((352 - numberOfLeadingZeros4) >>> 6) + (m35190a5 >>> 6) + zzaT;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int i52 = i15 << 3;
                        Object object4 = unsafe.getObject(obj2, j);
                        zziiz zzq4 = zziilVar.zzq(i9);
                        int i53 = zzija.zza;
                        numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i52) * 9;
                        zzaT = ((zzifg) object4).zzaT(zzq4);
                        m35190a5 = AbstractC8323vk.m35190a(zzaT, 9, 352);
                        m35190a12 = ((352 - numberOfLeadingZeros4) >>> 6) + (m35190a5 >>> 6) + zzaT;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        zzifx zzifxVar2 = (zzifx) unsafe.getObject(obj2, j);
                        numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        zzaT = zzifxVar2.zzb();
                        m35190a5 = AbstractC8323vk.m35190a(zzaT, 9, 352);
                        m35190a12 = ((352 - numberOfLeadingZeros4) >>> 6) + (m35190a5 >>> 6) + zzaT;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int zzF2 = zzF(obj2, j);
                        numberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros11 = Integer.numberOfLeadingZeros(zzF2);
                        i6 = (352 - numberOfLeadingZeros10) >>> 6;
                        i7 = 352 - (numberOfLeadingZeros11 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int zzF3 = zzF(obj2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros9 = Long.numberOfLeadingZeros(zzF3);
                        i6 = (352 - numberOfLeadingZeros8) >>> 6;
                        i7 = 640 - (numberOfLeadingZeros9 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a11 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a11 >>> 6) + 4;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        m35190a10 = AbstractC8323vk.m35190a(i15 << 3, 9, 352);
                        m35190a12 = (m35190a10 >>> 6) + 8;
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        int zzF4 = zzF(obj2, j);
                        numberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros11 = Integer.numberOfLeadingZeros((zzF4 >> 31) ^ (zzF4 + zzF4));
                        i6 = (352 - numberOfLeadingZeros10) >>> 6;
                        i7 = 352 - (numberOfLeadingZeros11 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        long zzG3 = zzG(obj2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i15 << 3) * 9;
                        numberOfLeadingZeros9 = Long.numberOfLeadingZeros((zzG3 >> 63) ^ (zzG3 + zzG3));
                        i6 = (352 - numberOfLeadingZeros8) >>> 6;
                        i7 = 640 - (numberOfLeadingZeros9 * 9);
                        m35190a12 = i6 + (i7 >>> 6);
                        i11 += m35190a12;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (zziilVar.zzL(obj2, i15, i9)) {
                        zzB = zzija.zzB(i15, (zziii) unsafe.getObject(obj2, j), zziilVar.zzq(i9));
                        i11 += zzB;
                        break;
                    } else {
                        break;
                    }
            }
            i9 += 3;
            obj2 = obj;
            i8 = 1048575;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.ads.zziiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r19, com.google.android.gms.internal.ads.zzigi r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziil.zzf(java.lang.Object, com.google.android.gms.internal.ads.zzigi):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0072, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x056c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x05a3 A[LOOP:2: B:40:0x059f->B:42:0x05a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x055c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zziiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzg(java.lang.Object r12, com.google.android.gms.internal.ads.zzigc r13, com.google.android.gms.internal.ads.zzigm r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziil.zzg(java.lang.Object, com.google.android.gms.internal.ads.zzigc, com.google.android.gms.internal.ads.zzigm):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzi(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.ads.zzifl r38) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziil.zzi(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzifl):int");
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zzifl zziflVar) throws IOException {
        zzi(obj, bArr, i, i2, 0, zziflVar);
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzk(Object obj) {
        if (zzD(obj)) {
            if (obj instanceof zzihc) {
                zzihc zzihcVar = (zzihc) obj;
                zzihcVar.zzbq();
                zzihcVar.zzbb();
                zzihcVar.zzaY();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzA = zzA(i);
                int i2 = 1048575 & zzA;
                int i3 = (zzA >>> 20) & 255;
                long j = i2;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                            case 42:
                            case 43:
                            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                            case SDK_INIT_API_VALUE:
                            case AD_START_EVENT_VALUE:
                            case AD_CLICK_EVENT_VALUE:
                            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                                ((zziho) zzijr.zzl(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zziid) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzL(obj, iArr[i], i)) {
                        zzq(i).zzk(zzb.getObject(obj, j));
                    }
                }
                if (zzJ(obj, i)) {
                    zzq(i).zzk(zzb.getObject(obj, j));
                }
            }
            ((zzihc) obj).zzt.zzd();
            if (this.zzh) {
                ((zzigy) obj).zza.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.zzk) {
            int i6 = this.zzj[i3];
            int zzA = zzA(i6);
            int[] iArr = this.zzc;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = zzb.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            Object obj2 = obj;
            if ((268435456 & zzA) != 0 && !zzI(obj2, i6, i, i2, i9)) {
                return false;
            }
            int i10 = (zzA >>> 20) & 255;
            if (i10 != 9 && i10 != 17) {
                if (i10 != 27) {
                    if (i10 == 60 || i10 == 68) {
                        if (zzL(obj2, iArr[i6], i6) && !zzy(obj2, zzA, zzq(i6))) {
                            return false;
                        }
                    } else if (i10 != 49) {
                        if (i10 != 50) {
                            continue;
                        } else {
                            zziid zziidVar = (zziid) zzijr.zzl(obj2, zzA & 1048575);
                            if (!zziidVar.isEmpty() && ((zziic) zzr(i6)).zze().zzc.zza() == zzijy.MESSAGE) {
                                zziiz zziizVar = null;
                                for (Object obj3 : zziidVar.values()) {
                                    if (zziizVar == null) {
                                        zziizVar = zziis.zza().zzb(((zzihc) obj3).getClass());
                                    }
                                    if (!zziizVar.zzl(obj3)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                List list = (List) zzijr.zzl(obj2, zzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zziiz zzq = zzq(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzq.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzI(obj2, i6, i, i2, i9) && !zzy(obj2, zzA, zzq(i6))) {
                return false;
            }
            i3++;
            obj = obj2;
            i5 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzigy) obj).zza.zzd();
    }
}
