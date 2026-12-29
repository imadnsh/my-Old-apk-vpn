package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaic {
    public static final /* synthetic */ int zza = 0;
    private static final zzhcn zzb = zzhcn.zzb(0, 2, 1);
    private static final zzhcn zzc = zzhcn.zzc(0, 2, 1, 3, 4);
    private static final zzhcn zzd = zzhcn.zzd(0, 2, 1, 5, 3, 4);
    private static final zzhcn zze = zzhcn.zze(0, 2, 1, 6, 5, 3, 4);
    private static final zzhcn zzf = zzhcn.zze(0, 2, 1, 7, 5, 6, 3, 4);

    public static zzhcn zza(int i) {
        if (i == 3) {
            return zzb;
        }
        if (i == 5) {
            return zzc;
        }
        if (i == 6) {
            return zzd;
        }
        if (i == 7) {
            return zze;
        }
        if (i != 8) {
            return null;
        }
        return zzf;
    }

    public static zzap zzb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = zzfq.zza;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                zzeh.zzc("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zzaju.zzb(new zzey(Base64.decode(split[1], 0))));
                } catch (RuntimeException e) {
                    zzeh.zzd("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new zzakq(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzap(arrayList);
    }
}
