package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzanb {
    private static final zzgwo zza = zzgwo.zza(zzgvn.zzd(':'));
    private static final zzgwo zzb = zzgwo.zza(zzgvn.zzd('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    public final void zza() {
        this.zzc.clear();
        this.zzd = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int zzb(zzagp zzagpVar, zzaho zzahoVar, List list) throws IOException {
        int i;
        char c;
        char c2;
        int i2 = this.zzd;
        if (i2 == 0) {
            long zzo = zzagpVar.zzo();
            zzahoVar.zza = (zzo == -1 || zzo < 8) ? 0L : zzo - 8;
            this.zzd = 1;
            return 1;
        }
        int i3 = 2;
        if (i2 != 1) {
            short s = 2817;
            short s2 = 2816;
            short s3 = 2192;
            if (i2 != 2) {
                long zzn = zzagpVar.zzn();
                int zzo2 = (int) ((zzagpVar.zzo() - zzagpVar.zzn()) - this.zze);
                zzey zzeyVar = new zzey(zzo2);
                zzagpVar.zzc(zzeyVar.zzi(), 0, zzo2);
                int i4 = 0;
                while (true) {
                    List list2 = this.zzc;
                    if (i4 >= list2.size()) {
                        zzahoVar.zza = 0L;
                        return 1;
                    }
                    zzana zzanaVar = (zzana) list2.get(i4);
                    zzeyVar.zzh((int) (zzanaVar.zza - zzn));
                    zzeyVar.zzk(4);
                    int zzC = zzeyVar.zzC();
                    Charset charset = StandardCharsets.UTF_8;
                    String zzK = zzeyVar.zzK(zzC, charset);
                    switch (zzK.hashCode()) {
                        case -1711564334:
                            if (zzK.equals("SlowMotion_Data")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1332107749:
                            if (zzK.equals("Super_SlowMotion_Edit_Data")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1251387154:
                            if (zzK.equals("Super_SlowMotion_Data")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -830665521:
                            if (zzK.equals("Super_SlowMotion_Deflickering_On")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1760745220:
                            if (zzK.equals("Super_SlowMotion_BGM")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c == 0) {
                        c2 = 2192;
                    } else if (c == 1) {
                        c2 = 2816;
                    } else if (c == 2) {
                        c2 = 2817;
                    } else if (c == 3) {
                        c2 = 2819;
                    } else {
                        if (c != 4) {
                            throw zzat.zzb("Invalid SEF name", null);
                        }
                        c2 = 2820;
                    }
                    int i5 = zzanaVar.zzb - (zzC + 8);
                    if (c2 == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List zzg = zzb.zzg(zzeyVar.zzK(i5, charset));
                        for (int i6 = 0; i6 < zzg.size(); i6++) {
                            List zzg2 = zza.zzg((CharSequence) zzg.get(i6));
                            if (zzg2.size() != 3) {
                                throw zzat.zzb(null, null);
                            }
                            try {
                                arrayList.add(new zzakn(Long.parseLong((String) zzg2.get(0)), Long.parseLong((String) zzg2.get(1)), 1 << (Integer.parseInt((String) zzg2.get(2)) - 1)));
                            } catch (NumberFormatException e) {
                                throw zzat.zzb(null, e);
                            }
                        }
                        list.add(new zzako(arrayList));
                    } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != 2820) {
                        throw new IllegalStateException();
                    }
                    i4++;
                }
            } else {
                long zzo3 = zzagpVar.zzo();
                int i7 = this.zze - 20;
                zzey zzeyVar2 = new zzey(i7);
                zzagpVar.zzc(zzeyVar2.zzi(), 0, i7);
                int i8 = 0;
                while (i8 < i7 / 12) {
                    zzeyVar2.zzk(i3);
                    short zzw = zzeyVar2.zzw();
                    if (zzw == s3 || zzw == s2 || zzw == s || zzw == 2819 || zzw == 2820) {
                        i = i7;
                        this.zzc.add(new zzana(zzw, (zzo3 - this.zze) - zzeyVar2.zzC(), zzeyVar2.zzC()));
                    } else {
                        zzeyVar2.zzk(8);
                        i = i7;
                    }
                    i8++;
                    i7 = i;
                    i3 = 2;
                    s = 2817;
                    s2 = 2816;
                    s3 = 2192;
                }
                List list3 = this.zzc;
                if (list3.isEmpty()) {
                    zzahoVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzahoVar.zza = ((zzana) list3.get(0)).zza;
                }
            }
        } else {
            zzey zzeyVar3 = new zzey(8);
            zzagpVar.zzc(zzeyVar3.zzi(), 0, 8);
            this.zze = zzeyVar3.zzC() + 8;
            if (zzeyVar3.zzB() != 1397048916) {
                zzahoVar.zza = 0L;
            } else {
                zzahoVar.zza = zzagpVar.zzn() - (this.zze - 12);
                this.zzd = 2;
            }
        }
        return 1;
    }
}
