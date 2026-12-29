package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.internal.partials.AdMobFilesBridge;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzghw extends zzgho {
    private final ExecutorService zzb;
    private final zzghv zzc;
    private final zzgvq zzd;

    public zzghw(File file, ExecutorService executorService, zzghv zzghvVar, zzgvq zzgvqVar) {
        super(file);
        this.zzb = executorService;
        this.zzc = zzghvVar;
        this.zzd = zzgvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgho
    public final ListenableFuture zza() {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzght
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzghw.this.zzc();
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgho
    public final ListenableFuture zzb(final Object obj) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzghs
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzghw.this.zzd(obj);
                return null;
            }
        }, this.zzb);
    }

    public final /* synthetic */ Object zzc() {
        Object apply;
        Object zzb;
        synchronized (this) {
            try {
                try {
                    File file = this.zza;
                    FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file), file);
                    try {
                        zzb = this.zzc.zzb(m31037g);
                        m31037g.close();
                    } catch (Throwable th) {
                        try {
                            m31037g.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    apply = this.zzc.zzc();
                    return apply;
                }
            } catch (zzghr e) {
                apply = this.zzd.apply(e);
                return apply;
            } catch (IOException e2) {
                apply = this.zzd.apply(new zzghr(e2));
                return apply;
            }
        }
        return zzb;
    }

    public final /* synthetic */ Void zzd(Object obj) {
        synchronized (this) {
            File file = this.zza;
            zzhcd.zzb(file);
            String parent = file.getParent();
            String name = file.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 5);
            sb.append(name);
            sb.append(".temp");
            File file2 = new File(parent, sb.toString());
            try {
                FileOutputStream m31041k = AbstractC7152a.m31041k(AdMobFilesBridge.fileOutputStreamCtor(file2), file2);
                try {
                    this.zzc.zza(obj, m31041k);
                    m31041k.close();
                    if (!file2.renameTo(this.zza)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th) {
                    try {
                        m31041k.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                file2.delete();
                throw e;
            }
        }
        return null;
    }
}
