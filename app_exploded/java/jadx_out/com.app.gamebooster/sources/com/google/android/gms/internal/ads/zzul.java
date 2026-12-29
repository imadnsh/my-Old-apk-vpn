package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p000.AbstractC6740i8;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzul {
    private static final zzgzb zza = zzgzb.zzj(12);

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        r10 = r10.getSpeakerLayoutChannelMask();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzgzb zza(android.media.AudioDeviceInfo r10) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzul.zza(android.media.AudioDeviceInfo):com.google.android.gms.internal.ads.zzgzb");
    }

    private static zzgzb zzb(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles;
        int encapsulationType;
        int format;
        int[] channelMasks;
        audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(zzuk.zza).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile m30230e = AbstractC6740i8.m30230e(it.next());
            encapsulationType = m30230e.getEncapsulationType();
            if (encapsulationType != 1) {
                format = m30230e.getFormat();
                if (zzfq.zzE(format)) {
                    channelMasks = m30230e.getChannelMasks();
                    for (int i : channelMasks) {
                        treeSet.add(Integer.valueOf(i));
                    }
                }
            }
        }
        return zzgzb.zzp(treeSet);
    }
}
