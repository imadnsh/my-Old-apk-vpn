package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.SparseArray;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p000.AbstractC6740i8;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzqp {
    public static final zzqp zza;
    static final zzgze zzb;
    private static final zzgzb zzc;
    private static final zzgzb zzd;

    @SuppressLint({"InlinedApi"})
    private static final zzgzb zze;
    private final SparseArray zzf = new SparseArray();
    private final int zzg;
    private final zzgzb zzh;
    private final zzgzb zzi;

    static {
        zzgzb zzj = zzgzb.zzj(12);
        zzc = zzj;
        zzgzb zzi = zzgzb.zzi();
        zzd = zzi;
        zza = new zzqp(zzgzb.zzj(zzqo.zza), zzj, zzi);
        zze = zzgzb.zzl(2, 5, 6);
        zzgzd zzgzdVar = new zzgzd();
        zzgzdVar.zza(5, 6);
        zzgzdVar.zza(17, 6);
        zzgzdVar.zza(7, 6);
        zzgzdVar.zza(30, 10);
        zzgzdVar.zza(18, 6);
        zzgzdVar.zza(6, 8);
        zzgzdVar.zza(8, 8);
        zzgzdVar.zza(14, 8);
        zzb = zzgzdVar.zzc();
    }

    private zzqp(List list, List list2, List list3) {
        for (int i = 0; i < list.size(); i++) {
            zzqo zzqoVar = (zzqo) list.get(i);
            this.zzf.put(zzqoVar.zzb, zzqoVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzf.size(); i3++) {
            i2 = Math.max(i2, ((zzqo) this.zzf.valueAt(i3)).zzc);
        }
        this.zzg = i2;
        this.zzh = zzgzb.zzp(list2);
        this.zzi = zzgzb.zzp(list3);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public static zzqp zza(Context context, zzd zzdVar, AudioDeviceInfo audioDeviceInfo, List list) {
        return zzb(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzdVar, audioDeviceInfo, list);
    }

    @SuppressLint({"InlinedApi"})
    public static zzqp zzb(Context context, Intent intent, zzd zzdVar, AudioDeviceInfo audioDeviceInfo, List list) {
        boolean isDirectPlaybackSupported;
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        List audioDevicesForAttributes;
        AudioManager zza2 = zzcj.zza(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                audioDevicesForAttributes = zza2.getAudioDevicesForAttributes(zzdVar.zza());
                if (!audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
                }
            }
            audioDeviceInfo = null;
        }
        zzgzb zza3 = audioDeviceInfo != null ? zzul.zza(audioDeviceInfo) : zzc;
        if (Build.VERSION.SDK_INT >= 33 && (zzfq.zzR(context) || zzfq.zzS(context))) {
            directProfilesForAttributes = zza2.getDirectProfilesForAttributes(zzdVar.zza());
            HashMap hashMap = new HashMap();
            hashMap.put(2, new HashSet(zzhcr.zzf(12)));
            for (int i = 0; i < directProfilesForAttributes.size(); i++) {
                AudioProfile m30230e = AbstractC6740i8.m30230e(directProfilesForAttributes.get(i));
                encapsulationType = m30230e.getEncapsulationType();
                if (encapsulationType != 1) {
                    format = m30230e.getFormat();
                    if (zzfq.zzE(format) || zzb.containsKey(Integer.valueOf(format))) {
                        Integer valueOf = Integer.valueOf(format);
                        if (hashMap.containsKey(valueOf)) {
                            Set set = (Set) hashMap.get(valueOf);
                            set.getClass();
                            channelMasks2 = m30230e.getChannelMasks();
                            set.addAll(zzhcr.zzf(channelMasks2));
                        } else {
                            channelMasks = m30230e.getChannelMasks();
                            hashMap.put(valueOf, new HashSet(zzhcr.zzf(channelMasks)));
                        }
                    }
                }
            }
            int i2 = zzgzb.zzd;
            zzgyy zzgyyVar = new zzgyy();
            for (Map.Entry entry : hashMap.entrySet()) {
                zzgyyVar.zzf(new zzqo(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new zzqp(zzgyyVar.zzi(), zza3, list);
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? zza2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (zzue.zza(audioDeviceInfo2.getType())) {
                return new zzqp(zzgzb.zzj(zzqo.zza), zza3, list);
            }
        }
        zzgzk zzgzkVar = new zzgzk();
        zzgzkVar.zzf((Object) 2);
        if (Build.VERSION.SDK_INT >= 29 && (zzfq.zzR(context) || zzfq.zzS(context))) {
            int i3 = zzgzb.zzd;
            zzgyy zzgyyVar2 = new zzgyy();
            zzhbp it = zzb.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                if (Build.VERSION.SDK_INT >= zzfq.zzH(intValue)) {
                    isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), zzdVar.zza());
                    if (isDirectPlaybackSupported) {
                        zzgyyVar2.zzf(num);
                    }
                }
            }
            zzgyyVar2.zzf((Object) 2);
            zzgzkVar.zzg(zzgyyVar2.zzi());
            return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), 10), zza3, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || zzg()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzgzkVar.zzg(zze);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), 10), zza3, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zzgzkVar.zzg(zzhcr.zzf(intArrayExtra));
        }
        return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), zza3, list);
    }

    public static Uri zzc() {
        if (zzg()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean zzg() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    private static zzgzb zzh(int[] iArr, int i) {
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            zzgyyVar.zzf(new zzqo(i3, i));
        }
        return zzgyyVar.zzi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            if (r7 != r8) goto L3
            goto L5a
        L3:
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.zzqp
            r1 = 0
            if (r0 != 0) goto L9
            goto L5c
        L9:
            com.google.android.gms.internal.ads.zzqp r8 = (com.google.android.gms.internal.ads.zzqp) r8
            android.util.SparseArray r0 = r7.zzf
            android.util.SparseArray r2 = r8.zzf
            java.lang.String r3 = com.google.android.gms.internal.ads.zzfq.zza
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L1e
            boolean r0 = p000.AbstractC9277Lo1.m4517B(r0, r2)
            if (r0 == 0) goto L5c
            goto L40
        L1e:
            int r3 = r0.size()
            int r4 = r2.size()
            if (r3 != r4) goto L5c
            r4 = r1
        L29:
            if (r4 >= r3) goto L40
            int r5 = r0.keyAt(r4)
            java.lang.Object r6 = r0.valueAt(r4)
            java.lang.Object r5 = r2.get(r5)
            boolean r5 = java.util.Objects.equals(r6, r5)
            if (r5 == 0) goto L5c
            int r4 = r4 + 1
            goto L29
        L40:
            int r0 = r7.zzg
            int r2 = r8.zzg
            if (r0 != r2) goto L5c
            com.google.android.gms.internal.ads.zzgzb r0 = r7.zzh
            com.google.android.gms.internal.ads.zzgzb r2 = r8.zzh
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L5c
            com.google.android.gms.internal.ads.zzgzb r0 = r7.zzi
            com.google.android.gms.internal.ads.zzgzb r8 = r8.zzi
            boolean r8 = java.util.Objects.equals(r0, r8)
            if (r8 == 0) goto L5c
        L5a:
            r8 = 1
            return r8
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqp.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i;
        String str = zzfq.zza;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzf;
        if (i2 >= 31) {
            i = sparseArray.contentHashCode();
        } else {
            int i3 = 17;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                i3 = Objects.hashCode(sparseArray.valueAt(i4)) + ((sparseArray.keyAt(i4) + (i3 * 31)) * 31);
            }
            i = i3;
        }
        return Objects.hashCode(this.zzi) + ((Objects.hashCode(this.zzh) + (((this.zzg * 31) + i) * 31)) * 31);
    }

    public final String toString() {
        zzgzb zzgzbVar = this.zzi;
        zzgzb zzgzbVar2 = this.zzh;
        String obj = this.zzf.toString();
        String valueOf = String.valueOf(zzgzbVar2);
        String valueOf2 = String.valueOf(zzgzbVar);
        int i = this.zzg;
        int length = String.valueOf(i).length();
        int length2 = obj.length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + valueOf.length() + 26 + valueOf2.length() + 1);
        MA2.m4664m(i, "AudioCapabilities[maxChannelCount=", ", audioProfiles=", obj, sb);
        AbstractC8323vk.m35210u(sb, ", speakerLayoutChannelMasks=", valueOf, ", spatializerChannelMasks=", valueOf2);
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }

    public final zzgzb zzd() {
        return this.zzh;
    }

    public final zzgzb zze() {
        return this.zzi;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0044, code lost:
    
        if (com.google.android.gms.internal.ads.zzfq.zza(r9.zzf, 30) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair zzf(com.google.android.gms.internal.ads.zzv r10, com.google.android.gms.internal.ads.zzd r11) {
        /*
            r9 = this;
            java.lang.String r0 = r10.zzp
            r0.getClass()
            java.lang.String r1 = r10.zzk
            int r1 = com.google.android.gms.internal.ads.zzas.zzg(r0, r1)
            com.google.android.gms.internal.ads.zzgze r2 = com.google.android.gms.internal.ads.zzqp.zzb
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L19
            goto Lb7
        L19:
            r2 = 7
            r3 = 8
            r4 = 6
            r5 = 18
            if (r1 != r5) goto L2c
            android.util.SparseArray r1 = r9.zzf
            boolean r1 = com.google.android.gms.internal.ads.zzfq.zza(r1, r5)
            if (r1 != 0) goto L2b
            r1 = r4
            goto L47
        L2b:
            r1 = r5
        L2c:
            if (r1 != r3) goto L3a
            android.util.SparseArray r1 = r9.zzf
            boolean r1 = com.google.android.gms.internal.ads.zzfq.zza(r1, r3)
            if (r1 == 0) goto L38
            r1 = r3
            goto L3a
        L38:
            r1 = r2
            goto L47
        L3a:
            r6 = 30
            if (r1 != r6) goto L47
            android.util.SparseArray r7 = r9.zzf
            boolean r6 = com.google.android.gms.internal.ads.zzfq.zza(r7, r6)
            if (r6 != 0) goto L47
            goto L38
        L47:
            android.util.SparseArray r6 = r9.zzf
            boolean r7 = com.google.android.gms.internal.ads.zzfq.zza(r6, r1)
            if (r7 == 0) goto Lb7
            java.lang.Object r6 = r6.get(r1)
            com.google.android.gms.internal.ads.zzqo r6 = (com.google.android.gms.internal.ads.zzqo) r6
            r6.getClass()
            int r7 = r10.zzI
            r8 = -1
            if (r7 == r8) goto L7b
            if (r1 != r5) goto L60
            goto L7b
        L60:
            java.lang.String r11 = "audio/vnd.dts.uhd;profile=p2"
            boolean r11 = r0.equals(r11)
            if (r11 == 0) goto L73
            int r11 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r11 >= r0) goto L73
            r11 = 10
            if (r7 > r11) goto Lb7
            goto L79
        L73:
            boolean r11 = r6.zzb(r7, r10)
            if (r11 == 0) goto Lb7
        L79:
            r11 = r7
            goto L86
        L7b:
            int r0 = r10.zzK
            if (r0 != r8) goto L82
            r0 = 48000(0xbb80, float:6.7262E-41)
        L82:
            int r11 = r6.zza(r0, r11)
        L86:
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r0 > r5) goto L9a
            if (r11 != r2) goto L8f
            goto L9b
        L8f:
            r0 = 3
            if (r11 == r0) goto L98
            r0 = 4
            if (r11 == r0) goto L98
            r0 = 5
            if (r11 != r0) goto L9a
        L98:
            r3 = r4
            goto L9b
        L9a:
            r3 = r11
        L9b:
            int r11 = com.google.android.gms.internal.ads.zzal.zza
            int r10 = r10.zzJ
            if (r10 == r8) goto La4
            if (r7 != r3) goto La4
            goto La8
        La4:
            int r10 = com.google.android.gms.internal.ads.zzfq.zzG(r3)
        La8:
            if (r10 == 0) goto Lb7
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            android.util.Pair r10 = android.util.Pair.create(r11, r10)
            return r10
        Lb7:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqp.zzf(com.google.android.gms.internal.ads.zzv, com.google.android.gms.internal.ads.zzd):android.util.Pair");
    }
}
