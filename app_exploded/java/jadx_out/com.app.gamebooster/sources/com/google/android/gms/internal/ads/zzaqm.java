package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.media3.common.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqm implements zzasc {
    private final List zza;

    public zzaqm(int i, List list) {
        this.zza = list;
    }

    private final zzars zzc(zzasb zzasbVar) {
        return new zzars(zze(zzasbVar), MimeTypes.VIDEO_MP2T);
    }

    private final zzash zzd(zzasb zzasbVar) {
        return new zzash(zze(zzasbVar), MimeTypes.VIDEO_MP2T);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    private final List zze(zzasb zzasbVar) {
        String str;
        int i;
        List list;
        zzey zzeyVar = new zzey(zzasbVar.zze);
        ArrayList arrayList = this.zza;
        while (zzeyVar.zzd() > 0) {
            int zzs = zzeyVar.zzs();
            int zzg = zzeyVar.zzg() + zzeyVar.zzs();
            if (zzs == 134) {
                arrayList = new ArrayList();
                int zzs2 = zzeyVar.zzs() & 31;
                for (int i2 = 0; i2 < zzs2; i2++) {
                    String zzK = zzeyVar.zzK(3, StandardCharsets.UTF_8);
                    int zzs3 = zzeyVar.zzs();
                    boolean z = (zzs3 & 128) != 0;
                    if (z) {
                        i = zzs3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte zzs4 = (byte) zzeyVar.zzs();
                    zzeyVar.zzk(1);
                    if (z) {
                        int i3 = zzs4 & 64;
                        int i4 = zzdr.zza;
                        list = Collections.singletonList(i3 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    zzt zztVar = new zzt();
                    zztVar.zzo(str);
                    zztVar.zze(zzK);
                    zztVar.zzN(i);
                    zztVar.zzr(list);
                    arrayList.add(zztVar.zzQ());
                }
            }
            zzeyVar.zzh(zzg);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final SparseArray zza() {
        return new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final zzase zzb(int i, zzasb zzasbVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new zzari(new zzarb(zzasbVar.zzb, zzasbVar.zza(), MimeTypes.VIDEO_MP2T));
            }
            if (i == 21) {
                return new zzari(new zzaqz(MimeTypes.VIDEO_MP2T));
            }
            if (i == 27) {
                return new zzari(new zzaqw(zzc(zzasbVar), false, false, MimeTypes.VIDEO_MP2T));
            }
            if (i == 36) {
                return new zzari(new zzaqy(zzc(zzasbVar), MimeTypes.VIDEO_MP2T));
            }
            if (i == 45) {
                return new zzari(new zzarc(MimeTypes.VIDEO_MP2T));
            }
            if (i == 89) {
                return new zzari(new zzaqo(zzasbVar.zzd, MimeTypes.VIDEO_MP2T));
            }
            if (i == 172) {
                return new zzari(new zzaqi(zzasbVar.zzb, zzasbVar.zza(), MimeTypes.VIDEO_MP2T));
            }
            if (i == 257) {
                return new zzarq(new zzarh(MimeTypes.APPLICATION_AIT, MimeTypes.VIDEO_MP2T));
            }
            if (i != 128) {
                if (i != 129) {
                    if (i != 138) {
                        if (i == 139) {
                            return new zzari(new zzaqn(zzasbVar.zzb, zzasbVar.zza(), 5408, MimeTypes.VIDEO_MP2T));
                        }
                        switch (i) {
                            case 15:
                                return new zzari(new zzaql(false, zzasbVar.zzb, zzasbVar.zza(), MimeTypes.VIDEO_MP2T));
                            case 16:
                                return new zzari(new zzaqu(zzd(zzasbVar), MimeTypes.VIDEO_MP2T));
                            case 17:
                                return new zzari(new zzara(zzasbVar.zzb, zzasbVar.zza(), MimeTypes.VIDEO_MP2T));
                            default:
                                switch (i) {
                                    case STORE_REGION_CODE_ERROR_VALUE:
                                        return new zzarq(new zzarh(MimeTypes.APPLICATION_SCTE35, MimeTypes.VIDEO_MP2T));
                                    case INVALID_CONFIG_RESPONSE_VALUE:
                                        break;
                                    case PRIVACY_URL_ERROR_VALUE:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                    }
                    return new zzari(new zzaqn(zzasbVar.zzb, zzasbVar.zza(), 4096, MimeTypes.VIDEO_MP2T));
                }
                return new zzari(new zzaqf(zzasbVar.zzb, zzasbVar.zza(), MimeTypes.VIDEO_MP2T));
            }
        }
        return new zzari(new zzaqr(zzd(zzasbVar), MimeTypes.VIDEO_MP2T));
    }

    public zzaqm() {
        this(0);
    }

    public zzaqm(int i) {
        this.zza = zzgzb.zzi();
    }
}
