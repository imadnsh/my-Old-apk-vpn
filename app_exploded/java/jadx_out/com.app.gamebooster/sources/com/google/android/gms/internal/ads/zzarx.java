package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarx implements zzarp {
    final /* synthetic */ zzarz zza;
    private final zzet zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzarx(zzarz zzarzVar, int i) {
        Objects.requireNonNull(zzarzVar);
        this.zza = zzarzVar;
        this.zzb = new zzet(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i;
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        zzarz zzarzVar;
        int i;
        zzet zzetVar;
        int i2;
        int i3;
        if (zzeyVar.zzs() != 2) {
            return;
        }
        zzarz zzarzVar2 = this.zza;
        zzfn zzfnVar = (zzfn) zzarzVar2.zzh().get(0);
        if ((zzeyVar.zzs() & 128) != 0) {
            zzeyVar.zzk(1);
            int zzt = zzeyVar.zzt();
            int i4 = 3;
            zzeyVar.zzk(3);
            zzet zzetVar2 = this.zzb;
            zzeyVar.zzl(zzetVar2, 2);
            zzetVar2.zzh(3);
            int i5 = 13;
            zzarzVar2.zzq(zzetVar2.zzj(13));
            zzeyVar.zzl(zzetVar2, 2);
            int i6 = 4;
            zzetVar2.zzh(4);
            int i7 = 12;
            zzeyVar.zzk(zzetVar2.zzj(12));
            SparseArray sparseArray = this.zzc;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.zzd;
            sparseIntArray.clear();
            int zzd = zzeyVar.zzd();
            while (zzd > 0) {
                int i8 = 5;
                zzeyVar.zzl(zzetVar2, 5);
                int zzj = zzetVar2.zzj(8);
                zzetVar2.zzh(i4);
                int zzj2 = zzetVar2.zzj(i5);
                zzetVar2.zzh(i6);
                int zzj3 = zzetVar2.zzj(i7);
                int zzg = zzeyVar.zzg();
                int i9 = zzg + zzj3;
                String str = null;
                ArrayList arrayList = null;
                int i10 = -1;
                int i11 = 0;
                while (zzeyVar.zzg() < i9) {
                    int zzs = zzeyVar.zzs();
                    int zzg2 = zzeyVar.zzg() + zzeyVar.zzs();
                    if (zzg2 > i9) {
                        break;
                    }
                    if (zzs == i8) {
                        long zzz = zzeyVar.zzz();
                        if (zzz != 1094921523) {
                            if (zzz != 1161904947) {
                                if (zzz != 1094921524) {
                                    if (zzz == 1212503619) {
                                        i3 = 36;
                                        zzarzVar = zzarzVar2;
                                        i10 = i3;
                                        i = zzg2;
                                        zzetVar = zzetVar2;
                                        i2 = zzd;
                                    }
                                    zzarzVar = zzarzVar2;
                                    i = zzg2;
                                    zzetVar = zzetVar2;
                                    i2 = zzd;
                                }
                                zzarzVar = zzarzVar2;
                                i = zzg2;
                                zzetVar = zzetVar2;
                                i2 = zzd;
                                i10 = 172;
                            }
                            zzarzVar = zzarzVar2;
                            zzetVar = zzetVar2;
                            i2 = zzd;
                            i10 = 135;
                            i = zzg2;
                            zzeyVar.zzk(i - zzeyVar.zzg());
                            zzd = i2;
                            zzetVar2 = zzetVar;
                            zzarzVar2 = zzarzVar;
                            i8 = 5;
                        }
                        zzarzVar = zzarzVar2;
                        i = zzg2;
                        zzetVar = zzetVar2;
                        i2 = zzd;
                        i10 = 129;
                    } else {
                        if (zzs != 106) {
                            if (zzs != 122) {
                                if (zzs == 127) {
                                    int zzs2 = zzeyVar.zzs();
                                    if (zzs2 != 21) {
                                        if (zzs2 == 14) {
                                            i3 = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                                        } else {
                                            if (zzs2 == 33) {
                                                i3 = 139;
                                            }
                                            zzarzVar = zzarzVar2;
                                            i = zzg2;
                                            zzetVar = zzetVar2;
                                            i2 = zzd;
                                        }
                                    }
                                    zzarzVar = zzarzVar2;
                                    i = zzg2;
                                    zzetVar = zzetVar2;
                                    i2 = zzd;
                                    i10 = 172;
                                } else if (zzs == 123) {
                                    i3 = Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE;
                                } else if (zzs == 10) {
                                    String trim = zzeyVar.zzK(3, StandardCharsets.UTF_8).trim();
                                    i11 = zzeyVar.zzs();
                                    zzarzVar = zzarzVar2;
                                    str = trim;
                                    i = zzg2;
                                    zzetVar = zzetVar2;
                                    i2 = zzd;
                                } else {
                                    if (zzs == 89) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (zzeyVar.zzg() < zzg2) {
                                            int i12 = zzg2;
                                            String trim2 = zzeyVar.zzK(3, StandardCharsets.UTF_8).trim();
                                            int zzs3 = zzeyVar.zzs();
                                            int i13 = zzd;
                                            byte[] bArr = new byte[4];
                                            zzeyVar.zzm(bArr, 0, 4);
                                            arrayList2.add(new zzasa(trim2, zzs3, bArr));
                                            zzd = i13;
                                            zzg2 = i12;
                                            zzetVar2 = zzetVar2;
                                            zzarzVar2 = zzarzVar2;
                                        }
                                        zzarzVar = zzarzVar2;
                                        i = zzg2;
                                        zzetVar = zzetVar2;
                                        i2 = zzd;
                                        arrayList = arrayList2;
                                        i10 = 89;
                                    } else {
                                        zzarzVar = zzarzVar2;
                                        i = zzg2;
                                        zzetVar = zzetVar2;
                                        i2 = zzd;
                                        if (zzs == 111) {
                                            i10 = 257;
                                        }
                                    }
                                    zzeyVar.zzk(i - zzeyVar.zzg());
                                    zzd = i2;
                                    zzetVar2 = zzetVar;
                                    zzarzVar2 = zzarzVar;
                                    i8 = 5;
                                }
                                zzarzVar = zzarzVar2;
                                i10 = i3;
                                i = zzg2;
                                zzetVar = zzetVar2;
                                i2 = zzd;
                            }
                            zzarzVar = zzarzVar2;
                            zzetVar = zzetVar2;
                            i2 = zzd;
                            i10 = 135;
                            i = zzg2;
                            zzeyVar.zzk(i - zzeyVar.zzg());
                            zzd = i2;
                            zzetVar2 = zzetVar;
                            zzarzVar2 = zzarzVar;
                            i8 = 5;
                        }
                        zzarzVar = zzarzVar2;
                        i = zzg2;
                        zzetVar = zzetVar2;
                        i2 = zzd;
                        i10 = 129;
                    }
                    zzeyVar.zzk(i - zzeyVar.zzg());
                    zzd = i2;
                    zzetVar2 = zzetVar;
                    zzarzVar2 = zzarzVar;
                    i8 = 5;
                }
                zzarz zzarzVar3 = zzarzVar2;
                zzet zzetVar3 = zzetVar2;
                int i14 = zzd;
                zzeyVar.zzh(i9);
                zzasb zzasbVar = new zzasb(i10, str, i11, arrayList, Arrays.copyOfRange(zzeyVar.zzi(), zzg, i9));
                if (zzj == 6 || zzj == 5) {
                    zzj = zzasbVar.zza;
                }
                zzd = i14 - (zzj3 + 5);
                if (!zzarzVar3.zzk().get(zzj2)) {
                    zzase zzb = zzarzVar3.zzi().zzb(zzj, zzasbVar);
                    sparseIntArray.put(zzj2, zzj2);
                    sparseArray.put(zzj2, zzb);
                }
                i6 = 4;
                zzetVar2 = zzetVar3;
                zzarzVar2 = zzarzVar3;
                i4 = 3;
                i5 = 13;
                i7 = 12;
            }
            zzarz zzarzVar4 = zzarzVar2;
            int size = sparseIntArray.size();
            for (int i15 = 0; i15 < size; i15++) {
                int keyAt = sparseIntArray.keyAt(i15);
                int valueAt = sparseIntArray.valueAt(i15);
                zzarzVar4.zzk().put(keyAt, true);
                zzarzVar4.zzl().put(valueAt, true);
                zzase zzaseVar = (zzase) sparseArray.valueAt(i15);
                if (zzaseVar != null) {
                    zzaseVar.zza(zzfnVar, zzarzVar4.zzm(), new zzasd(zzt, keyAt, 8192));
                    zzarzVar4.zzj().put(valueAt, zzaseVar);
                }
            }
            zzarzVar4.zzj().remove(this.zze);
            zzarzVar4.zzo(0);
            if (zzarzVar4.zzn() == 0) {
                zzarzVar4.zzm().zzw();
                zzarzVar4.zzp(true);
            }
        }
    }
}
