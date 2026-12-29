package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.StatFs;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import java.io.File;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.Uv2;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\u0005"}, m32050d2 = {"Lcom/vungle/ads/internal/util/PathProvider;", "", "Ljava/io/File;", "getCleverCacheDir", "getVmDir", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PathProvider {

    /* renamed from: a */
    public final Context f42742a;

    /* renamed from: b */
    public final File f42743b;

    /* renamed from: c */
    public final File f42744c;

    /* renamed from: d */
    public final File f42745d;

    public PathProvider(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f42742a = context;
        File file = new File(context.getNoBackupFilesDir(), "vungle_cache");
        this.f42743b = file;
        File file2 = new File(file, "adAssets");
        this.f42744c = file2;
        File file3 = new File(file, "clever_cache");
        this.f42745d = file3;
        for (File file4 : Uv2.m7484S(file, file2, file3)) {
            if (!file4.exists()) {
                file4.mkdirs();
            }
        }
    }

    /* renamed from: a */
    public final File m28491a() {
        File noBackupFilesDir = this.f42742a.getNoBackupFilesDir();
        AbstractC10379bz0.m10864p(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }

    /* renamed from: b */
    public final File m28493b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        File file = new File(getVmDir(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: c */
    public final File m28494c() {
        if (!this.f42743b.exists()) {
            this.f42743b.mkdirs();
        }
        return this.f42743b;
    }

    public final File getCleverCacheDir() {
        if (!this.f42745d.exists()) {
            this.f42745d.mkdirs();
        }
        return this.f42745d;
    }

    public final File getVmDir() {
        if (!this.f42744c.exists()) {
            this.f42744c.mkdirs();
        }
        return this.f42744c;
    }

    /* renamed from: a */
    public static long m28490a(String str) {
        AbstractC10379bz0.m10865q(str, "path");
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Failed to get available bytes ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28589c("PathProvider", m17298a.toString());
            return -1L;
        }
    }

    /* renamed from: b */
    public final File m28492b() {
        return new File(m28491a(), "unclosed_ad");
    }
}
