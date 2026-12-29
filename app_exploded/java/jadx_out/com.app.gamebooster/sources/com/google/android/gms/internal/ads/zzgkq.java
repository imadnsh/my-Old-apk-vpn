package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.config.AbstractC7152a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgkq implements zzgko {
    ClassLoader zza;
    private final Context zzb;
    private final ExecutorService zzc;
    private final zzgjv zzd;
    private final zzgkn zze;
    private final zzgsw zzf;
    private final Set zzh;
    private final long zzj;
    private final File zzk;
    private boolean zzl;
    private byte[] zzm;
    private final String zzg = "1789581358481";
    private final Map zzi = new HashMap();

    public zzgkq(Context context, ExecutorService executorService, zzgjv zzgjvVar, zzgkn zzgknVar, File file, zzgsw zzgswVar, long j, String str, String str2, String str3, Set set) {
        this.zzb = context;
        this.zzc = executorService;
        this.zzd = zzgjvVar;
        this.zze = zzgknVar;
        this.zzf = zzgswVar;
        this.zzh = set;
        this.zzk = new File(file, "rbp");
        this.zzj = j;
    }

    private final void zze(File file, String str) {
        if (new File(file.toString().concat("/1789581358481.tmp")).exists()) {
            return;
        }
        File file2 = new File(file.toString().concat("/1789581358481.dex"));
        if (file2.exists()) {
            long length = file2.length();
            if (length > 0) {
                byte[] bArr = new byte[(int) length];
                FileInputStream fileInputStream = null;
                try {
                    try {
                        fileInputStream = AbstractC7152a.m31037g(new FileInputStream(file2), file2);
                        if (fileInputStream.read(bArr) > 0) {
                            zzazp zzg = zzazq.zzg();
                            byte[] bytes = Build.VERSION.SDK.getBytes();
                            zzifx zzifxVar = zzifx.zza;
                            zzg.zzd(zzifx.zzt(bytes, 0, bytes.length));
                            byte[] bytes2 = "1789581358481".getBytes();
                            zzg.zzc(zzifx.zzt(bytes2, 0, bytes2.length));
                            throw new zzgkm();
                        }
                    } finally {
                        zzh(null);
                        zzf(file2);
                    }
                } catch (zzgkm | IOException e) {
                    this.zzf.zzd(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, e);
                }
            }
        }
    }

    private static void zzf(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    private static void zzg(String str) {
        zzf(new File(str));
    }

    private static void zzh(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0202 A[Catch: all -> 0x0031, zzggw -> 0x0034, TryCatch #11 {all -> 0x0031, blocks: (B:5:0x0009, B:9:0x000f, B:11:0x0018, B:13:0x0027, B:16:0x003d, B:18:0x003f, B:21:0x009e, B:26:0x01df, B:27:0x01f6, B:28:0x01fc, B:30:0x0202, B:33:0x0218, B:38:0x0227, B:53:0x022c, B:54:0x0243, B:55:0x00d5, B:66:0x0126, B:77:0x01a7, B:46:0x01aa, B:50:0x01bb, B:51:0x01c1, B:45:0x01c4, B:87:0x0077, B:93:0x009b, B:99:0x024c, B:102:0x0249, B:104:0x024d, B:105:0x0252, B:106:0x0253, B:107:0x0258, B:112:0x0259, B:113:0x025e, B:109:0x025f, B:110:0x0264), top: B:4:0x0009, outer: #5 }] */
    @Override // com.google.android.gms.internal.ads.zzgko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zza() {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgkq.zza():void");
    }

    @Override // com.google.android.gms.internal.ads.zzgko
    public final synchronized boolean zzb() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzgko
    public final Method zzc(String str, String str2) {
        Future future = (Future) this.zzi.get(new Pair(str, str2));
        if (future == null) {
            this.zzf.zzb(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            return null;
        }
        try {
            return (Method) future.get(this.zzj, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.zzf.zzb(Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
            return null;
        } catch (ExecutionException unused2) {
            this.zzf.zzb(Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
            return null;
        } catch (TimeoutException unused3) {
            this.zzf.zzb(303);
            return null;
        }
    }

    public final /* synthetic */ Method zzd(zzgks zzgksVar) {
        ClassLoader classLoader = this.zza;
        zzgkn zzgknVar = this.zze;
        byte[] bArr = this.zzm;
        String str = zzgksVar.zza;
        String str2 = zzgksVar.zzb;
        try {
            return classLoader.loadClass(zzgknVar.zzb(bArr, str)).getMethod(zzgknVar.zzb(bArr, str2), zzgksVar.zzc);
        } catch (zzgkm | ClassNotFoundException | NoSuchMethodException | NullPointerException e) {
            throw new IllegalStateException(e);
        }
    }
}
