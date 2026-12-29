package com.google.android.gms.internal.ads;

import com.adapty.internal.utils.HashingHelper;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzbgt {
    private MessageDigest zzb = null;
    protected final Object zza = new Object();

    public abstract byte[] zza(String str);

    public final MessageDigest zzb() {
        synchronized (this.zza) {
            MessageDigest messageDigest = this.zzb;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i = 0; i < 2; i++) {
                try {
                    this.zzb = MessageDigest.getInstance(HashingHelper.MD5);
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return this.zzb;
        }
    }
}
