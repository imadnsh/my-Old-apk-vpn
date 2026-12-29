package com.google.android.gms.internal.consent_sdk;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.MA2;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzrt<T> implements zzsa<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzsw.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzrq zze;
    private final boolean zzf;
    private final int[] zzg;
    private final int zzh;
    private final zzsp zzi;
    private final zzqb zzj;

    private zzrt(int[] iArr, Object[] objArr, int i, int i2, zzrq zzrqVar, boolean z, int[] iArr2, int i3, int i4, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        boolean z2 = false;
        if (zzqbVar != null && (zzrqVar instanceof zzqk)) {
            z2 = true;
        }
        this.zzf = z2;
        this.zzg = iArr2;
        this.zzh = i3;
        this.zzi = zzspVar;
        this.zzj = zzqbVar;
        this.zze = zzrqVar;
    }

    private static boolean zzA(Object obj, int i, zzsa zzsaVar) {
        return zzsaVar.zzh(zzsw.zzf(obj, i & 1048575));
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzqm) {
            return ((zzqm) obj).zzD();
        }
        return true;
    }

    private final boolean zzC(Object obj, int i, int i2) {
        return zzsw.zzc(obj, (long) (zzm(i2) & 1048575)) == i;
    }

    private static boolean zzD(Object obj, long j) {
        return ((Boolean) zzsw.zzf(obj, j)).booleanValue();
    }

    private static final void zzE(int i, Object obj, zztb zztbVar) throws IOException {
        if (obj instanceof String) {
            zztbVar.zzF(i, (String) obj);
        } else {
            zztbVar.zzd(i, (zzpm) obj);
        }
    }

    public static zzrt zzi(Class cls, zzrn zzrnVar, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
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
        zzrz zzrzVar;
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
        Field zzs;
        char charAt10;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Field zzs2;
        Field zzs3;
        int i34;
        char charAt11;
        int i35;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        if (!(zzrnVar instanceof zzrz)) {
            throw null;
        }
        zzrz zzrzVar2 = (zzrz) zzrnVar;
        String zzd = zzrzVar2.zzd();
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
        Object[] zze = zzrzVar2.zze();
        Class<?> cls2 = zzrzVar2.zza().getClass();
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
                    zzrzVar = zzrzVar2;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i80 |= (charAt12 & 8191) << i82;
                    i82 += 13;
                    i81 = i36;
                    zzrzVar2 = zzrzVar;
                }
                charAt24 = i80 | (charAt12 << i82);
                i17 = i36;
            } else {
                zzrzVar = zzrzVar2;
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
                        if (zzrzVar.zzc() == 1 || i85 != 0) {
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
                    zzs2 = (Field) obj;
                } else {
                    zzs2 = zzs(cls2, (String) obj);
                    zze[i93] = zzs2;
                }
                Object[] objArr3 = objArr2;
                int i95 = i6;
                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzs2);
                int i96 = i93 + 1;
                Object obj2 = zze[i96];
                if (obj2 instanceof Field) {
                    zzs3 = (Field) obj2;
                } else {
                    zzs3 = zzs(cls2, (String) obj2);
                    zze[i96] = zzs3;
                }
                int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzs3);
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
                Field zzs4 = zzs(cls2, (String) zze[i6]);
                i18 = charAt23;
                if (i83 == 9 || i83 == 17) {
                    i19 = i7;
                    objArr[MA2.m4673v(i73, 3, 1)] = zzs4.getType();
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
                            if (zzrzVar.zzc() == 1 || i85 != 0) {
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
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzs4);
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
                                zzs = (Field) obj3;
                            } else {
                                zzs = zzs(cls2, (String) obj3);
                                zze[i105] = zzs;
                            }
                            i22 = i97;
                            i24 = charAt26 % 32;
                            i21 = (int) unsafe.objectFieldOffset(zzs);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzs4);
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
            zzrzVar2 = zzrzVar;
            i7 = i19;
            objArr2 = objArr;
        }
        return new zzrt(iArr3, objArr2, i2, i4, zzrzVar2.zza(), false, iArr, i5, i69, zzrvVar, zzrcVar, zzspVar, zzqbVar, zzrlVar);
    }

    private static double zzj(Object obj, long j) {
        return ((Double) zzsw.zzf(obj, j)).doubleValue();
    }

    private static float zzk(Object obj, long j) {
        return ((Float) zzsw.zzf(obj, j)).floatValue();
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzsw.zzf(obj, j)).intValue();
    }

    private final int zzm(int i) {
        return this.zzc[i + 2];
    }

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzsw.zzf(obj, j)).longValue();
    }

    private final zzsa zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzsa zzsaVar = (zzsa) objArr[i3];
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzb2 = zzrx.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzs(Class cls, String str) {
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

    private final void zzt(Object obj, Object obj2, int i) {
        if (zzy(obj2, i)) {
            int zzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC8432xM.m35717c(this.zzc[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzsa zzq = zzq(i);
            if (!zzy(obj, i)) {
                if (zzB(object)) {
                    Object zzc = zzq.zzc();
                    zzq.zze(zzc, object);
                    unsafe.putObject(obj, j, zzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzv(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object zzc2 = zzq.zzc();
                zzq.zze(zzc2, object2);
                unsafe.putObject(obj, j, zzc2);
                object2 = zzc2;
            }
            zzq.zze(object2, object);
        }
    }

    private final void zzu(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzC(obj2, i2, i)) {
            int zzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AbstractC8432xM.m35717c(iArr[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzsa zzq = zzq(i);
            if (!zzC(obj, i2, i)) {
                if (zzB(object)) {
                    Object zzc = zzq.zzc();
                    zzq.zze(zzc, object);
                    unsafe.putObject(obj, j, zzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzw(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object zzc2 = zzq.zzc();
                zzq.zze(zzc2, object2);
                unsafe.putObject(obj, j, zzc2);
                object2 = zzc2;
            }
            zzq.zze(object2, object);
        }
    }

    private final void zzv(Object obj, int i) {
        int zzm = zzm(i);
        long j = 1048575 & zzm;
        if (j == 1048575) {
            return;
        }
        zzsw.zzq(obj, j, (1 << (zzm >>> 20)) | zzsw.zzc(obj, j));
    }

    private final void zzw(Object obj, int i, int i2) {
        zzsw.zzq(obj, zzm(i2) & 1048575, i);
    }

    private final boolean zzx(Object obj, Object obj2, int i) {
        return zzy(obj, i) == zzy(obj2, i);
    }

    private final boolean zzy(Object obj, int i) {
        int zzm = zzm(i);
        long j = zzm & 1048575;
        if (j != 1048575) {
            return (zzsw.zzc(obj, j) & (1 << (zzm >>> 20))) != 0;
        }
        int zzo = zzo(i);
        long j2 = zzo & 1048575;
        switch (zzn(zzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzsw.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzsw.zzb(obj, j2)) != 0;
            case 2:
                return zzsw.zzd(obj, j2) != 0;
            case 3:
                return zzsw.zzd(obj, j2) != 0;
            case 4:
                return zzsw.zzc(obj, j2) != 0;
            case 5:
                return zzsw.zzd(obj, j2) != 0;
            case 6:
                return zzsw.zzc(obj, j2) != 0;
            case 7:
                return zzsw.zzw(obj, j2);
            case 8:
                Object zzf = zzsw.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzpm) {
                    return !zzpm.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzsw.zzf(obj, j2) != null;
            case 10:
                return !zzpm.zzb.equals(zzsw.zzf(obj, j2));
            case 11:
                return zzsw.zzc(obj, j2) != 0;
            case 12:
                return zzsw.zzc(obj, j2) != 0;
            case 13:
                return zzsw.zzc(obj, j2) != 0;
            case 14:
                return zzsw.zzd(obj, j2) != 0;
            case 15:
                return zzsw.zzc(obj, j2) != 0;
            case 16:
                return zzsw.zzd(obj, j2) != 0;
            case 17:
                return zzsw.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzz(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzy(obj, i) : (i3 & i4) != 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int zza(Object obj) {
        int i;
        int zzC;
        int zzD;
        int zzC2;
        int zzd;
        int zzC3;
        int zzi;
        int zzC4;
        int size;
        int zzm;
        int zzC5;
        int zzC6;
        int zzC7;
        int zzf;
        int zzC8;
        int zzC9;
        int i2;
        int zzC10;
        int zzD2;
        zzrt<T> zzrtVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = zzrtVar.zzc;
            if (i4 >= iArr.length) {
                int zza2 = ((zzqm) obj).zzc.zza() + i6;
                if (!zzrtVar.zzf) {
                    return zza2;
                }
                zzsi zzsiVar = ((zzqk) obj).zzb.zza;
                int zzc = zzsiVar.zzc();
                int i8 = 0;
                for (int i9 = 0; i9 < zzc; i9++) {
                    Map.Entry zzg = zzsiVar.zzg(i9);
                    i8 += zzqf.zzc((zzqe) ((zzse) zzg).zza(), zzg.getValue());
                }
                for (Map.Entry entry : zzsiVar.zzd()) {
                    i8 += zzqf.zzc((zzqe) entry.getKey(), entry.getValue());
                }
                return zza2 + i8;
            }
            int zzo = zzrtVar.zzo(i4);
            int zzn = zzn(zzo);
            int i10 = iArr[i4];
            int i11 = iArr[i4 + 2];
            int i12 = i11 & i3;
            if (zzn <= 17) {
                if (i12 != i7) {
                    i5 = i12 == i3 ? 0 : unsafe.getInt(obj2, i12);
                    i7 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = zzo & i3;
            if (zzn >= zzqg.zzJ.zza()) {
                zzqg.zzW.zza();
            }
            long j = i13;
            switch (zzn) {
                case 0:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                    }
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        zzC = zzpv.zzC(i10 << 3);
                        zzD = zzpv.zzD(j2);
                        i6 += zzD + zzC;
                    }
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        zzC = zzpv.zzC(i10 << 3);
                        zzD = zzpv.zzD(j3);
                        i6 += zzD + zzC;
                    }
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        zzC = zzpv.zzC(i10 << 3);
                        zzD = zzpv.zzD(j4);
                        i6 += zzD + zzC;
                    }
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                    }
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                    }
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 1, i6);
                    }
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzpm) {
                            zzC2 = zzpv.zzC(i14);
                            zzd = ((zzpm) object).zzd();
                            zzC3 = zzpv.zzC(zzd);
                            i6 += zzC3 + zzd + zzC2;
                        } else {
                            zzC = zzpv.zzC(i14);
                            zzD = zzpv.zzB((String) object);
                            i6 += zzD + zzC;
                        }
                    }
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        zzi = zzsc.zzi(i10, unsafe.getObject(obj2, j), zzrtVar.zzq(i4));
                        i6 += zzi;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        zzpm zzpmVar = (zzpm) unsafe.getObject(obj2, j);
                        zzC2 = zzpv.zzC(i10 << 3);
                        zzd = zzpmVar.zzd();
                        zzC3 = zzpv.zzC(zzd);
                        i6 += zzC3 + zzd + zzC2;
                    }
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(unsafe.getInt(obj2, j), zzpv.zzC(i10 << 3), i6);
                    }
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        zzC = zzpv.zzC(i10 << 3);
                        zzD = zzpv.zzD(j5);
                        i6 += zzD + zzC;
                    }
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                    }
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                    }
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        int i15 = unsafe.getInt(obj2, j);
                        i6 = MA2.m4674w((i15 >> 31) ^ (i15 + i15), zzpv.zzC(i10 << 3), i6);
                    }
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        zzC = zzpv.zzC(i10 << 3);
                        zzD = zzpv.zzD((j6 >> 63) ^ (j6 + j6));
                        i6 += zzD + zzC;
                    }
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.zzz(obj2, i4, i7, i5, i)) {
                        zzi = zzsc.zza(i10, (zzrq) unsafe.getObject(obj2, j), zzrtVar.zzq(i4));
                        i6 += zzi;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzi = zzsc.zze(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 19:
                    zzi = zzsc.zzc(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i16 = zzsc.zza;
                    if (list.size() != 0) {
                        zzC4 = (zzpv.zzC(i10 << 3) * list.size()) + zzsc.zzh(list);
                        i6 += zzC4;
                        break;
                    }
                    zzC4 = 0;
                    i6 += zzC4;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzsc.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzm = zzsc.zzm(list2);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i18 = zzsc.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzm = zzsc.zzg(list3);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 23:
                    zzi = zzsc.zze(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 24:
                    zzi = zzsc.zzc(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i19 = zzsc.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        zzC4 = (zzpv.zzC(i10 << 3) + 1) * size2;
                        i6 += zzC4;
                        break;
                    }
                    zzC4 = 0;
                    i6 += zzC4;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i20 = zzsc.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        zzC6 = zzpv.zzC(i10 << 3) * size3;
                        if (list5 instanceof zzrb) {
                            zzrb zzrbVar = (zzrb) list5;
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object zza3 = zzrbVar.zza();
                                if (zza3 instanceof zzpm) {
                                    int zzd2 = ((zzpm) zza3).zzd();
                                    zzC6 = MA2.m4674w(zzd2, zzd2, zzC6);
                                } else {
                                    zzC6 = zzpv.zzB((String) zza3) + zzC6;
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object obj3 = list5.get(i22);
                                if (obj3 instanceof zzpm) {
                                    int zzd3 = ((zzpm) obj3).zzd();
                                    zzC6 = MA2.m4674w(zzd3, zzd3, zzC6);
                                } else {
                                    zzC6 = zzpv.zzB((String) obj3) + zzC6;
                                }
                            }
                        }
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzsa zzq = zzrtVar.zzq(i4);
                    int i23 = zzsc.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        zzC7 = 0;
                    } else {
                        zzC7 = zzpv.zzC(i10 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj4 = list6.get(i24);
                            if (obj4 instanceof zzra) {
                                int zza4 = ((zzra) obj4).zza();
                                zzC7 = MA2.m4674w(zza4, zza4, zzC7);
                            } else {
                                int zzj = ((zzpa) obj4).zzj(zzq);
                                zzC7 = MA2.m4674w(zzj, zzj, zzC7);
                            }
                        }
                    }
                    i6 += zzC7;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i25 = zzsc.zza;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        zzC6 = zzpv.zzC(i10 << 3) * size5;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int zzd4 = ((zzpm) list7.get(i26)).zzd();
                            zzC6 = MA2.m4674w(zzd4, zzd4, zzC6);
                        }
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzsc.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzm = zzsc.zzl(list8);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzsc.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzm = zzsc.zzb(list9);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 31:
                    zzi = zzsc.zzc(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 32:
                    zzi = zzsc.zze(i10, (List) unsafe.getObject(obj2, j), false);
                    i6 += zzi;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzsc.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzm = zzsc.zzj(list10);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzsc.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzm = zzsc.zzk(list11);
                        zzC5 = zzpv.zzC(i10 << 3);
                        zzC6 = (zzC5 * size) + zzm;
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case 35:
                    zzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzf = zzsc.zzh((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzf = zzsc.zzm((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzf = zzsc.zzg((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    zzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    zzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i31 = zzsc.zza;
                    zzf = list12.size();
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzf = zzsc.zzl((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    zzf = zzsc.zzb((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    zzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    zzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    zzf = zzsc.zzj((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    zzf = zzsc.zzk((List) unsafe.getObject(obj2, j));
                    if (zzf > 0) {
                        zzC8 = zzpv.zzC(i10 << 3);
                        zzC9 = zzpv.zzC(zzf);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzsa zzq2 = zzrtVar.zzq(i4);
                    int i32 = zzsc.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (int i33 = 0; i33 < size6; i33++) {
                            i2 += zzsc.zza(i10, (zzrq) list13.get(i33), zzq2);
                        }
                    }
                    i6 += i2;
                    break;
                case 50:
                    zzrk zzrkVar = (zzrk) unsafe.getObject(obj2, j);
                    zzrj zzrjVar = (zzrj) zzrtVar.zzr(i4);
                    if (!zzrkVar.isEmpty()) {
                        zzC6 = 0;
                        for (Map.Entry entry2 : zzrkVar.entrySet()) {
                            zzC6 += zzrjVar.zza(i10, entry2.getKey(), entry2.getValue());
                        }
                        i6 += zzC6;
                        break;
                    }
                    zzC6 = 0;
                    i6 += zzC6;
                case AD_REWARD_USER_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        long zzp = zzp(obj2, j);
                        zzC10 = zzpv.zzC(i10 << 3);
                        zzD2 = zzpv.zzD(zzp);
                        i6 += zzD2 + zzC10;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        long zzp2 = zzp(obj2, j);
                        zzC10 = zzpv.zzC(i10 << 3);
                        zzD2 = zzpv.zzD(zzp2);
                        i6 += zzD2 + zzC10;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        long zzl = zzl(obj2, j);
                        zzC10 = zzpv.zzC(i10 << 3);
                        zzD2 = zzpv.zzD(zzl);
                        i6 += zzD2 + zzC10;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 1, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        int i34 = i10 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzpm) {
                            zzf = zzpv.zzC(i34);
                            zzC8 = ((zzpm) object2).zzd();
                            zzC9 = zzpv.zzC(zzC8);
                            i6 += zzC9 + zzC8 + zzf;
                            break;
                        } else {
                            zzC10 = zzpv.zzC(i34);
                            zzD2 = zzpv.zzB((String) object2);
                            i6 += zzD2 + zzC10;
                            break;
                        }
                    } else {
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        zzi = zzsc.zzi(i10, unsafe.getObject(obj2, j), zzrtVar.zzq(i4));
                        i6 += zzi;
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        zzpm zzpmVar2 = (zzpm) unsafe.getObject(obj2, j);
                        zzf = zzpv.zzC(i10 << 3);
                        zzC8 = zzpmVar2.zzd();
                        zzC9 = zzpv.zzC(zzC8);
                        i6 += zzC9 + zzC8 + zzf;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(zzl(obj2, j), zzpv.zzC(i10 << 3), i6);
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        long zzl2 = zzl(obj2, j);
                        zzC10 = zzpv.zzC(i10 << 3);
                        zzD2 = zzpv.zzD(zzl2);
                        i6 += zzD2 + zzC10;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        i6 = MA2.m4674w(i10 << 3, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        int zzl3 = zzl(obj2, j);
                        i6 = MA2.m4674w((zzl3 >> 31) ^ (zzl3 + zzl3), zzpv.zzC(i10 << 3), i6);
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        long zzp3 = zzp(obj2, j);
                        zzC10 = zzpv.zzC(i10 << 3);
                        zzD2 = zzpv.zzD((zzp3 >> 63) ^ (zzp3 + zzp3));
                        i6 += zzD2 + zzC10;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (zzrtVar.zzC(obj2, i10, i4)) {
                        zzi = zzsc.zza(i10, (zzrq) unsafe.getObject(obj2, j), zzrtVar.zzq(i4));
                        i6 += zzi;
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

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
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
                int hashCode = ((zzqm) obj).zzc.hashCode() + (i5 * 53);
                return this.zzf ? (hashCode * 53) + ((zzqk) obj).zzb.zza.hashCode() : hashCode;
            }
            int zzo = zzo(i4);
            int i6 = 1048575 & zzo;
            int zzn = zzn(zzo);
            int i7 = iArr[i4];
            long j = i6;
            int i8 = 37;
            switch (zzn) {
                case 0:
                    i = i5 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzsw.zza(obj, j));
                    byte[] bArr = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 1:
                    i2 = i5 * 53;
                    floatToIntBits = Float.floatToIntBits(zzsw.zzb(obj, j));
                    i5 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i5 * 53;
                    doubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr2 = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 3:
                    i = i5 * 53;
                    doubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr3 = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 4:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 5:
                    i = i5 * 53;
                    doubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr4 = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 6:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 7:
                    i2 = i5 * 53;
                    floatToIntBits = zzqs.zza(zzsw.zzw(obj, j));
                    i5 = floatToIntBits + i2;
                    break;
                case 8:
                    i2 = i5 * 53;
                    floatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 9:
                    i3 = i5 * 53;
                    Object zzf = zzsw.zzf(obj, j);
                    if (zzf != null) {
                        i8 = zzf.hashCode();
                    }
                    i5 = i3 + i8;
                    break;
                case 10:
                    i2 = i5 * 53;
                    floatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 11:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 12:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 13:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 14:
                    i = i5 * 53;
                    doubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr5 = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 15:
                    i = i5 * 53;
                    zzc = zzsw.zzc(obj, j);
                    i5 = i + zzc;
                    break;
                case 16:
                    i = i5 * 53;
                    doubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr6 = zzqs.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i5 = i + zzc;
                    break;
                case 17:
                    i3 = i5 * 53;
                    Object zzf2 = zzsw.zzf(obj, j);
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
                    floatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i5 * 53;
                    floatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i5 = floatToIntBits + i2;
                    break;
                case AD_REWARD_USER_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzj(obj, j));
                        byte[] bArr7 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(zzk(obj, j));
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzp(obj, j);
                        byte[] bArr8 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzp(obj, j);
                        byte[] bArr9 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzp(obj, j);
                        byte[] bArr10 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzqs.zza(zzD(obj, j));
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
                case 62:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case 64:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case 65:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzp(obj, j);
                        byte[] bArr11 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        zzc = zzl(obj, j);
                        i5 = i + zzc;
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i = i5 * 53;
                        doubleToLongBits = zzp(obj, j);
                        byte[] bArr12 = zzqs.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + zzc;
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (!zzC(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        floatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i5 = floatToIntBits + i2;
                        break;
                    }
            }
            i4 += 3;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object zzc() {
        return ((zzqm) this.zze).zzr();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zzd(Object obj) {
        if (zzB(obj)) {
            if (obj instanceof zzqm) {
                zzqm zzqmVar = (zzqm) obj;
                zzqmVar.zzA(Integer.MAX_VALUE);
                zzqmVar.zza = 0;
                zzqmVar.zzy();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzo = zzo(i);
                int i2 = 1048575 & zzo;
                int zzn = zzn(zzo);
                long j = i2;
                if (zzn != 9) {
                    if (zzn != 60 && zzn != 68) {
                        switch (zzn) {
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
                                ((zzqr) zzsw.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzrk) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzC(obj, iArr[i], i)) {
                        zzq(i).zzd(zzb.getObject(obj, j));
                    }
                }
                if (zzy(obj, i)) {
                    zzq(i).zzd(zzb.getObject(obj, j));
                }
            }
            this.zzi.zza(obj);
            if (this.zzf) {
                this.zzj.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zze(Object obj, Object obj2) {
        if (!zzB(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzsc.zzp(this.zzi, obj, obj2);
                if (this.zzf) {
                    zzsc.zzo(this.zzj, obj, obj2);
                    return;
                }
                return;
            }
            int zzo = zzo(i);
            int i2 = 1048575 & zzo;
            int zzn = zzn(zzo);
            int i3 = iArr[i];
            long j = i2;
            switch (zzn) {
                case 0:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzo(obj, j, zzsw.zza(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 1:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzp(obj, j, zzsw.zzb(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 2:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 3:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 4:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 5:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 6:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 7:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzm(obj, j, zzsw.zzw(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 8:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 9:
                    zzt(obj, obj2, i);
                    break;
                case 10:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 11:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 12:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 13:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 14:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 15:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 16:
                    if (!zzy(obj2, i)) {
                        break;
                    } else {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                        break;
                    }
                case 17:
                    zzt(obj, obj2, i);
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
                    zzqr zzqrVar = (zzqr) zzsw.zzf(obj, j);
                    zzqr zzqrVar2 = (zzqr) zzsw.zzf(obj2, j);
                    int size = zzqrVar.size();
                    int size2 = zzqrVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzqrVar.zzc()) {
                            zzqrVar = zzqrVar.zzd(size2 + size);
                        }
                        zzqrVar.addAll(zzqrVar2);
                    }
                    if (size > 0) {
                        zzqrVar2 = zzqrVar;
                    }
                    zzsw.zzs(obj, j, zzqrVar2);
                    break;
                case 50:
                    int i4 = zzsc.zza;
                    zzrk zzrkVar = (zzrk) zzsw.zzf(obj, j);
                    zzrk zzrkVar2 = (zzrk) zzsw.zzf(obj2, j);
                    if (!zzrkVar2.isEmpty()) {
                        if (!zzrkVar.zze()) {
                            zzrkVar = zzrkVar.zzb();
                        }
                        zzrkVar.zzd(zzrkVar2);
                    }
                    zzsw.zzs(obj, j, zzrkVar);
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
                    if (!zzC(obj2, i3, i)) {
                        break;
                    } else {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i3, i);
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    zzu(obj, obj2, i);
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (!zzC(obj2, i3, i)) {
                        break;
                    } else {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i3, i);
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    zzu(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r19, com.google.android.gms.internal.consent_sdk.zztb r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.zzrt.zzf(java.lang.Object, com.google.android.gms.internal.consent_sdk.zztb):void");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean zzg(Object obj, Object obj2) {
        boolean zzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzo = zzo(i);
            long j = zzo & 1048575;
            switch (zzn(zzo)) {
                case 0:
                    if (zzx(obj, obj2, i) && Double.doubleToLongBits(zzsw.zza(obj, j)) == Double.doubleToLongBits(zzsw.zza(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzx(obj, obj2, i) && Float.floatToIntBits(zzsw.zzb(obj, j)) == Float.floatToIntBits(zzsw.zzb(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzx(obj, obj2, i) && zzsw.zzd(obj, j) == zzsw.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzx(obj, obj2, i) && zzsw.zzd(obj, j) == zzsw.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzx(obj, obj2, i) && zzsw.zzd(obj, j) == zzsw.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzx(obj, obj2, i) && zzsw.zzw(obj, j) == zzsw.zzw(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzx(obj, obj2, i) && zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzx(obj, obj2, i) && zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzx(obj, obj2, i) && zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzx(obj, obj2, i) && zzsw.zzd(obj, j) == zzsw.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzx(obj, obj2, i) && zzsw.zzc(obj, j) == zzsw.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzx(obj, obj2, i) && zzsw.zzd(obj, j) == zzsw.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzx(obj, obj2, i) && zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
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
                    zzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
                    break;
                case 50:
                    zzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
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
                    long zzm = zzm(i) & 1048575;
                    if (zzsw.zzc(obj, zzm) == zzsw.zzc(obj2, zzm) && zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzE) {
                return false;
            }
        }
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.zzf) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean zzh(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzh) {
            int[] iArr = this.zzg;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int zzo = zzo(i7);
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
            if ((268435456 & zzo) != 0 && !zzz(obj, i2, i, i3, i11)) {
                return false;
            }
            int zzn = zzn(zzo);
            if (zzn != 9 && zzn != 17) {
                if (zzn != 27) {
                    if (zzn == 60 || zzn == 68) {
                        if (zzC(obj, i8, i2) && !zzA(obj, zzo, zzq(i2))) {
                            return false;
                        }
                    } else if (zzn != 49) {
                        if (zzn != 50) {
                            continue;
                        } else {
                            zzrk zzrkVar = (zzrk) zzsw.zzf(obj, zzo & 1048575);
                            if (!zzrkVar.isEmpty() && ((zzrj) zzr(i2)).zzc().zzb.zzb() == zzta.MESSAGE) {
                                zzsa zzsaVar = null;
                                for (Object obj2 : zzrkVar.values()) {
                                    if (zzsaVar == null) {
                                        zzsaVar = zzrx.zza().zzb(obj2.getClass());
                                    }
                                    if (!zzsaVar.zzh(obj2)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                List list = (List) zzsw.zzf(obj, zzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzsa zzq = zzq(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzq.zzh(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (zzz(obj, i2, i, i3, i11) && !zzA(obj, zzo, zzq(i2))) {
                return false;
            }
            i5++;
            i6 = i;
            i4 = i3;
        }
        return !this.zzf || ((zzqk) obj).zzb.zzj();
    }
}
