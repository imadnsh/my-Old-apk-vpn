package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzhe implements Comparable {
    public long zzb = C1848C.TIME_UNSET;
    public final List zza = new ArrayList();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.zzb, ((zzhe) obj).zzb);
    }
}
