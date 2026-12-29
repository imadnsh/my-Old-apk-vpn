package com.google.android.gms.internal.ads;

import com.adapty.internal.utils.HashingHelper;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbam implements Runnable {
    private zzbam() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzban.zze = MessageDigest.getInstance(HashingHelper.MD5);
            countDownLatch = zzban.zzc;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzban.zzc;
        } catch (Throwable th) {
            zzban.zzc.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    public /* synthetic */ zzbam(byte[] bArr) {
    }
}
