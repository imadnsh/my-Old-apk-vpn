package com.google.android.gms.internal.play_billing;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.MA2;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgo<T> implements zzgv<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzho.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgl zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzhh zzl;
    private final zzev zzm;

    private zzgo(int[] iArr, Object[] objArr, int i, int i2, zzgl zzglVar, boolean z, int[] iArr2, int i3, int i4, zzgq zzgqVar, zzfy zzfyVar, zzhh zzhhVar, zzev zzevVar, zzgg zzggVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzevVar != null && (zzglVar instanceof zzff)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzhhVar;
        this.zzm = zzevVar;
        this.zzg = zzglVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            int zzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC8432xM.m35717c(this.zzc[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzgv zzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzM(obj2, i2, i)) {
            int zzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC8432xM.m35717c(iArr[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzgv zzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int zzp = zzp(i);
        long j = 1048575 & zzp;
        if (j == 1048575) {
            return;
        }
        zzho.zzq(obj, j, (1 << (zzp >>> 20)) | zzho.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzho.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int zzp = zzp(i);
        long j = zzp & 1048575;
        if (j != 1048575) {
            return (zzho.zzc(obj, j) & (1 << (zzp >>> 20))) != 0;
        }
        int zzs = zzs(i);
        long j2 = zzs & 1048575;
        switch (zzr(zzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzho.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzho.zzb(obj, j2)) != 0;
            case 2:
                return zzho.zzd(obj, j2) != 0;
            case 3:
                return zzho.zzd(obj, j2) != 0;
            case 4:
                return zzho.zzc(obj, j2) != 0;
            case 5:
                return zzho.zzd(obj, j2) != 0;
            case 6:
                return zzho.zzc(obj, j2) != 0;
            case 7:
                return zzho.zzw(obj, j2);
            case 8:
                Object zzf = zzho.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzei) {
                    return !zzei.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzho.zzf(obj, j2) != null;
            case 10:
                return !zzei.zzb.equals(zzho.zzf(obj, j2));
            case 11:
                return zzho.zzc(obj, j2) != 0;
            case 12:
                return zzho.zzc(obj, j2) != 0;
            case 13:
                return zzho.zzc(obj, j2) != 0;
            case 14:
                return zzho.zzd(obj, j2) != 0;
            case 15:
                return zzho.zzc(obj, j2) != 0;
            case 16:
                return zzho.zzd(obj, j2) != 0;
            case 17:
                return zzho.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzgv zzgvVar) {
        return zzgvVar.zzk(zzho.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzfi) {
            return ((zzfi) obj).zzz();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzho.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzho.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzhu zzhuVar) throws IOException {
        if (obj instanceof String) {
            zzhuVar.zzG(i, (String) obj);
        } else {
            zzhuVar.zzd(i, (zzei) obj);
        }
    }

    public static zzhi zzd(Object obj) {
        zzfi zzfiVar = (zzfi) obj;
        zzhi zzhiVar = zzfiVar.zzc;
        if (zzhiVar != zzhi.zzc()) {
            return zzhiVar;
        }
        zzhi zzf = zzhi.zzf();
        zzfiVar.zzc = zzf;
        return zzf;
    }

    public static zzgo zzl(Class cls, zzgi zzgiVar, zzgq zzgqVar, zzfy zzfyVar, zzhh zzhhVar, zzev zzevVar, zzgg zzggVar) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char charAt2;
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
        char charAt9;
        int i16;
        zzgu zzguVar;
        int i17;
        Object[] objArr;
        int i18;
        int i19;
        int i20;
        int objectFieldOffset;
        int i21;
        int i22;
        char c;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Field zzz;
        char charAt10;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Field zzz2;
        Field zzz3;
        int i34;
        char charAt11;
        int i35;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        if (!(zzgiVar instanceof zzgu)) {
            throw null;
        }
        zzgu zzguVar2 = (zzgu) zzgiVar;
        String zzd = zzguVar2.zzd();
        int length = zzd.length();
        char c2 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i = i39 + 1;
                if (zzd.charAt(i39) < 55296) {
                    break;
                }
                i39 = i;
            }
        } else {
            i = 1;
        }
        int i40 = i + 1;
        int charAt15 = zzd.charAt(i);
        if (charAt15 >= 55296) {
            int i41 = charAt15 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                charAt14 = zzd.charAt(i40);
                if (charAt14 < 55296) {
                    break;
                }
                i41 |= (charAt14 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            charAt15 = i41 | (charAt14 << i42);
            i40 = i38;
        }
        if (charAt15 == 0) {
            i3 = 0;
            i6 = 0;
            charAt = 0;
            i2 = 0;
            i4 = 0;
            i5 = 0;
            iArr = zza;
            i7 = 0;
        } else {
            int i43 = i40 + 1;
            int charAt16 = zzd.charAt(i40);
            if (charAt16 >= 55296) {
                int i44 = charAt16 & 8191;
                int i45 = 13;
                while (true) {
                    i15 = i43 + 1;
                    charAt9 = zzd.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i15;
                }
                charAt16 = i44 | (charAt9 << i45);
                i43 = i15;
            }
            int i46 = i43 + 1;
            int charAt17 = zzd.charAt(i43);
            if (charAt17 >= 55296) {
                int i47 = charAt17 & 8191;
                int i48 = 13;
                while (true) {
                    i14 = i46 + 1;
                    charAt8 = zzd.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i14;
                }
                charAt17 = i47 | (charAt8 << i48);
                i46 = i14;
            }
            int i49 = i46 + 1;
            int charAt18 = zzd.charAt(i46);
            if (charAt18 >= 55296) {
                int i50 = charAt18 & 8191;
                int i51 = 13;
                while (true) {
                    i13 = i49 + 1;
                    charAt7 = zzd.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i13;
                }
                charAt18 = i50 | (charAt7 << i51);
                i49 = i13;
            }
            int i52 = i49 + 1;
            int charAt19 = zzd.charAt(i49);
            if (charAt19 >= 55296) {
                int i53 = charAt19 & 8191;
                int i54 = 13;
                while (true) {
                    i12 = i52 + 1;
                    charAt6 = zzd.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i12;
                }
                charAt19 = i53 | (charAt6 << i54);
                i52 = i12;
            }
            int i55 = i52 + 1;
            charAt = zzd.charAt(i52);
            if (charAt >= 55296) {
                int i56 = charAt & 8191;
                int i57 = 13;
                while (true) {
                    i11 = i55 + 1;
                    charAt5 = zzd.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i11;
                }
                charAt = i56 | (charAt5 << i57);
                i55 = i11;
            }
            int i58 = i55 + 1;
            int charAt20 = zzd.charAt(i55);
            if (charAt20 >= 55296) {
                int i59 = charAt20 & 8191;
                int i60 = 13;
                while (true) {
                    i10 = i58 + 1;
                    charAt4 = zzd.charAt(i58);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i10;
                }
                charAt20 = i59 | (charAt4 << i60);
                i58 = i10;
            }
            int i61 = i58 + 1;
            int charAt21 = zzd.charAt(i58);
            if (charAt21 >= 55296) {
                int i62 = charAt21 & 8191;
                int i63 = 13;
                while (true) {
                    i9 = i61 + 1;
                    charAt3 = zzd.charAt(i61);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i62 |= (charAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i9;
                }
                charAt21 = i62 | (charAt3 << i63);
                i61 = i9;
            }
            int i64 = i61 + 1;
            int charAt22 = zzd.charAt(i61);
            if (charAt22 >= 55296) {
                int i65 = charAt22 & 8191;
                int i66 = 13;
                while (true) {
                    i8 = i64 + 1;
                    charAt2 = zzd.charAt(i64);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i65 |= (charAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i8;
                }
                charAt22 = i65 | (charAt2 << i66);
                i64 = i8;
            }
            int i67 = charAt16 + charAt16 + charAt17;
            int[] iArr2 = new int[charAt22 + charAt20 + charAt21];
            int i68 = charAt20;
            i2 = charAt18;
            i3 = i68;
            i4 = charAt19;
            i5 = charAt22;
            i6 = i67;
            iArr = iArr2;
            i7 = charAt16;
            i40 = i64;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzguVar2.zze();
        Class<?> cls2 = zzguVar2.zza().getClass();
        int i69 = i5 + i3;
        int i70 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr2 = new Object[i70];
        int i71 = i5;
        int i72 = i69;
        int i73 = 0;
        int i74 = 0;
        while (i40 < length) {
            int i75 = i40 + 1;
            int charAt23 = zzd.charAt(i40);
            if (charAt23 >= c2) {
                int i76 = charAt23 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i37 = i77 + 1;
                    charAt13 = zzd.charAt(i77);
                    if (charAt13 < c2) {
                        break;
                    }
                    i76 |= (charAt13 & 8191) << i78;
                    i78 += 13;
                    i77 = i37;
                }
                charAt23 = i76 | (charAt13 << i78);
                i16 = i37;
            } else {
                i16 = i75;
            }
            int i79 = i16 + 1;
            int charAt24 = zzd.charAt(i16);
            if (charAt24 >= c2) {
                int i80 = charAt24 & 8191;
                int i81 = i79;
                int i82 = 13;
                while (true) {
                    i36 = i81 + 1;
                    charAt12 = zzd.charAt(i81);
                    zzguVar = zzguVar2;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i80 |= (charAt12 & 8191) << i82;
                    i82 += 13;
                    i81 = i36;
                    zzguVar2 = zzguVar;
                }
                charAt24 = i80 | (charAt12 << i82);
                i17 = i36;
            } else {
                zzguVar = zzguVar2;
                i17 = i79;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i74] = i73;
                i74++;
            }
            int i83 = charAt24 & 255;
            int i84 = length;
            int i85 = charAt24 & 2048;
            if (i83 >= 51) {
                int i86 = i17 + 1;
                int charAt25 = zzd.charAt(i17);
                if (charAt25 >= 55296) {
                    int i87 = charAt25 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i34 = i88 + 1;
                        charAt11 = zzd.charAt(i88);
                        i35 = i87;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i87 = i35 | ((charAt11 & 8191) << i89);
                        i89 += 13;
                        i88 = i34;
                    }
                    charAt25 = i35 | (charAt11 << i89);
                    i32 = i34;
                } else {
                    i32 = i86;
                }
                int i90 = charAt25;
                int i91 = i83 - 51;
                int i92 = i32;
                if (i91 == 9 || i91 == 17) {
                    objArr2[MA2.m4673v(i73, 3, 1)] = zze[i6];
                    i33 = i85;
                    i6++;
                } else {
                    if (i91 == 12) {
                        if (zzguVar.zzc() == 1 || i85 != 0) {
                            objArr2[MA2.m4673v(i73, 3, 1)] = zze[i6];
                            i6++;
                        } else {
                            i33 = 0;
                        }
                    }
                    i33 = i85;
                }
                int i93 = i90 + i90;
                Object obj = zze[i93];
                int i94 = i33;
                if (obj instanceof Field) {
                    zzz2 = (Field) obj;
                } else {
                    zzz2 = zzz(cls2, (String) obj);
                    zze[i93] = zzz2;
                }
                Object[] objArr3 = objArr2;
                int i95 = i6;
                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzz2);
                int i96 = i93 + 1;
                Object obj2 = zze[i96];
                if (obj2 instanceof Field) {
                    zzz3 = (Field) obj2;
                } else {
                    zzz3 = zzz(cls2, (String) obj2);
                    zze[i96] = zzz3;
                }
                int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzz3);
                i19 = i7;
                i27 = i95;
                i20 = i73;
                c = 55296;
                i21 = objectFieldOffset3;
                i26 = objectFieldOffset2;
                i85 = i94;
                i18 = charAt23;
                i40 = i92;
                objArr = objArr3;
                i25 = 0;
            } else {
                Object[] objArr4 = objArr2;
                int i97 = i6 + 1;
                objArr = objArr4;
                Field zzz4 = zzz(cls2, (String) zze[i6]);
                i18 = charAt23;
                if (i83 == 9 || i83 == 17) {
                    i19 = i7;
                    objArr[MA2.m4673v(i73, 3, 1)] = zzz4.getType();
                } else {
                    if (i83 == 27) {
                        i19 = i7;
                        i29 = 3;
                        i30 = 1;
                        i31 = i6 + 2;
                    } else if (i83 == 49) {
                        i31 = i6 + 2;
                        i19 = i7;
                        i29 = 3;
                        i30 = 1;
                    } else {
                        if (i83 == 12 || i83 == 30 || i83 == 44) {
                            i19 = i7;
                            if (zzguVar.zzc() == 1 || i85 != 0) {
                                i31 = i6 + 2;
                                objArr[MA2.m4673v(i73, 3, 1)] = zze[i97];
                                i97 = i31;
                            } else {
                                i20 = i73;
                                i85 = 0;
                            }
                        } else if (i83 == 50) {
                            int i98 = i6 + 2;
                            int i99 = i71 + 1;
                            iArr[i71] = i73;
                            int i100 = i73 / 3;
                            int i101 = i100 + i100;
                            objArr[i101] = zze[i97];
                            if (i85 != 0) {
                                i97 = i6 + 3;
                                objArr[i101 + 1] = zze[i98];
                                i20 = i73;
                                i71 = i99;
                            } else {
                                i97 = i98;
                                i20 = i73;
                                i71 = i99;
                                i85 = 0;
                            }
                            i19 = i7;
                        } else {
                            i19 = i7;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzz4);
                        i21 = 1048575;
                        if ((charAt24 & 4096) != 0 || i83 > 17) {
                            i22 = i97;
                            c = 55296;
                            i23 = i17;
                            i24 = 0;
                        } else {
                            int i102 = i17 + 1;
                            int charAt26 = zzd.charAt(i17);
                            if (charAt26 >= 55296) {
                                int i103 = charAt26 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i28 = i102 + 1;
                                    charAt10 = zzd.charAt(i102);
                                    if (charAt10 < 55296) {
                                        break;
                                    }
                                    i103 |= (charAt10 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i28;
                                }
                                charAt26 = i103 | (charAt10 << i104);
                            } else {
                                i28 = i102;
                            }
                            int i105 = (charAt26 / 32) + i19 + i19;
                            Object obj3 = zze[i105];
                            if (obj3 instanceof Field) {
                                zzz = (Field) obj3;
                            } else {
                                zzz = zzz(cls2, (String) obj3);
                                zze[i105] = zzz;
                            }
                            i22 = i97;
                            i24 = charAt26 % 32;
                            i21 = (int) unsafe.objectFieldOffset(zzz);
                            i23 = i28;
                            c = 55296;
                        }
                        if (i83 >= 18 || i83 > 49) {
                            i25 = i24;
                            i26 = objectFieldOffset;
                            int i106 = i23;
                            i27 = i22;
                            i40 = i106;
                        } else {
                            int i107 = i72 + 1;
                            iArr[i72] = objectFieldOffset;
                            i25 = i24;
                            i26 = objectFieldOffset;
                            int i108 = i23;
                            i27 = i22;
                            i40 = i108;
                            i72 = i107;
                        }
                    }
                    objArr[MA2.m4673v(i73, i29, i30)] = zze[i97];
                    i97 = i31;
                }
                i20 = i73;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzz4);
                i21 = 1048575;
                if ((charAt24 & 4096) != 0) {
                }
                i22 = i97;
                c = 55296;
                i23 = i17;
                i24 = 0;
                if (i83 >= 18) {
                }
                i25 = i24;
                i26 = objectFieldOffset;
                int i1062 = i23;
                i27 = i22;
                i40 = i1062;
            }
            int i109 = i20 + 1;
            iArr3[i20] = i18;
            int i110 = i20 + 2;
            iArr3[i109] = ((charAt24 & 512) != 0 ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | (i85 != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | i26;
            iArr3[i110] = (i25 << 20) | i21;
            i73 = i20 + 3;
            i6 = i27;
            length = i84;
            c2 = c;
            zzguVar2 = zzguVar;
            i7 = i19;
            objArr2 = objArr;
        }
        return new zzgo(iArr3, objArr2, i2, i4, zzguVar2.zza(), false, iArr, i5, i69, zzgqVar, zzfyVar, zzhhVar, zzevVar, zzggVar);
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzho.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzho.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzho.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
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

    private static int zzr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzho.zzf(obj, j)).longValue();
    }

    private final zzfl zzu(int i) {
        int i2 = i / 3;
        return (zzfl) this.zzd[i2 + i2 + 1];
    }

    private final zzgv zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgv zzgvVar = (zzgv) objArr[i3];
        if (zzgvVar != null) {
            return zzgvVar;
        }
        zzgv zzb2 = zzgs.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzgv zzv = zzv(i);
        int zzs = zzs(i) & 1048575;
        if (!zzI(obj, i)) {
            return zzv.zze();
        }
        Object object = zzb.getObject(obj, zzs);
        if (zzL(object)) {
            return object;
        }
        Object zze = zzv.zze();
        if (object != null) {
            zzv.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzgv zzv = zzv(i2);
        if (!zzM(obj, i, i2)) {
            return zzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i2) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object zze = zzv.zze();
        if (object != null) {
            zzv.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzz(Class cls, String str) {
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
            StringBuilder m34593k = AbstractC13186t92.m34593k("Field ", str, " for ", name, " not found. Known fields are ");
            m34593k.append(arrays);
            throw new RuntimeException(m34593k.toString(), e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final int zza(Object obj) {
        int i;
        int zzC;
        int zzD;
        int zzC2;
        int zzd;
        int zzC3;
        int zzh;
        int zzy;
        int zzC4;
        int size;
        int zzl;
        int zzC5;
        int zzC6;
        int zzC7;
        int zze;
        int zzC8;
        int zzC9;
        int i2;
        int zzC10;
        int zzD2;
        zzgo<T> zzgoVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = zzgoVar.zzc;
            if (i4 >= iArr.length) {
                int zza2 = ((zzfi) obj).zzc.zza() + i6;
                if (!zzgoVar.zzh) {
                    return zza2;
                }
                zzhd zzhdVar = ((zzff) obj).zzb.zza;
                int zzc = zzhdVar.zzc();
                int i8 = 0;
                for (int i9 = 0; i9 < zzc; i9++) {
                    Map.Entry zzg = zzhdVar.zzg(i9);
                    i8 += zzez.zzc((zzey) ((zzgz) zzg).zza(), zzg.getValue());
                }
                for (Map.Entry entry : zzhdVar.zzd()) {
                    i8 += zzez.zzc((zzey) entry.getKey(), entry.getValue());
                }
                return zza2 + i8;
            }
            int zzs = zzgoVar.zzs(i4);
            int zzr = zzr(zzs);
            int i10 = iArr[i4];
            int i11 = iArr[i4 + 2];
            int i12 = i11 & i3;
            if (zzr <= 17) {
                if (i12 != i7) {
                    i5 = i12 == i3 ? 0 : unsafe.getInt(obj2, i12);
                    i7 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = zzs & i3;
            if (zzr >= zzfa.zzJ.zza()) {
                zzfa.zzW.zza();
            }
            long j = i13;
            switch (zzr) {
                case 0:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 1:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 2:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        zzC = zzep.zzC(i10 << 3);
                        zzD = zzep.zzD(j2);
                        i6 += zzD + zzC;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 3:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        zzC = zzep.zzC(i10 << 3);
                        zzD = zzep.zzD(j3);
                        i6 += zzD + zzC;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 4:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        zzC = zzep.zzC(i10 << 3);
                        zzD = zzep.zzD(j4);
                        i6 += zzD + zzC;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 5:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 6:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 7:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 1, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 8:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzei) {
                            zzC2 = zzep.zzC(i14);
                            zzd = ((zzei) object).zzd();
                            zzC3 = zzep.zzC(zzd);
                            i6 += zzC3 + zzd + zzC2;
                        } else {
                            zzC = zzep.zzC(i14);
                            zzD = zzep.zzB((String) object);
                            i6 += zzD + zzC;
                        }
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 9:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzh = zzgx.zzh(i10, unsafe.getObject(obj2, j), zzgoVar.zzv(i4));
                        i6 += zzh;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 10:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzei zzeiVar = (zzei) unsafe.getObject(obj2, j);
                        zzC2 = zzep.zzC(i10 << 3);
                        zzd = zzeiVar.zzd();
                        zzC3 = zzep.zzC(zzd);
                        i6 += zzC3 + zzd + zzC2;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 11:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(unsafe.getInt(obj2, j), zzep.zzC(i10 << 3), i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 12:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        zzC = zzep.zzC(i10 << 3);
                        zzD = zzep.zzD(j5);
                        i6 += zzD + zzC;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 13:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 14:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 15:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        int i15 = unsafe.getInt(obj2, j);
                        i6 = MA2.m4670s((i15 >> 31) ^ (i15 + i15), zzep.zzC(i10 << 3), i6);
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 16:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        zzC = zzep.zzC(i10 << 3);
                        zzD = zzep.zzD((j6 >> 63) ^ (j6 + j6));
                        i6 += zzD + zzC;
                    }
                    zzgoVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 17:
                    if (zzgoVar.zzJ(obj2, i4, i7, i5, i)) {
                        zzy = zzep.zzy(i10, (zzgl) unsafe.getObject(obj2, j), zzgoVar.zzv(i4));
                        i6 += zzy;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 18:
                    zzh = zzgx.zzd(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 19:
                    zzh = zzgx.zzb(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i16 = zzgx.zza;
                    if (list.size() != 0) {
                        zzC4 = (zzep.zzC(i10 << 3) * list.size()) + zzgx.zzg(list);
                        i6 += zzC4;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC4 = 0;
                    i6 += zzC4;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzgx.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzl = zzgx.zzl(list2);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i18 = zzgx.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzl = zzgx.zzf(list3);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 23:
                    zzh = zzgx.zzd(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 24:
                    zzh = zzgx.zzb(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i19 = zzgx.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        zzC4 = (zzep.zzC(i10 << 3) + 1) * size2;
                        i6 += zzC4;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC4 = 0;
                    i6 += zzC4;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i20 = zzgx.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        zzC6 = zzep.zzC(i10 << 3) * size3;
                        if (list5 instanceof zzfx) {
                            zzfx zzfxVar = (zzfx) list5;
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object zza3 = zzfxVar.zza();
                                if (zza3 instanceof zzei) {
                                    int zzd2 = ((zzei) zza3).zzd();
                                    zzC6 = MA2.m4670s(zzd2, zzd2, zzC6);
                                } else {
                                    zzC6 = zzep.zzB((String) zza3) + zzC6;
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object obj3 = list5.get(i22);
                                if (obj3 instanceof zzei) {
                                    int zzd3 = ((zzei) obj3).zzd();
                                    zzC6 = MA2.m4670s(zzd3, zzd3, zzC6);
                                } else {
                                    zzC6 = zzep.zzB((String) obj3) + zzC6;
                                }
                            }
                        }
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzgv zzv = zzgoVar.zzv(i4);
                    int i23 = zzgx.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        zzC7 = 0;
                    } else {
                        zzC7 = zzep.zzC(i10 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj4 = list6.get(i24);
                            if (obj4 instanceof zzfw) {
                                int zza4 = ((zzfw) obj4).zza();
                                zzC7 = MA2.m4670s(zza4, zza4, zzC7);
                            } else {
                                zzC7 = zzep.zzA((zzgl) obj4, zzv) + zzC7;
                            }
                        }
                    }
                    i6 += zzC7;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i25 = zzgx.zza;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        zzC6 = zzep.zzC(i10 << 3) * size5;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int zzd4 = ((zzei) list7.get(i26)).zzd();
                            zzC6 = MA2.m4670s(zzd4, zzd4, zzC6);
                        }
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzgx.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzl = zzgx.zzk(list8);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzgx.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzl = zzgx.zza(list9);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 31:
                    zzh = zzgx.zzb(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 32:
                    zzh = zzgx.zzd(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzh;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzgx.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzl = zzgx.zzi(list10);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzgx.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzl = zzgx.zzj(list11);
                        zzC5 = zzep.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzl;
                        i6 += zzC6;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 35:
                    zze = zzgx.zze((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 36:
                    zze = zzgx.zzc((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 37:
                    zze = zzgx.zzg((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 38:
                    zze = zzgx.zzl((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 39:
                    zze = zzgx.zzf((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    zze = zzgx.zze((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    zze = zzgx.zzc((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i31 = zzgx.zza;
                    zze = list12.size();
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 43:
                    zze = zzgx.zzk((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    zze = zzgx.zza((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case SDK_INIT_API_VALUE:
                    zze = zzgx.zzc((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_START_EVENT_VALUE:
                    zze = zzgx.zze((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_CLICK_EVENT_VALUE:
                    zze = zzgx.zzi((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    zze = zzgx.zzj((List) unsafe.getObject(obj2, j));
                    if (zze > 0) {
                        zzC8 = zzep.zzC(i10 << 3);
                        zzC9 = zzep.zzC(zze);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzgv zzv2 = zzgoVar.zzv(i4);
                    int i32 = zzgx.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (int i33 = 0; i33 < size6; i33++) {
                            i2 += zzep.zzy(i10, (zzgl) list13.get(i33), zzv2);
                        }
                    }
                    i6 += i2;
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 50:
                    zzgf zzgfVar = (zzgf) unsafe.getObject(obj2, j);
                    if (zzgfVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzgfVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case AD_REWARD_USER_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        long zzt = zzt(obj2, j);
                        zzC10 = zzep.zzC(i10 << 3);
                        zzD2 = zzep.zzD(zzt);
                        i6 += zzD2 + zzC10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        long zzt2 = zzt(obj2, j);
                        zzC10 = zzep.zzC(i10 << 3);
                        zzD2 = zzep.zzD(zzt2);
                        i6 += zzD2 + zzC10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        long zzo = zzo(obj2, j);
                        zzC10 = zzep.zzC(i10 << 3);
                        zzD2 = zzep.zzD(zzo);
                        i6 += zzD2 + zzC10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case AD_VISIBILITY_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 1, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        int i34 = i10 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzei) {
                            zze = zzep.zzC(i34);
                            zzC8 = ((zzei) object2).zzd();
                            zzC9 = zzep.zzC(zzC8);
                            i6 += zzC9 + zzC8 + zze;
                            i4 += 3;
                            obj2 = obj;
                            i3 = 1048575;
                        } else {
                            zzC10 = zzep.zzC(i34);
                            zzD2 = zzep.zzB((String) object2);
                            i6 += zzD2 + zzC10;
                            i4 += 3;
                            obj2 = obj;
                            i3 = 1048575;
                        }
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        zzh = zzgx.zzh(i10, unsafe.getObject(obj2, j), zzgoVar.zzv(i4));
                        i6 += zzh;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        zzei zzeiVar2 = (zzei) unsafe.getObject(obj2, j);
                        zze = zzep.zzC(i10 << 3);
                        zzC8 = zzeiVar2.zzd();
                        zzC9 = zzep.zzC(zzC8);
                        i6 += zzC9 + zzC8 + zze;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 62:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(zzo(obj2, j), zzep.zzC(i10 << 3), i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        long zzo2 = zzo(obj2, j);
                        zzC10 = zzep.zzC(i10 << 3);
                        zzD2 = zzep.zzD(zzo2);
                        i6 += zzD2 + zzC10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case 64:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 4, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case 65:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        i6 = MA2.m4670s(i10 << 3, 8, i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        int zzo3 = zzo(obj2, j);
                        i6 = MA2.m4670s((zzo3 >> 31) ^ (zzo3 + zzo3), zzep.zzC(i10 << 3), i6);
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        long zzt3 = zzt(obj2, j);
                        zzC10 = zzep.zzC(i10 << 3);
                        zzD2 = zzep.zzD((zzt3 >> 63) ^ (zzt3 + zzt3));
                        i6 += zzD2 + zzC10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (zzgoVar.zzM(obj2, i10, i4)) {
                        zzy = zzep.zzy(i10, (zzgl) unsafe.getObject(obj2, j), zzgoVar.zzv(i4));
                        i6 += zzy;
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = 1048575;
                    }
                default:
                    i4 += 3;
                    obj2 = obj;
                    i3 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final int zzb(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int zzc;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i4 >= iArr.length) {
                int hashCode = ((zzfi) obj).zzc.hashCode() + (i5 * 53);
                return this.zzh ? (hashCode * 53) + ((zzff) obj).zzb.zza.hashCode() : hashCode;
            }
            int zzs = zzs(i4);
            int i6 = 1048575 & zzs;
            int zzr = zzr(zzs);
            int i7 = iArr[i4];
            long j = i6;
            int i8 = 37;
            switch (zzr) {
                case 0:
                    i = i5 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzho.zza(obj, j));
                    byte[] bArr = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 1:
                    i2 = i5 * 53;
                    floatToIntBits = Float.floatToIntBits(zzho.zzb(obj, j));
                    i5 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i5 * 53;
                    doubleToLongBits = zzho.zzd(obj, j);
                    byte[] bArr2 = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 3:
                    i = i5 * 53;
                    doubleToLongBits = zzho.zzd(obj, j);
                    byte[] bArr3 = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 4:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 5:
                    i = i5 * 53;
                    doubleToLongBits = zzho.zzd(obj, j);
                    byte[] bArr4 = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 6:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 7:
                    i2 = i5 * 53;
                    floatToIntBits = zzfo.zza(zzho.zzw(obj, j));
                    i5 = floatToIntBits + i2;
                    break;
                case 8:
                    i2 = i5 * 53;
                    floatToIntBits = ((String) zzho.zzf(obj, j)).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 9:
                    i3 = i5 * 53;
                    Object zzf = zzho.zzf(obj, j);
                    if (zzf != null) {
                        i8 = zzf.hashCode();
                    }
                    i5 = i3 + i8;
                    break;
                case 10:
                    i2 = i5 * 53;
                    floatToIntBits = zzho.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 11:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 12:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 13:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 14:
                    i = i5 * 53;
                    doubleToLongBits = zzho.zzd(obj, j);
                    byte[] bArr5 = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 15:
                    i = i5 * 53;
                    zzc = zzho.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 16:
                    i = i5 * 53;
                    doubleToLongBits = zzho.zzd(obj, j);
                    byte[] bArr6 = zzfo.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 17:
                    i3 = i5 * 53;
                    Object zzf2 = zzho.zzf(obj, j);
                    if (zzf2 != null) {
                        i8 = zzf2.hashCode();
                    }
                    i5 = i3 + i8;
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
                    i2 = i5 * 53;
                    floatToIntBits = zzho.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i5 * 53;
                    floatToIntBits = zzho.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case AD_REWARD_USER_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzfo.zza(zzN(obj, j));
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = ((String) zzho.zzf(obj, j)).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzho.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzho.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case 62:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case 64:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case 65:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzo(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzfo.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (!zzM(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzho.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
            }
            i4 += 3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzc(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.play_billing.zzdw r38) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzgo.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.zzdw):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final Object zze() {
        return ((zzfi) this.zzg).zzo();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzfi) {
                zzfi zzfiVar = (zzfi) obj;
                zzfiVar.zzx(Integer.MAX_VALUE);
                zzfiVar.zza = 0;
                zzfiVar.zzv();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzs = zzs(i);
                int i2 = 1048575 & zzs;
                int zzr = zzr(zzs);
                long j = i2;
                if (zzr != 9) {
                    if (zzr != 60 && zzr != 68) {
                        switch (zzr) {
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
                                ((zzfn) zzho.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzgf) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzv(i).zzf(zzb.getObject(obj, j));
                    }
                }
                if (zzI(obj, i)) {
                    zzv(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzgx.zzp(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzgx.zzo(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int zzs = zzs(i);
            int i2 = 1048575 & zzs;
            int zzr = zzr(zzs);
            int i3 = iArr[i];
            long j = i2;
            switch (zzr) {
                case 0:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzo(obj, j, zzho.zza(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 1:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzp(obj, j, zzho.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 2:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzr(obj, j, zzho.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 3:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzr(obj, j, zzho.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 4:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 5:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzr(obj, j, zzho.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 6:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 7:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzm(obj, j, zzho.zzw(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 8:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzs(obj, j, zzho.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzs(obj, j, zzho.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 11:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 12:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 13:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 14:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzr(obj, j, zzho.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 15:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzq(obj, j, zzho.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 16:
                    if (!zzI(obj2, i)) {
                        break;
                    } else {
                        zzho.zzr(obj, j, zzho.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    }
                case 17:
                    zzB(obj, obj2, i);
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
                    zzfn zzfnVar = (zzfn) zzho.zzf(obj, j);
                    zzfn zzfnVar2 = (zzfn) zzho.zzf(obj2, j);
                    int size = zzfnVar.size();
                    int size2 = zzfnVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzfnVar.zzc()) {
                            zzfnVar = zzfnVar.zzd(size2 + size);
                        }
                        zzfnVar.addAll(zzfnVar2);
                    }
                    if (size > 0) {
                        zzfnVar2 = zzfnVar;
                    }
                    zzho.zzs(obj, j, zzfnVar2);
                    break;
                case 50:
                    int i4 = zzgx.zza;
                    zzho.zzs(obj, j, zzgg.zza(zzho.zzf(obj, j), zzho.zzf(obj2, j)));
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
                        zzho.zzs(obj, j, zzho.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    zzC(obj, obj2, i);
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
                        zzho.zzs(obj, j, zzho.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    zzC(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzdw zzdwVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzdwVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.play_billing.zzgv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(java.lang.Object r19, com.google.android.gms.internal.play_billing.zzhu r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzgo.zzi(java.lang.Object, com.google.android.gms.internal.play_billing.zzhu):void");
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzs = zzs(i);
            long j = zzs & 1048575;
            switch (zzr(zzs)) {
                case 0:
                    if (zzH(obj, obj2, i) && Double.doubleToLongBits(zzho.zza(obj, j)) == Double.doubleToLongBits(zzho.zza(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzH(obj, obj2, i) && Float.floatToIntBits(zzho.zzb(obj, j)) == Float.floatToIntBits(zzho.zzb(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzH(obj, obj2, i) && zzho.zzd(obj, j) == zzho.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzH(obj, obj2, i) && zzho.zzd(obj, j) == zzho.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzH(obj, obj2, i) && zzho.zzd(obj, j) == zzho.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzH(obj, obj2, i) && zzho.zzw(obj, j) == zzho.zzw(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzH(obj, obj2, i) && zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzH(obj, obj2, i) && zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzH(obj, obj2, i) && zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzH(obj, obj2, i) && zzho.zzd(obj, j) == zzho.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzH(obj, obj2, i) && zzho.zzc(obj, j) == zzho.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzH(obj, obj2, i) && zzho.zzd(obj, j) == zzho.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzH(obj, obj2, i) && zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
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
                    zzE = zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j));
                    break;
                case 50:
                    zzE = zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j));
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
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    long zzp = zzp(i) & 1048575;
                    if (zzho.zzc(obj, zzp) == zzho.zzc(obj2, zzp) && zzgx.zzE(zzho.zzf(obj, j), zzho.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzE) {
                return false;
            }
        }
        if (!((zzfi) obj).zzc.equals(((zzfi) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzff) obj).zzb.equals(((zzff) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int zzs = zzs(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & zzs) != 0 && !zzJ(obj, i2, i, i3, i11)) {
                return false;
            }
            int zzr = zzr(zzs);
            if (zzr != 9 && zzr != 17) {
                if (zzr != 27) {
                    if (zzr == 60 || zzr == 68) {
                        if (zzM(obj, i8, i2) && !zzK(obj, zzs, zzv(i2))) {
                            return false;
                        }
                    } else if (zzr != 49) {
                        if (zzr == 50 && !((zzgf) zzho.zzf(obj, zzs & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzho.zzf(obj, zzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgv zzv = zzv(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzv.zzk(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (zzJ(obj, i2, i, i3, i11) && !zzK(obj, zzs, zzv(i2))) {
                return false;
            }
            i5++;
            i6 = i;
            i4 = i3;
        }
        return !this.zzh || ((zzff) obj).zzb.zzi();
    }
}
