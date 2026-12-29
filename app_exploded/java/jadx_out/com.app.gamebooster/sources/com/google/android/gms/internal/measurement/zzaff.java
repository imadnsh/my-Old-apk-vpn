package com.google.android.gms.internal.measurement;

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

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzaff<T> implements zzafp<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzagg.zzp();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzafc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzafz zzm;
    private final zzadg zzn;

    private zzaff(int[] iArr, Object[] objArr, int i, int i2, zzafc zzafcVar, boolean z, int[] iArr2, int i3, int i4, zzafh zzafhVar, zzaeo zzaeoVar, zzafz zzafzVar, zzadg zzadgVar, zzaex zzaexVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzafcVar instanceof zzadu;
        boolean z2 = false;
        if (zzadgVar != null && (zzafcVar instanceof zzadr)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzafzVar;
        this.zzn = zzadgVar;
        this.zzg = zzafcVar;
    }

    private final int zzA(int i) {
        return this.zzc[i + 1];
    }

    private final int zzB(int i) {
        return this.zzc[i + 2];
    }

    private static int zzC(int i) {
        return (i >>> 20) & 255;
    }

    private static boolean zzD(int i) {
        return (i & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    private static boolean zzE(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzadu) {
            return ((zzadu) obj).zzch();
        }
        return true;
    }

    private static void zzF(Object obj) {
        if (!zzE(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static int zzG(Object obj, long j) {
        return ((Integer) zzagg.zzm(obj, j)).intValue();
    }

    private static long zzH(Object obj, long j) {
        return ((Long) zzagg.zzm(obj, j)).longValue();
    }

    private final boolean zzI(Object obj, Object obj2, int i) {
        return zzK(obj, i) == zzK(obj2, i);
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzK(obj, i) : (i3 & i4) != 0;
    }

    private final boolean zzK(Object obj, int i) {
        int zzB = zzB(i);
        long j = zzB & 1048575;
        if (j != 1048575) {
            return (zzagg.zzc(obj, j) & (1 << (zzB >>> 20))) != 0;
        }
        int zzA = zzA(i);
        long j2 = zzA & 1048575;
        switch (zzC(zzA)) {
            case 0:
                return Double.doubleToRawLongBits(zzagg.zzk(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzagg.zzi(obj, j2)) != 0;
            case 2:
                return zzagg.zze(obj, j2) != 0;
            case 3:
                return zzagg.zze(obj, j2) != 0;
            case 4:
                return zzagg.zzc(obj, j2) != 0;
            case 5:
                return zzagg.zze(obj, j2) != 0;
            case 6:
                return zzagg.zzc(obj, j2) != 0;
            case 7:
                return zzagg.zzg(obj, j2);
            case 8:
                Object zzm = zzagg.zzm(obj, j2);
                return zzm instanceof String ? !((String) zzm).isEmpty() : zzm instanceof zzacr ? !zzacr.zza.equals(zzm) : zzR();
            case 9:
                return zzagg.zzm(obj, j2) != null;
            case 10:
                return !zzacr.zza.equals(zzagg.zzm(obj, j2));
            case 11:
                return zzagg.zzc(obj, j2) != 0;
            case 12:
                return zzagg.zzc(obj, j2) != 0;
            case 13:
                return zzagg.zzc(obj, j2) != 0;
            case 14:
                return zzagg.zze(obj, j2) != 0;
            case 15:
                return zzagg.zzc(obj, j2) != 0;
            case 16:
                return zzagg.zze(obj, j2) != 0;
            case 17:
                return zzagg.zzm(obj, j2) != null;
            default:
                return zzR();
        }
    }

    private final void zzL(Object obj, int i) {
        int zzB = zzB(i);
        long j = 1048575 & zzB;
        if (j == 1048575) {
            return;
        }
        zzagg.zzd(obj, j, (1 << (zzB >>> 20)) | zzagg.zzc(obj, j));
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzagg.zzc(obj, (long) (zzB(i2) & 1048575)) == i;
    }

    private final boolean zzN(Object obj, Object obj2, int i) {
        long zzB = zzB(i) & 1048575;
        return zzagg.zzc(obj, zzB) == zzagg.zzc(obj2, zzB);
    }

    private final void zzO(Object obj, int i, int i2) {
        zzagg.zzd(obj, zzB(i2) & 1048575, i);
    }

    private final int zzP(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzQ(i, 0);
    }

    private final int zzQ(int i, int i2) {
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

    private boolean zzR() {
        throw new IllegalArgumentException();
    }

    private static final int zzS(byte[] bArr, int i, int i2, zzagm zzagmVar, Class cls, zzacg zzacgVar) throws IOException {
        zzagm zzagmVar2 = zzagm.zza;
        switch (zzagmVar.ordinal()) {
            case 0:
                int i3 = i + 8;
                zzacgVar.zzc = Double.valueOf(Double.longBitsToDouble(zzach.zze(bArr, i)));
                return i3;
            case 1:
                int i4 = i + 4;
                zzacgVar.zzc = Float.valueOf(Float.intBitsToFloat(zzach.zzd(bArr, i)));
                return i4;
            case 2:
            case 3:
                int zzc = zzach.zzc(bArr, i, zzacgVar);
                zzacgVar.zzc = Long.valueOf(zzacgVar.zzb);
                return zzc;
            case 4:
            case 12:
            case 13:
                int zza2 = zzach.zza(bArr, i, zzacgVar);
                zzacgVar.zzc = Integer.valueOf(zzacgVar.zza);
                return zza2;
            case 5:
            case 15:
                int i5 = i + 8;
                zzacgVar.zzc = Long.valueOf(zzach.zze(bArr, i));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                zzacgVar.zzc = Integer.valueOf(zzach.zzd(bArr, i));
                return i6;
            case 7:
                int zzc2 = zzach.zzc(bArr, i, zzacgVar);
                zzacgVar.zzc = Boolean.valueOf(zzacgVar.zzb != 0);
                return zzc2;
            case 8:
                return zzach.zzf(bArr, i, zzacgVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return zzach.zzh(zzafl.zza().zzb(cls), bArr, i, i2, zzacgVar);
            case 11:
                return zzach.zzg(bArr, i, zzacgVar);
            case 16:
                int zza3 = zzach.zza(bArr, i, zzacgVar);
                zzacgVar.zzc = Integer.valueOf(zzacv.zzR(zzacgVar.zza));
                return zza3;
            case 17:
                int zzc3 = zzach.zzc(bArr, i, zzacgVar);
                zzacgVar.zzc = Long.valueOf(zzacv.zzS(zzacgVar.zzb));
                return zzc3;
        }
    }

    private static final void zzT(int i, Object obj, zzago zzagoVar) throws IOException {
        if (obj instanceof String) {
            zzagoVar.zzm(i, (String) obj);
        } else {
            zzagoVar.zzn(i, (zzacr) obj);
        }
    }

    public static zzaga zzh(Object obj) {
        zzadu zzaduVar = (zzadu) obj;
        zzaga zzagaVar = zzaduVar.zzc;
        if (zzagaVar != zzaga.zza()) {
            return zzagaVar;
        }
        zzaga zzb2 = zzaga.zzb();
        zzaduVar.zzc = zzb2;
        return zzb2;
    }

    public static zzaff zzm(Class cls, zzaez zzaezVar, zzafh zzafhVar, zzaeo zzaeoVar, zzafz zzafzVar, zzadg zzadgVar, zzaex zzaexVar) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char charAt2;
        int i9;
        int i10;
        char charAt3;
        int i11;
        char charAt4;
        int i12;
        char charAt5;
        int i13;
        char charAt6;
        int i14;
        char charAt7;
        int i15;
        char charAt8;
        int i16;
        zzafn zzafnVar;
        int i17;
        int i18;
        Object[] objArr;
        int i19;
        int i20;
        int i21;
        int objectFieldOffset;
        int i22;
        String str;
        char c;
        int i23;
        int i24;
        int i25;
        Field zzn;
        int i26;
        char charAt9;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        Field zzn2;
        Field zzn3;
        int i32;
        char charAt10;
        int i33;
        int i34;
        char charAt11;
        int i35;
        char charAt12;
        int i36;
        char charAt13;
        if (!(zzaezVar instanceof zzafn)) {
            throw null;
        }
        zzafn zzafnVar2 = (zzafn) zzaezVar;
        String zzd = zzafnVar2.zzd();
        int length = zzd.length();
        char c2 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i = i37 + 1;
                if (zzd.charAt(i37) < 55296) {
                    break;
                }
                i37 = i;
            }
        } else {
            i = 1;
        }
        int i38 = i + 1;
        int charAt14 = zzd.charAt(i);
        if (charAt14 >= 55296) {
            int i39 = charAt14 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                charAt13 = zzd.charAt(i38);
                if (charAt13 < 55296) {
                    break;
                }
                i39 |= (charAt13 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            charAt14 = i39 | (charAt13 << i40);
            i38 = i36;
        }
        if (charAt14 == 0) {
            i6 = 0;
            i4 = 0;
            charAt = 0;
            i5 = 0;
            i3 = 0;
            i7 = 0;
            iArr = zza;
            i2 = 0;
        } else {
            int i41 = i38 + 1;
            int charAt15 = zzd.charAt(i38);
            if (charAt15 >= 55296) {
                int i42 = charAt15 & 8191;
                int i43 = 13;
                while (true) {
                    i15 = i41 + 1;
                    charAt8 = zzd.charAt(i41);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i42 |= (charAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i15;
                }
                charAt15 = i42 | (charAt8 << i43);
                i41 = i15;
            }
            int i44 = i41 + 1;
            int charAt16 = zzd.charAt(i41);
            if (charAt16 >= 55296) {
                int i45 = charAt16 & 8191;
                int i46 = 13;
                while (true) {
                    i14 = i44 + 1;
                    charAt7 = zzd.charAt(i44);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i45 |= (charAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i14;
                }
                charAt16 = i45 | (charAt7 << i46);
                i44 = i14;
            }
            int i47 = i44 + 1;
            int charAt17 = zzd.charAt(i44);
            if (charAt17 >= 55296) {
                int i48 = charAt17 & 8191;
                int i49 = 13;
                while (true) {
                    i13 = i47 + 1;
                    charAt6 = zzd.charAt(i47);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i48 |= (charAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i13;
                }
                charAt17 = i48 | (charAt6 << i49);
                i47 = i13;
            }
            int i50 = i47 + 1;
            int charAt18 = zzd.charAt(i47);
            if (charAt18 >= 55296) {
                int i51 = charAt18 & 8191;
                int i52 = 13;
                while (true) {
                    i12 = i50 + 1;
                    charAt5 = zzd.charAt(i50);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i51 |= (charAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i12;
                }
                charAt18 = i51 | (charAt5 << i52);
                i50 = i12;
            }
            int i53 = i50 + 1;
            charAt = zzd.charAt(i50);
            if (charAt >= 55296) {
                int i54 = charAt & 8191;
                int i55 = 13;
                while (true) {
                    i11 = i53 + 1;
                    charAt4 = zzd.charAt(i53);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i54 |= (charAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i11;
                }
                charAt = i54 | (charAt4 << i55);
                i53 = i11;
            }
            int i56 = i53 + 1;
            int charAt19 = zzd.charAt(i53);
            if (charAt19 >= 55296) {
                int i57 = charAt19 & 8191;
                int i58 = 13;
                while (true) {
                    i10 = i56 + 1;
                    charAt3 = zzd.charAt(i56);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i57 |= (charAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i10;
                }
                charAt19 = i57 | (charAt3 << i58);
                i56 = i10;
            }
            int i59 = i56 + 1;
            if (zzd.charAt(i56) >= 55296) {
                while (true) {
                    i9 = i59 + 1;
                    if (zzd.charAt(i59) < 55296) {
                        break;
                    }
                    i59 = i9;
                }
                i59 = i9;
            }
            int i60 = i59 + 1;
            int charAt20 = zzd.charAt(i59);
            if (charAt20 >= 55296) {
                int i61 = charAt20 & 8191;
                int i62 = 13;
                while (true) {
                    i8 = i60 + 1;
                    charAt2 = zzd.charAt(i60);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i61 |= (charAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i8;
                }
                charAt20 = i61 | (charAt2 << i62);
                i60 = i8;
            }
            int i63 = charAt15 + charAt15 + charAt16;
            int[] iArr2 = new int[charAt20 + charAt19 + charAt15];
            i2 = charAt15;
            i38 = i60;
            i3 = charAt18;
            i4 = i63;
            iArr = iArr2;
            int i64 = charAt19;
            i5 = charAt17;
            i6 = i64;
            i7 = charAt20;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzafnVar2.zze();
        Class<?> cls2 = zzafnVar2.zzb().getClass();
        int i65 = i7 + i6;
        int i66 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr2 = new Object[i66];
        int i67 = i7;
        int i68 = i65;
        int i69 = 0;
        int i70 = 0;
        while (i38 < length) {
            int i71 = i38 + 1;
            int charAt21 = zzd.charAt(i38);
            if (charAt21 >= c2) {
                int i72 = charAt21 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i35 = i73 + 1;
                    charAt12 = zzd.charAt(i73);
                    if (charAt12 < c2) {
                        break;
                    }
                    i72 |= (charAt12 & 8191) << i74;
                    i74 += 13;
                    i73 = i35;
                }
                charAt21 = i72 | (charAt12 << i74);
                i16 = i35;
            } else {
                i16 = i71;
            }
            int i75 = i16 + 1;
            int charAt22 = zzd.charAt(i16);
            if (charAt22 >= c2) {
                int i76 = charAt22 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i34 = i77 + 1;
                    charAt11 = zzd.charAt(i77);
                    zzafnVar = zzafnVar2;
                    if (charAt11 < 55296) {
                        break;
                    }
                    i76 |= (charAt11 & 8191) << i78;
                    i78 += 13;
                    i77 = i34;
                    zzafnVar2 = zzafnVar;
                }
                charAt22 = i76 | (charAt11 << i78);
                i17 = i34;
            } else {
                zzafnVar = zzafnVar2;
                i17 = i75;
            }
            if ((charAt22 & 1024) != 0) {
                iArr[i70] = i69;
                i70++;
            }
            int i79 = charAt22 & 255;
            int i80 = length;
            int i81 = charAt22 & 2048;
            if (i79 >= 51) {
                int i82 = i17 + 1;
                int charAt23 = zzd.charAt(i17);
                if (charAt23 >= 55296) {
                    int i83 = charAt23 & 8191;
                    int i84 = i82;
                    int i85 = 13;
                    while (true) {
                        i32 = i84 + 1;
                        charAt10 = zzd.charAt(i84);
                        i33 = i83;
                        if (charAt10 < 55296) {
                            break;
                        }
                        i83 = i33 | ((charAt10 & 8191) << i85);
                        i85 += 13;
                        i84 = i32;
                    }
                    charAt23 = i33 | (charAt10 << i85);
                    i30 = i32;
                } else {
                    i30 = i82;
                }
                int i86 = charAt23;
                int i87 = i79 - 51;
                int i88 = i30;
                if (i87 == 9 || i87 == 17) {
                    objArr2[MA2.m4673v(i69, 3, 1)] = zze[i4];
                    i31 = i81;
                    i4++;
                } else {
                    if (i87 == 12) {
                        if (zzafnVar.zzc() == 1 || i81 != 0) {
                            objArr2[MA2.m4673v(i69, 3, 1)] = zze[i4];
                            i4++;
                        } else {
                            i31 = 0;
                        }
                    }
                    i31 = i81;
                }
                int i89 = i86 + i86;
                Object obj = zze[i89];
                int i90 = i31;
                if (obj instanceof Field) {
                    zzn2 = (Field) obj;
                } else {
                    zzn2 = zzn(cls2, (String) obj);
                    zze[i89] = zzn2;
                    iArr[i68] = i69;
                    i68++;
                }
                Object[] objArr3 = objArr2;
                int i91 = i4;
                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzn2);
                int i92 = i89 + 1;
                Object obj2 = zze[i92];
                if (obj2 instanceof Field) {
                    zzn3 = (Field) obj2;
                } else {
                    zzn3 = zzn(cls2, (String) obj2);
                    zze[i92] = zzn3;
                }
                int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzn3);
                objArr = objArr3;
                i24 = i90;
                i19 = charAt21;
                i38 = i88;
                str = zzd;
                i21 = i69;
                i18 = i91;
                i25 = 0;
                c = 55296;
                i22 = objectFieldOffset3;
                i20 = i2;
                i23 = objectFieldOffset2;
            } else {
                Object[] objArr4 = objArr2;
                i18 = i4 + 1;
                objArr = objArr4;
                Field zzn4 = zzn(cls2, (String) zze[i4]);
                i19 = charAt21;
                if (i79 == 9 || i79 == 17) {
                    i20 = i2;
                    objArr[MA2.m4673v(i69, 3, 1)] = zzn4.getType();
                } else {
                    if (i79 == 27) {
                        i20 = i2;
                        i27 = 3;
                        i28 = 1;
                        i29 = i4 + 2;
                    } else if (i79 == 49) {
                        i29 = i4 + 2;
                        i20 = i2;
                        i27 = 3;
                        i28 = 1;
                    } else {
                        if (i79 == 12 || i79 == 30 || i79 == 44) {
                            i20 = i2;
                            if (zzafnVar.zzc() == 1 || i81 != 0) {
                                i29 = i4 + 2;
                                objArr[MA2.m4673v(i69, 3, 1)] = zze[i18];
                                i18 = i29;
                            } else {
                                i21 = i69;
                                i81 = 0;
                            }
                        } else if (i79 == 50) {
                            int i93 = i4 + 2;
                            int i94 = i67 + 1;
                            iArr[i67] = i69;
                            int i95 = i69 / 3;
                            int i96 = i95 + i95;
                            objArr[i96] = zze[i18];
                            if (i81 != 0) {
                                i18 = i4 + 3;
                                objArr[i96 + 1] = zze[i93];
                                i21 = i69;
                                i67 = i94;
                            } else {
                                i18 = i93;
                                i21 = i69;
                                i67 = i94;
                                i81 = 0;
                            }
                            i20 = i2;
                        } else {
                            i20 = i2;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                        i22 = 1048575;
                        if ((charAt22 & 4096) != 0 || i79 > 17) {
                            str = zzd;
                            c = 55296;
                            i38 = i17;
                            i23 = objectFieldOffset;
                            i24 = i81;
                            i25 = 0;
                        } else {
                            int i97 = i17 + 1;
                            int charAt24 = zzd.charAt(i17);
                            if (charAt24 >= 55296) {
                                int i98 = charAt24 & 8191;
                                int i99 = 13;
                                while (true) {
                                    i26 = i97 + 1;
                                    charAt9 = zzd.charAt(i97);
                                    if (charAt9 < 55296) {
                                        break;
                                    }
                                    i98 |= (charAt9 & 8191) << i99;
                                    i99 += 13;
                                    i97 = i26;
                                }
                                charAt24 = i98 | (charAt9 << i99);
                                i97 = i26;
                            }
                            int i100 = (charAt24 / 32) + i20 + i20;
                            Object obj3 = zze[i100];
                            if (obj3 instanceof Field) {
                                zzn = (Field) obj3;
                            } else {
                                zzn = zzn(cls2, (String) obj3);
                                zze[i100] = zzn;
                            }
                            str = zzd;
                            i25 = charAt24 % 32;
                            i22 = (int) unsafe.objectFieldOffset(zzn);
                            i23 = objectFieldOffset;
                            i38 = i97;
                            i24 = i81;
                            c = 55296;
                        }
                    }
                    objArr[MA2.m4673v(i69, i27, i28)] = zze[i18];
                    i18 = i29;
                }
                i21 = i69;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                i22 = 1048575;
                if ((charAt22 & 4096) != 0) {
                }
                str = zzd;
                c = 55296;
                i38 = i17;
                i23 = objectFieldOffset;
                i24 = i81;
                i25 = 0;
            }
            int i101 = i21 + 1;
            iArr3[i21] = i19;
            int i102 = i21 + 2;
            iArr3[i101] = ((charAt22 & 512) != 0 ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((charAt22 & 256) != 0 ? 268435456 : 0) | (i24 != 0 ? Integer.MIN_VALUE : 0) | (i79 << 20) | i23;
            iArr3[i102] = (i25 << 20) | i22;
            i69 = i21 + 3;
            i4 = i18;
            length = i80;
            zzd = str;
            zzafnVar2 = zzafnVar;
            i2 = i20;
            c2 = c;
            objArr2 = objArr;
        }
        return new zzaff(iArr3, objArr2, i5, i3, zzafnVar2.zzb(), false, iArr, i7, i65, zzafhVar, zzaeoVar, zzafzVar, zzadgVar, zzaexVar);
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
        if (zzK(obj2, i)) {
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
            zzafp zzq = zzq(i);
            if (!zzK(obj, i)) {
                if (zzE(object)) {
                    Object zza2 = zzq.zza();
                    zzq.zzd(zza2, object);
                    unsafe.putObject(obj, j, zza2);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzL(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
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
        if (zzM(obj2, i2, i)) {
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
            zzafp zzq = zzq(i);
            if (!zzM(obj, i2, i)) {
                if (zzE(object)) {
                    Object zza2 = zzq.zza();
                    zzq.zzd(zza2, object);
                    unsafe.putObject(obj, j, zza2);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzO(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
                Object zza3 = zzq.zza();
                zzq.zzd(zza3, object2);
                unsafe.putObject(obj, j, zza3);
                object2 = zza3;
            }
            zzq.zzd(object2, object);
        }
    }

    private final zzafp zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzafp zzafpVar = (zzafp) objArr[i3];
        if (zzafpVar != null) {
            return zzafpVar;
        }
        zzafp zzb2 = zzafl.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzadz zzs(int i) {
        int i2 = i / 3;
        return (zzadz) this.zzd[i2 + i2 + 1];
    }

    private final Object zzt(Object obj, int i) {
        zzafp zzq = zzq(i);
        int zzA = zzA(i) & 1048575;
        if (!zzK(obj, i)) {
            return zzq.zza();
        }
        Object object = zzb.getObject(obj, zzA);
        if (zzE(object)) {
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
        zzL(obj, i);
    }

    private final Object zzv(Object obj, int i, int i2) {
        zzafp zzq = zzq(i2);
        if (!zzM(obj, i, i2)) {
            return zzq.zza();
        }
        Object object = zzb.getObject(obj, zzA(i2) & 1048575);
        if (zzE(object)) {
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
        zzO(obj, i, i2);
    }

    private final Object zzx(Object obj, int i, Object obj2, zzafz zzafzVar, Object obj3) {
        zzadz zzs;
        int i2 = this.zzc[i];
        Object zzm = zzagg.zzm(obj, zzA(i) & 1048575);
        if (zzm == null || (zzs = zzs(i)) == null) {
            return obj2;
        }
        zzaeu zze = ((zzaev) zzr(i)).zze();
        Iterator it = ((zzaew) zzm).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzafzVar.zzh(obj3);
                }
                int zzc = zzaev.zzc(zze, entry.getKey(), entry.getValue());
                zzacr zzacrVar = zzacr.zza;
                byte[] bArr = new byte[zzc];
                int i3 = zzada.zzb;
                zzacx zzacxVar = new zzacx(bArr, 0, zzc);
                try {
                    zzaev.zzb(zzacxVar, zze, entry.getKey(), entry.getValue());
                    zzafzVar.zzd(obj2, i2, zzaco.zza(zzacxVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private static boolean zzy(Object obj, int i, zzafp zzafpVar) {
        return zzafpVar.zzl(zzagg.zzm(obj, i & 1048575));
    }

    private final void zzz(Object obj, int i, zzafo zzafoVar) throws IOException {
        long j = i & 1048575;
        if (zzD(i)) {
            zzagg.zzn(obj, j, zzafoVar.zzn());
        } else if (this.zzi) {
            zzagg.zzn(obj, j, zzafoVar.zzm());
        } else {
            zzagg.zzn(obj, j, zzafoVar.zzq());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final Object zza() {
        return ((zzadu) this.zzg).zzck();
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x01bf, code lost:
    
        continue;
     */
    @Override // com.google.android.gms.internal.measurement.zzafp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzb(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaff.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final int zzc(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int zzc;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int zzA = zzA(i5);
            int zzC = zzC(zzA);
            if (zzC <= 50 || zzC >= 69) {
                long j = zzA & 1048575;
                int i6 = 37;
                switch (zzC) {
                    case 0:
                        i = i4 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzagg.zzk(obj, j));
                        byte[] bArr = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 1:
                        i2 = i4 * 53;
                        floatToIntBits = Float.floatToIntBits(zzagg.zzi(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    case 2:
                        i = i4 * 53;
                        doubleToLongBits = zzagg.zze(obj, j);
                        byte[] bArr2 = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 3:
                        i = i4 * 53;
                        doubleToLongBits = zzagg.zze(obj, j);
                        byte[] bArr3 = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 4:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 5:
                        i = i4 * 53;
                        doubleToLongBits = zzagg.zze(obj, j);
                        byte[] bArr4 = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 6:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 7:
                        i2 = i4 * 53;
                        floatToIntBits = zzaed.zza(zzagg.zzg(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    case 8:
                        i2 = i4 * 53;
                        floatToIntBits = ((String) zzagg.zzm(obj, j)).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 9:
                        i3 = i4 * 53;
                        Object zzm = zzagg.zzm(obj, j);
                        if (zzm != null) {
                            i6 = zzm.hashCode();
                        }
                        i4 = i3 + i6;
                        break;
                    case 10:
                        i2 = i4 * 53;
                        floatToIntBits = zzagg.zzm(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 11:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 12:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 13:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 14:
                        i = i4 * 53;
                        doubleToLongBits = zzagg.zze(obj, j);
                        byte[] bArr5 = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 15:
                        i = i4 * 53;
                        zzc = zzagg.zzc(obj, j);
                        i4 = i + zzc;
                        break;
                    case 16:
                        i = i4 * 53;
                        doubleToLongBits = zzagg.zze(obj, j);
                        byte[] bArr6 = zzaed.zza;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i4 = i + zzc;
                        break;
                    case 17:
                        i3 = i4 * 53;
                        Object zzm2 = zzagg.zzm(obj, j);
                        if (zzm2 != null) {
                            i6 = zzm2.hashCode();
                        }
                        i4 = i3 + i6;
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
                        floatToIntBits = zzagg.zzm(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    case 50:
                        i2 = i4 * 53;
                        floatToIntBits = zzagg.zzm(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i7 >= iArr.length) {
                int hashCode = ((zzadu) obj).zzc.hashCode() + (i4 * 53);
                return this.zzh ? (hashCode * 53) + ((zzadr) obj).zzb.zza.hashCode() : hashCode;
            }
            if (!zzM(obj, 0, iArr[i7])) {
                i4 = zzagg.zzm(obj, zzA(r3) & 1048575).hashCode() + (i4 * 53);
            }
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final void zzd(Object obj, Object obj2) {
        zzF(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzafq.zzE(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzafq.zzD(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int zzA = zzA(i);
            int i2 = 1048575 & zzA;
            int zzC = zzC(zzA);
            int i3 = iArr[i];
            long j = i2;
            switch (zzC) {
                case 0:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzl(obj, j, zzagg.zzk(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 1:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzj(obj, j, zzagg.zzi(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 2:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzf(obj, j, zzagg.zze(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 3:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzf(obj, j, zzagg.zze(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 4:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 5:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzf(obj, j, zzagg.zze(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 6:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 7:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzh(obj, j, zzagg.zzg(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 8:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzn(obj, j, zzagg.zzm(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 9:
                    zzo(obj, obj2, i);
                    break;
                case 10:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzn(obj, j, zzagg.zzm(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 11:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 12:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 13:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 14:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzf(obj, j, zzagg.zze(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 15:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzd(obj, j, zzagg.zzc(obj2, j));
                        zzL(obj, i);
                        break;
                    }
                case 16:
                    if (!zzK(obj2, i)) {
                        break;
                    } else {
                        zzagg.zzf(obj, j, zzagg.zze(obj2, j));
                        zzL(obj, i);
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
                    zzaef zzaefVar = (zzaef) zzagg.zzm(obj, j);
                    zzaef zzaefVar2 = (zzaef) zzagg.zzm(obj2, j);
                    int size = zzaefVar.size();
                    int size2 = zzaefVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzaefVar.zza()) {
                            zzaefVar = zzaefVar.zzg(size2 + size);
                        }
                        zzaefVar.addAll(zzaefVar2);
                    }
                    if (size > 0) {
                        zzaefVar2 = zzaefVar;
                    }
                    zzagg.zzn(obj, j, zzaefVar2);
                    break;
                case 50:
                    int i4 = zzafq.zza;
                    zzagg.zzn(obj, j, zzaex.zzb(zzagg.zzm(obj, j), zzagg.zzm(obj2, j)));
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
                    if (!zzM(obj2, i3, i)) {
                        break;
                    } else {
                        zzagg.zzn(obj, j, zzagg.zzm(obj2, j));
                        zzO(obj, i3, i);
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
                    if (!zzM(obj2, i3, i)) {
                        break;
                    } else {
                        zzagg.zzn(obj, j, zzagg.zzm(obj2, j));
                        zzO(obj, i3, i);
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    zzp(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final int zze(Object obj) {
        int i;
        int zzE;
        int zzF;
        int zzz;
        int zzE2;
        int size;
        int zzp;
        int zzE3;
        int zzE4;
        int zzE5;
        int i2;
        int zzE6;
        int zzF2;
        zzaff<T> zzaffVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = zzaffVar.zzc;
            if (i4 >= iArr.length) {
                int zzi = ((zzadu) obj).zzc.zzi() + i6;
                if (!zzaffVar.zzh) {
                    return zzi;
                }
                zzafv zzafvVar = ((zzadr) obj).zzb.zza;
                int zzc = zzafvVar.zzc();
                int i8 = 0;
                for (int i9 = 0; i9 < zzc; i9++) {
                    Map.Entry zzd = zzafvVar.zzd(i9);
                    i8 += zzadk.zzj((zzadj) ((zzafs) zzd).zza(), zzd.getValue());
                }
                for (Map.Entry entry : zzafvVar.zze()) {
                    i8 += zzadk.zzj((zzadj) entry.getKey(), entry.getValue());
                }
                return zzi + i8;
            }
            int zzA = zzaffVar.zzA(i4);
            int zzC = zzC(zzA);
            int i10 = iArr[i4];
            int i11 = iArr[i4 + 2];
            int i12 = i11 & i3;
            if (zzC <= 17) {
                if (i12 != i7) {
                    i5 = i12 == i3 ? 0 : unsafe.getInt(obj2, i12);
                    i7 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = zzA & i3;
            if (zzC >= zzadl.zzJ.zza()) {
                zzadl.zzW.zza();
            }
            long j = i13;
            switch (zzC) {
                case 0:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                    }
                    zzaffVar = this;
                    break;
                case 2:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        zzE = zzada.zzE(i10 << 3);
                        zzF = zzada.zzF(j2);
                        i6 += zzF + zzE;
                    }
                    zzaffVar = this;
                    break;
                case 3:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        zzE = zzada.zzE(i10 << 3);
                        zzF = zzada.zzF(j3);
                        i6 += zzF + zzE;
                    }
                    zzaffVar = this;
                    break;
                case 4:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        zzE = zzada.zzE(i10 << 3);
                        zzF = zzada.zzF(j4);
                        i6 += zzF + zzE;
                    }
                    zzaffVar = this;
                    break;
                case 5:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                    }
                    zzaffVar = this;
                    break;
                case 6:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                    }
                    zzaffVar = this;
                    break;
                case 7:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 1, i6);
                    }
                    zzaffVar = this;
                    break;
                case 8:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzacr) {
                            int zzE7 = zzada.zzE(i14);
                            int zzb2 = ((zzacr) object).zzb();
                            i6 = MA2.m4654c(zzb2, zzb2, zzE7, i6);
                        } else {
                            int zzE8 = zzada.zzE(i14);
                            int zzb3 = zzagl.zzb((String) object);
                            i6 = MA2.m4654c(zzb3, zzb3, zzE8, i6);
                        }
                    }
                    zzaffVar = this;
                    break;
                case 9:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzz = zzafq.zzz(i10, unsafe.getObject(obj2, j), zzaffVar.zzq(i4));
                        i6 += zzz;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzacr zzacrVar = (zzacr) unsafe.getObject(obj2, j);
                        int zzE9 = zzada.zzE(i10 << 3);
                        int zzb4 = zzacrVar.zzb();
                        i6 = MA2.m4654c(zzb4, zzb4, zzE9, i6);
                    }
                    zzaffVar = this;
                    break;
                case 11:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(unsafe.getInt(obj2, j), zzada.zzE(i10 << 3), i6);
                    }
                    zzaffVar = this;
                    break;
                case 12:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        zzE = zzada.zzE(i10 << 3);
                        zzF = zzada.zzF(j5);
                        i6 += zzF + zzE;
                    }
                    zzaffVar = this;
                    break;
                case 13:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                    }
                    zzaffVar = this;
                    break;
                case 14:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                    }
                    zzaffVar = this;
                    break;
                case 15:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        int i15 = unsafe.getInt(obj2, j);
                        i6 = MA2.m4653b((i15 >> 31) ^ (i15 + i15), zzada.zzE(i10 << 3), i6);
                    }
                    zzaffVar = this;
                    break;
                case 16:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        zzE = zzada.zzE(i10 << 3);
                        zzF = zzada.zzF((j6 >> 63) ^ (j6 + j6));
                        i6 += zzF + zzE;
                    }
                    zzaffVar = this;
                    break;
                case 17:
                    if (zzaffVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzz = zzafq.zzA(i10, (zzafc) unsafe.getObject(obj2, j), zzaffVar.zzq(i4));
                        i6 += zzz;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzz = zzafq.zzy(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 19:
                    zzz = zzafq.zzw(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i16 = zzafq.zza;
                    if (list.size() != 0) {
                        zzE2 = (zzada.zzE(i10 << 3) * list.size()) + zzafq.zzo(list);
                        i6 += zzE2;
                        break;
                    }
                    zzE2 = 0;
                    i6 += zzE2;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzafq.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzp = zzafq.zzp(list2);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i18 = zzafq.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzp = zzafq.zzs(list3);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 23:
                    zzz = zzafq.zzy(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 24:
                    zzz = zzafq.zzw(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i19 = zzafq.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        zzE2 = (zzada.zzE(i10 << 3) + 1) * size2;
                        i6 += zzE2;
                        break;
                    }
                    zzE2 = 0;
                    i6 += zzE2;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i20 = zzafq.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        zzE4 = zzada.zzE(i10 << 3) * size3;
                        if (list5 instanceof zzaen) {
                            zzaen zzaenVar = (zzaen) list5;
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object zzc2 = zzaenVar.zzc();
                                if (zzc2 instanceof zzacr) {
                                    int zzb5 = ((zzacr) zzc2).zzb();
                                    zzE4 = MA2.m4653b(zzb5, zzb5, zzE4);
                                } else {
                                    int zzb6 = zzagl.zzb((String) zzc2);
                                    zzE4 = MA2.m4653b(zzb6, zzb6, zzE4);
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object obj3 = list5.get(i22);
                                if (obj3 instanceof zzacr) {
                                    int zzb7 = ((zzacr) obj3).zzb();
                                    zzE4 = MA2.m4653b(zzb7, zzb7, zzE4);
                                } else {
                                    int zzb8 = zzagl.zzb((String) obj3);
                                    zzE4 = MA2.m4653b(zzb8, zzb8, zzE4);
                                }
                            }
                        }
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzafp zzq = zzaffVar.zzq(i4);
                    int i23 = zzafq.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        zzE5 = 0;
                    } else {
                        zzE5 = zzada.zzE(i10 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj4 = list6.get(i24);
                            if (obj4 instanceof zzaem) {
                                int zzb9 = ((zzaem) obj4).zzb();
                                zzE5 = MA2.m4653b(zzb9, zzb9, zzE5);
                            } else {
                                int zzcf = ((zzacb) obj4).zzcf(zzq);
                                zzE5 = MA2.m4653b(zzcf, zzcf, zzE5);
                            }
                        }
                    }
                    i6 += zzE5;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i25 = zzafq.zza;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        zzE4 = zzada.zzE(i10 << 3) * size5;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int zzb10 = ((zzacr) list7.get(i26)).zzb();
                            zzE4 = MA2.m4653b(zzb10, zzb10, zzE4);
                        }
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzafq.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzp = zzafq.zzt(list8);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzafq.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzp = zzafq.zzr(list9);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 31:
                    zzz = zzafq.zzw(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 32:
                    zzz = zzafq.zzy(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzz;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzafq.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzp = zzafq.zzu(list10);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzafq.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzp = zzafq.zzq(list11);
                        zzE3 = zzada.zzE(i10 << 3);
                        zzE4 = (zzE3 * size) + zzp;
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case 35:
                    int zzx = zzafq.zzx((List) unsafe.getObject(obj2, j));
                    if (zzx > 0) {
                        i6 = MA2.m4654c(zzx, zzada.zzE(i10 << 3), zzx, i6);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int zzv = zzafq.zzv((List) unsafe.getObject(obj2, j));
                    if (zzv > 0) {
                        i6 = MA2.m4654c(zzv, zzada.zzE(i10 << 3), zzv, i6);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int zzo = zzafq.zzo((List) unsafe.getObject(obj2, j));
                    if (zzo > 0) {
                        i6 = MA2.m4654c(zzo, zzada.zzE(i10 << 3), zzo, i6);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int zzp2 = zzafq.zzp((List) unsafe.getObject(obj2, j));
                    if (zzp2 > 0) {
                        i6 = MA2.m4654c(zzp2, zzada.zzE(i10 << 3), zzp2, i6);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int zzs = zzafq.zzs((List) unsafe.getObject(obj2, j));
                    if (zzs > 0) {
                        i6 = MA2.m4654c(zzs, zzada.zzE(i10 << 3), zzs, i6);
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    int zzx2 = zzafq.zzx((List) unsafe.getObject(obj2, j));
                    if (zzx2 > 0) {
                        i6 = MA2.m4654c(zzx2, zzada.zzE(i10 << 3), zzx2, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    int zzv2 = zzafq.zzv((List) unsafe.getObject(obj2, j));
                    if (zzv2 > 0) {
                        i6 = MA2.m4654c(zzv2, zzada.zzE(i10 << 3), zzv2, i6);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i31 = zzafq.zza;
                    int size6 = list12.size();
                    if (size6 > 0) {
                        i6 = MA2.m4654c(size6, zzada.zzE(i10 << 3), size6, i6);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int zzt = zzafq.zzt((List) unsafe.getObject(obj2, j));
                    if (zzt > 0) {
                        i6 = MA2.m4654c(zzt, zzada.zzE(i10 << 3), zzt, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    int zzr = zzafq.zzr((List) unsafe.getObject(obj2, j));
                    if (zzr > 0) {
                        i6 = MA2.m4654c(zzr, zzada.zzE(i10 << 3), zzr, i6);
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    int zzv3 = zzafq.zzv((List) unsafe.getObject(obj2, j));
                    if (zzv3 > 0) {
                        i6 = MA2.m4654c(zzv3, zzada.zzE(i10 << 3), zzv3, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    int zzx3 = zzafq.zzx((List) unsafe.getObject(obj2, j));
                    if (zzx3 > 0) {
                        i6 = MA2.m4654c(zzx3, zzada.zzE(i10 << 3), zzx3, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    int zzu = zzafq.zzu((List) unsafe.getObject(obj2, j));
                    if (zzu > 0) {
                        i6 = MA2.m4654c(zzu, zzada.zzE(i10 << 3), zzu, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    int zzq2 = zzafq.zzq((List) unsafe.getObject(obj2, j));
                    if (zzq2 > 0) {
                        i6 = MA2.m4654c(zzq2, zzada.zzE(i10 << 3), zzq2, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzafp zzq3 = zzaffVar.zzq(i4);
                    int i32 = zzafq.zza;
                    int size7 = list13.size();
                    if (size7 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (int i33 = 0; i33 < size7; i33++) {
                            i2 += zzafq.zzA(i10, (zzafc) list13.get(i33), zzq3);
                        }
                    }
                    i6 += i2;
                    break;
                case 50:
                    zzaew zzaewVar = (zzaew) unsafe.getObject(obj2, j);
                    zzaev zzaevVar = (zzaev) zzaffVar.zzr(i4);
                    if (!zzaewVar.isEmpty()) {
                        zzE4 = 0;
                        for (Map.Entry entry2 : zzaewVar.entrySet()) {
                            zzE4 += zzaevVar.zzd(i10, entry2.getKey(), entry2.getValue());
                        }
                        i6 += zzE4;
                        break;
                    }
                    zzE4 = 0;
                    i6 += zzE4;
                case AD_REWARD_USER_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        long zzH = zzH(obj2, j);
                        zzE6 = zzada.zzE(i10 << 3);
                        zzF2 = zzada.zzF(zzH);
                        i6 += zzF2 + zzE6;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        long zzH2 = zzH(obj2, j);
                        zzE6 = zzada.zzE(i10 << 3);
                        zzF2 = zzada.zzF(zzH2);
                        i6 += zzF2 + zzE6;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        long zzG = zzG(obj2, j);
                        zzE6 = zzada.zzE(i10 << 3);
                        zzF2 = zzada.zzF(zzG);
                        i6 += zzF2 + zzE6;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 1, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        int i34 = i10 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzacr) {
                            int zzE10 = zzada.zzE(i34);
                            int zzb11 = ((zzacr) object2).zzb();
                            i6 = MA2.m4654c(zzb11, zzb11, zzE10, i6);
                            break;
                        } else {
                            int zzE11 = zzada.zzE(i34);
                            int zzb12 = zzagl.zzb((String) object2);
                            i6 = MA2.m4654c(zzb12, zzb12, zzE11, i6);
                            break;
                        }
                    } else {
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        zzz = zzafq.zzz(i10, unsafe.getObject(obj2, j), zzaffVar.zzq(i4));
                        i6 += zzz;
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        zzacr zzacrVar2 = (zzacr) unsafe.getObject(obj2, j);
                        int zzE12 = zzada.zzE(i10 << 3);
                        int zzb13 = zzacrVar2.zzb();
                        i6 = MA2.m4654c(zzb13, zzb13, zzE12, i6);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(zzG(obj2, j), zzada.zzE(i10 << 3), i6);
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        long zzG2 = zzG(obj2, j);
                        zzE6 = zzada.zzE(i10 << 3);
                        zzF2 = zzada.zzF(zzG2);
                        i6 += zzF2 + zzE6;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4653b(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        int zzG3 = zzG(obj2, j);
                        i6 = MA2.m4653b((zzG3 >> 31) ^ (zzG3 + zzG3), zzada.zzE(i10 << 3), i6);
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        long zzH3 = zzH(obj2, j);
                        zzE6 = zzada.zzE(i10 << 3);
                        zzF2 = zzada.zzF((zzH3 >> 63) ^ (zzH3 + zzH3));
                        i6 += zzF2 + zzE6;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (zzaffVar.zzM(obj2, i10, i4)) {
                        zzz = zzafq.zzA(i10, (zzafc) unsafe.getObject(obj2, j), zzaffVar.zzq(i4));
                        i6 += zzz;
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            obj2 = obj;
            i3 = 1048575;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.measurement.zzafp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r19, com.google.android.gms.internal.measurement.zzago r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaff.zzf(java.lang.Object, com.google.android.gms.internal.measurement.zzago):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:244:0x0072, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05a5 A[LOOP:2: B:112:0x05a1->B:114:0x05a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0562 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0572 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzafp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzg(java.lang.Object r12, com.google.android.gms.internal.measurement.zzafo r13, com.google.android.gms.internal.measurement.zzadf r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaff.zzg(java.lang.Object, com.google.android.gms.internal.measurement.zzafo, com.google.android.gms.internal.measurement.zzadf):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzi(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.measurement.zzacg r37) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaff.zzi(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzacg):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zzacg zzacgVar) throws IOException {
        zzi(obj, bArr, i, i2, 0, zzacgVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
    public final void zzk(Object obj) {
        if (zzE(obj)) {
            if (obj instanceof zzadu) {
                zzadu zzaduVar = (zzadu) obj;
                zzaduVar.zzcp(Integer.MAX_VALUE);
                zzaduVar.zza = 0;
                zzaduVar.zzci();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzA = zzA(i);
                int i2 = 1048575 & zzA;
                int zzC = zzC(zzA);
                long j = i2;
                if (zzC != 9) {
                    if (zzC != 60 && zzC != 68) {
                        switch (zzC) {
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
                                ((zzaef) zzagg.zzm(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzaew) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzq(i).zzk(zzb.getObject(obj, j));
                    }
                }
                if (zzK(obj, i)) {
                    zzq(i).zzk(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzj(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzafp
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
            if ((268435456 & zzA) != 0 && !zzJ(obj2, i6, i, i2, i9)) {
                return false;
            }
            int zzC = zzC(zzA);
            if (zzC != 9 && zzC != 17) {
                if (zzC != 27) {
                    if (zzC == 60 || zzC == 68) {
                        if (zzM(obj2, iArr[i6], i6) && !zzy(obj2, zzA, zzq(i6))) {
                            return false;
                        }
                    } else if (zzC != 49) {
                        if (zzC != 50) {
                            continue;
                        } else {
                            zzaew zzaewVar = (zzaew) zzagg.zzm(obj2, zzA & 1048575);
                            if (!zzaewVar.isEmpty() && ((zzaev) zzr(i6)).zze().zzc.zza() == zzagn.MESSAGE) {
                                zzafp zzafpVar = null;
                                for (Object obj3 : zzaewVar.values()) {
                                    if (zzafpVar == null) {
                                        zzafpVar = zzafl.zza().zzb(obj3.getClass());
                                    }
                                    if (!zzafpVar.zzl(obj3)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                List list = (List) zzagg.zzm(obj2, zzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzafp zzq = zzq(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!zzq.zzl(list.get(i10))) {
                            return false;
                        }
                    }
                }
            } else if (zzJ(obj2, i6, i, i2, i9) && !zzy(obj2, zzA, zzq(i6))) {
                return false;
            }
            i3++;
            obj = obj2;
            i5 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzadr) obj).zzb.zze();
    }
}
