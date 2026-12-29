package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.os.Build;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p000.EB2;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzqy {
    public static zzgzb zza(List list) {
        int standard;
        byte[] descriptor;
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return zzgzb.zzi();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(zzqx.zza).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor m1816b = EB2.m1816b(it.next());
            standard = m1816b.getStandard();
            if (standard == 1) {
                descriptor = m1816b.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    MA2.m4669r(new StringBuilder(String.valueOf(length).length() + 20), "Invalid SAD length: ", length, "AudioDescriptorUtil");
                } else {
                    byte b = descriptor[0];
                    int i = (b & 7) + 1;
                    if (((b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(zzfq.zzG(i)));
                    }
                }
            }
        }
        return zzgzb.zzp(treeSet);
    }
}
