package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzipr implements zzipf {
    private final List zza;
    private final List zzb;

    static {
        zzipg.zza(Collections.EMPTY_SET);
    }

    public /* synthetic */ zzipr(List list, List list2, zzipp zzippVar) {
        this.zza = list;
        this.zzb = list2;
    }

    public static zzipq zza(int i, int i2) {
        return new zzipq(i, i2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Set zzb() {
        List list = this.zza;
        int size = list.size();
        List list2 = this.zzb;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ((zzipo) list2.get(i)).zzb();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet zzb = zzipc.zzb(size);
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object zzb2 = ((zzipo) list.get(i2)).zzb();
            zzb2.getClass();
            zzb.add(zzb2);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                obj.getClass();
                zzb.add(obj);
            }
        }
        return Collections.unmodifiableSet(zzb);
    }
}
