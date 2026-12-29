package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeca {
    public final long zza;
    public final int[] zzb;

    private zzeca(long j, int[] iArr) {
        this.zza = j;
        this.zzb = iArr;
    }

    public static zzgzb zza(JsonReader jsonReader) throws IOException {
        int i = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            zzgzb zzi = zzgzb.zzi();
            jsonReader.beginObject();
            zzeca zzecaVar = null;
            Long l = null;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (Objects.equals(nextName, "id")) {
                    l = Long.valueOf(jsonReader.nextLong());
                } else if (Objects.equals(nextName, "event_types")) {
                    zzgyy zzgyyVar2 = new zzgyy();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzgyyVar2.zzf(Integer.valueOf(jsonReader.nextInt()));
                    }
                    jsonReader.endArray();
                    zzi = zzgyyVar2.zzi();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (l != null && !zzi.isEmpty()) {
                long longValue = l.longValue();
                int[] iArr = new int[zzi.size()];
                for (int i2 = 0; i2 < zzi.size(); i2++) {
                    iArr[i2] = ((Integer) zzi.get(i2)).intValue();
                }
                zzecaVar = new zzeca(longValue, iArr);
            }
            if (zzecaVar != null) {
                zzgyyVar.zzf(zzecaVar);
            }
        }
        jsonReader.endArray();
        return zzgyyVar.zzi();
    }
}
