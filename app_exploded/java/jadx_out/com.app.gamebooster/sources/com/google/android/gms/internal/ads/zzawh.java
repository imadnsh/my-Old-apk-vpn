package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class zzawh implements zzaxb {
    public static final /* synthetic */ zzawh zza;
    public static final /* synthetic */ zzawh zzb;
    public static final /* synthetic */ zzawh zzc;
    public static final /* synthetic */ zzawh zzd;
    public static final /* synthetic */ zzawh zze;
    public static final /* synthetic */ zzawh zzf;
    public static final /* synthetic */ zzawh zzg;
    public static final /* synthetic */ zzawh zzh;
    public static final /* synthetic */ zzawh zzi;
    public static final /* synthetic */ zzawh zzj;
    public static final /* synthetic */ zzawh zzk;
    public static final /* synthetic */ zzawh zzl;
    public static final /* synthetic */ zzawh zzm;
    public static final /* synthetic */ zzawh zzn;
    public static final /* synthetic */ zzawh zzo;
    public static final /* synthetic */ zzawh zzp;
    public static final /* synthetic */ zzawh zzq;
    public static final /* synthetic */ zzawh zzr;
    public static final /* synthetic */ zzawh zzs;
    public static final /* synthetic */ zzawh zzt;
    public static final /* synthetic */ zzawh zzu;
    private final /* synthetic */ int zzv;

    static {
        int i = (((((~574682290) & 203332142) | 828655825) + ((574682290 & 488280686) | 1367367889)) - 2039730118) ^ (1891066487 % 382926234);
        int i2 = (((((~138700754) & 1311190796) | 1098494210) + ((138700754 & 235277837) | 2126145)) - 1303500118) ^ (631340353 % 54449299);
        int i3 = (((((~429857344) & 761470753) | 244716435) + ((429857344 & 862030880) | 1585885407)) - (-1912977126)) ^ (1209597698 % 1200977805);
        int i4 = (((((~353056618) & 587352576) | 1209239528) + ((353056618 & 1728108930) | 1420269559)) - (-1847305937)) ^ (1896236448 % 1127167744);
        int i5 = (((((~899633766) & 123837830) | 368257288) + ((899633766 & 167810182) | 1023429240)) - 1335244442) ^ (2104001379 % 2013966848);
        int i6 = (((((~1451163042) & 1144033732) | 979119168) + ((1451163042 & 1142985108) | 17523737)) - 1635219142) ^ (1178835412 % 674426555);
        int i7 = (((((~2129768394) & 1627076842) | 1930240353) + ((2129768394 & 384997514) | 369722160)) - (-1995771891)) ^ (1450967523 % 42186306);
        zzu = new zzawh((((((~880944650) & 1717883648) | 10231720) + ((880944650 & 1718140932) | 277359766)) - 1470954277) ^ (2122533302 % 1588279465));
        zzt = new zzawh((((((~2105342203) & 63587109) | 1700430907) + ((2105342203 & 42025732) | 358031402)) - 2053339984) ^ (1059789835 % 1012707329));
        zzs = new zzawh((((((~217704412) & 144255288) | 1174857666) + ((217704412 & 1788447288) | 1667270208)) - (-1441824169)) ^ (1234644696 % 220282619));
        zzr = new zzawh(i7);
        zzq = new zzawh(i4);
        zzp = new zzawh(i5);
        zzawh zzawhVar = new zzawh(i6);
        int i8 = (((((~363159161) & 562794784) | 672605403) + ((363159161 & 25727904) | 2081572569)) - (-1616076716)) ^ (912078408 % 135177290);
        int i9 = (((((~1362243428) & 18451060) | 1179867339) + ((1362243428 & 558662325) | 550966467)) - 1623872455) ^ (1106211926 % 327305250);
        int i10 = (((((~1725362297) & 1360741300) | 1109702041) + ((1725362297 & 354116135) | 1147188355)) - (-1834394863)) ^ (1760481135 % 279527351);
        int i11 = (((((~167368542) & 67146177) | 1656237739) + ((167368542 & 1145098568) | 1113671327)) - (-1733089599)) ^ (1999038585 % 574620392);
        int i12 = (((((~1855103807) & 659964675) | 1290440236) + ((1855103807 & 588562691) | 482511980)) - 1987315200) ^ (988506952 % 614340012);
        int i13 = (((((~309667127) & 3230344) | 101519449) + ((309667127 & 607439488) | 793023522)) - 846909944) ^ (1953534826 % 1902736997);
        int i14 = (((((~682736626) & 1985796848) | 208315317) + ((682736626 & 1922324801) | 8464129)) - 2089727599) ^ (649022765 % 608034986);
        int i15 = (((((~2068224547) & 575179716) | 1587938398) + ((2068224547 & 1013484418) | 1605526586)) - (-1152499266)) ^ (1603386966 % 1010764797);
        int i16 = (((((~1281944976) & 1463473736) | 847256033) + ((1281944976 & 1698424328) | 948255187)) - (-1974214194)) ^ (1727952741 % 1091714937);
        zzo = zzawhVar;
        zzn = new zzawh(i3);
        zzm = new zzawh(i8);
        zzl = new zzawh(i9);
        zzk = new zzawh(i10);
        zzj = new zzawh(i2);
        zzi = new zzawh(i11);
        zzh = new zzawh(i12);
        zzg = new zzawh(i13);
        zzf = new zzawh(i);
        zze = new zzawh(i14);
        zzd = new zzawh(i15);
        zzc = new zzawh(i16);
        zzb = new zzawh(1);
        zza = new zzawh(0);
    }

    private /* synthetic */ zzawh(int i) {
        this.zzv = i;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzavt zzavtVar;
        long j = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        switch (this.zzv) {
                                            case 0:
                                                zzaxe zzaxeVar = (zzaxe) obj;
                                                zzaxa zzaxaVar = zzaxeVar.zzb;
                                                long zzm2 = zzaxaVar.zzc().zzm();
                                                if (zzaxaVar.zzc().zzm() != 0) {
                                                    zzaxeVar.zzd.zza(zzm2);
                                                }
                                                return Optional.empty();
                                            case 1:
                                                try {
                                                    zzaxa zzaxaVar2 = ((zzaxe) obj).zzb;
                                                    long zzm3 = zzaxaVar2.zzc().zzm();
                                                    zzaxj zzc2 = zzaxaVar2.zzc();
                                                    zzaxj zzc3 = zzaxaVar2.zzc();
                                                    List zzo2 = zzc3.zzo();
                                                    if (zzm3 < 0) {
                                                        zzm3 += zzo2.size() + 1;
                                                    }
                                                    if (zzm3 < 0 || zzm3 >= zzo2.size() + 1) {
                                                        throw new zzaxh();
                                                    }
                                                    zzo2.add((int) zzm3, zzc2);
                                                    zzaxaVar2.zzb(zzc3);
                                                    return Optional.empty();
                                                } catch (zzaxh unused) {
                                                    zzavtVar = zzavt.zzI;
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                zzaxe zzaxeVar2 = (zzaxe) obj;
                                                zzaxa zzaxaVar3 = zzaxeVar2.zzb;
                                                long zzm4 = zzaxaVar3.zzc().zzm();
                                                if (zzaxaVar3.zzc().zzm() == 0) {
                                                    zzaxeVar2.zzd.zza(zzm4);
                                                }
                                                return Optional.empty();
                                            case 3:
                                                ((zzaxe) obj).zzb.zzb(zzaxj.zzb(r0.zzc().zzo().size()));
                                                return Optional.empty();
                                            case 4:
                                                ((zzaxe) obj).zzb.zzb(zzaxj.zzb(r0.zzc().zzn().zza.length));
                                                return Optional.empty();
                                            case 5:
                                                zzaxa zzaxaVar4 = ((zzaxe) obj).zzb;
                                                zzaxaVar4.zzb(zzaxj.zzc(Math.log(zzaxaVar4.zzc().zzq())));
                                                return Optional.empty();
                                            case 6:
                                                zzaxa zzaxaVar5 = ((zzaxe) obj).zzb;
                                                long zzm5 = zzaxaVar5.zzc().zzm();
                                                long zzm6 = zzaxaVar5.zzc().zzm();
                                                if (zzm5 == 0 || zzm6 == 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar5.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 7:
                                                zzaxa zzaxaVar6 = ((zzaxe) obj).zzb;
                                                if (zzaxaVar6.zzc().zzm() != 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar6.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 8:
                                                zzaxa zzaxaVar7 = ((zzaxe) obj).zzb;
                                                long zzm7 = zzaxaVar7.zzc().zzm();
                                                long zzm8 = zzaxaVar7.zzc().zzm();
                                                if (zzm7 == 0 && zzm8 == 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar7.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 9:
                                                zzaxe zzaxeVar3 = (zzaxe) obj;
                                                zzaxa zzaxaVar8 = zzaxeVar3.zzb;
                                                try {
                                                    int compare = new zzaxf(false).compare(zzaxaVar8.zzc(), zzaxaVar8.zzc());
                                                    zzaxa zzaxaVar9 = zzaxeVar3.zzb;
                                                    if (compare >= 0) {
                                                        j = 0;
                                                    }
                                                    zzaxaVar9.zzb(zzaxj.zzb(j));
                                                    return Optional.empty();
                                                } catch (IllegalArgumentException unused2) {
                                                    return Optional.of(zzavt.zzd);
                                                }
                                            case 10:
                                                int[] iArr = {1944216249, 348137722, 926438168, 13122018, 1882968836, -1273372307, 246144337, 1723705710, 1677157265};
                                                int i = iArr[0];
                                                int i2 = iArr[1];
                                                int i3 = iArr[2];
                                                int i4 = iArr[3];
                                                int i5 = iArr[4];
                                                int i6 = iArr[5];
                                                int i7 = iArr[6];
                                                int i8 = iArr[7];
                                                int m4671t = MA2.m4671t((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
                                                int i9 = i8 % 1677157265;
                                                zzaxe zzaxeVar4 = (zzaxe) obj;
                                                try {
                                                    zzaxa zzaxaVar10 = zzaxeVar4.zzb;
                                                    long zzm9 = zzaxaVar10.zzc().zzm();
                                                    zzavz zzavzVar = zzaxeVar4.zza;
                                                    zzaxa zzaxaVar11 = new zzaxa(i9 ^ m4671t);
                                                    for (int i10 = 0; i10 < zzaxaVar10.zzb; i10++) {
                                                        try {
                                                            zzaxaVar11.zzb(zzaxj.zzj((zzaxj) zzaxaVar10.zza.get(i10)));
                                                        } catch (zzawz e) {
                                                            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                                                        }
                                                    }
                                                    zzaws zzawsVar = zzaxeVar4.zzd;
                                                    new zzaxe(zzavzVar, zzaxaVar11, new zzaws(zzawsVar.zzb, zzawsVar.zza, zzawsVar.zzc.zzc(), zzawsVar.zzd)).zzd.zza(zzm9);
                                                    zzaxaVar10.zzb(zzaxj.zza(new zzawj()));
                                                    return Optional.empty();
                                                } catch (zzawq | zzawr unused3) {
                                                    zzavtVar = zzavt.zzt;
                                                    break;
                                                }
                                            case 11:
                                                try {
                                                    zzaxa zzaxaVar12 = ((zzaxe) obj).zzb;
                                                    zzaxaVar12.zzb(zzaxj.zza(zzaxaVar12.zzc().zzi((Class) zzaxaVar12.zzc().zzl())));
                                                    return Optional.empty();
                                                } catch (zzaxg unused4) {
                                                    zzavtVar = zzavt.zzp;
                                                    break;
                                                }
                                            case 12:
                                                zzaxa zzaxaVar13 = ((zzaxe) obj).zzb;
                                                long zzm10 = zzaxaVar13.zzc().zzm();
                                                long zzm11 = zzaxaVar13.zzc().zzm();
                                                if (zzm10 == 0) {
                                                    return Optional.of(zzavt.zzF);
                                                }
                                                zzaxaVar13.zzb(zzaxj.zzb(zzm11 % zzm10));
                                                return Optional.empty();
                                            case 13:
                                                zzaxa zzaxaVar14 = ((zzaxe) obj).zzb;
                                                zzaxaVar14.zzb(zzaxj.zzc(zzaxaVar14.zzc().zzq() * zzaxaVar14.zzc().zzq()));
                                                return Optional.empty();
                                            case 14:
                                                zzaxa zzaxaVar15 = ((zzaxe) obj).zzb;
                                                zzaxaVar15.zzb(zzaxj.zzb(zzaxaVar15.zzc().zzm() * zzaxaVar15.zzc().zzm()));
                                                return Optional.empty();
                                            case 15:
                                                zzaxa zzaxaVar16 = ((zzaxe) obj).zzb;
                                                long zzm12 = zzaxaVar16.zzc().zzm();
                                                ArrayList arrayList = new ArrayList();
                                                for (long j2 = 0; j2 < zzm12; j2++) {
                                                    arrayList.add(zzaxaVar16.zzc());
                                                }
                                                Collections.reverse(arrayList);
                                                zzaxaVar16.zzb(zzaxj.zze(arrayList));
                                                return Optional.empty();
                                            case 16:
                                                zzaxa zzaxaVar17 = ((zzaxe) obj).zzb;
                                                zzaxaVar17.zzb(zzaxj.zzc(Math.pow(zzaxaVar17.zzc().zzq(), zzaxaVar17.zzc().zzq())));
                                                return Optional.empty();
                                            case 17:
                                                ((zzaxe) obj).zzb.zzb(zzaxj.zza(null));
                                                return Optional.empty();
                                            case 18:
                                                zzaxe zzaxeVar5 = (zzaxe) obj;
                                                ByteBuffer wrap = ByteBuffer.wrap(zzaxeVar5.zzd.zzf((((((~1201162069L) & 403189074) | 1043752718) + ((1201162069 & 95979632) | 900760100)) - 1766798336) ^ (507611410 % 329370448)).zza());
                                                wrap.order(ByteOrder.LITTLE_ENDIAN);
                                                zzaxeVar5.zzb.zzb(zzaxj.zzc(Double.longBitsToDouble(wrap.getLong())));
                                                return Optional.empty();
                                            case 19:
                                                zzaxe zzaxeVar6 = (zzaxe) obj;
                                                zzaxeVar6.zzb.zzb(zzaxj.zzb(zzaxeVar6.zzd.zze()));
                                                return Optional.empty();
                                            default:
                                                long j3 = ((((~346030096L) & 203234088) | 575197286) + ((346030096 & 2352425736L) | 2745332883L)) - 1505840317;
                                                long j4 = 1246101662 % 372004513;
                                                long j5 = ((((~1810821955L) & 1747262537) | 563863662) + ((1810821955 & 1295301633) | 94020008)) - 1690999106;
                                                long j6 = 1675644664 % 749217043;
                                                zzaxe zzaxeVar7 = (zzaxe) obj;
                                                zzaws zzawsVar2 = zzaxeVar7.zzd;
                                                long zze2 = zzawsVar2.zze();
                                                if (zze2 >= 0 && zze2 <= (j3 ^ j4)) {
                                                    if (((j5 ^ j6) & zze2) != 0) {
                                                        return Optional.of(zzavt.zze);
                                                    }
                                                    zzaxeVar7.zzb.zzb(zzaxj.zzd(zzawsVar2.zzf(zze2)));
                                                    return Optional.empty();
                                                }
                                                return Optional.of(zzavt.zzz);
                                        }
                                    } catch (zzawz unused5) {
                                        zzavtVar = zzavt.zza;
                                    }
                                } catch (zzawr unused6) {
                                    zzavtVar = zzavt.zzz;
                                }
                            } catch (zzaxg unused7) {
                                zzavtVar = zzavt.zzy;
                            }
                        } catch (zzawq e2) {
                            e = e2;
                            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                        }
                    } catch (zzawz e3) {
                        e = e3;
                        throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                    }
                } catch (zzawq | zzawr unused8) {
                    zzavtVar = zzavt.zzi;
                }
            } catch (zzawp unused9) {
                zzavtVar = zzavt.zzD;
            }
        } catch (zzawy unused10) {
            zzavtVar = zzavt.zzx;
        }
        return Optional.of(zzavtVar);
    }
}
