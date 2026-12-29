package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.C6297u1;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6278b implements InterfaceC6279c {

    /* renamed from: a */
    public final Context f42583a;

    /* renamed from: b */
    public final PathProvider f42584b;

    static {
        new C6277a();
    }

    public C6278b(Context context, PathProvider pathProvider) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f42583a = context;
        this.f42584b = pathProvider;
    }

    @Override // com.vungle.ads.internal.task.InterfaceC6279c
    /* renamed from: a */
    public final int mo28371a(Bundle bundle, InterfaceC6283g interfaceC6283g) {
        File file;
        AbstractC10379bz0.m10865q(bundle, "bundle");
        AbstractC10379bz0.m10865q(interfaceC6283g, "jobRunner");
        File vmDir = this.f42584b.getVmDir();
        String string = bundle.getString("AD_ID_KEY");
        if (string == null || (file = this.f42584b.m28493b(string)) == null) {
            file = vmDir;
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("CleanupJob", "CleanupJob: Current directory snapshot");
        try {
            if (AbstractC10379bz0.m10859k(file, vmDir)) {
                ServiceLocator m28405b = C6297u1.m28405b();
                if (m28405b == null) {
                    return 0;
                }
                m28372a(m28405b);
                if (C6297u1.m28405b() == null) {
                    return 0;
                }
                if (bundle.containsKey("STALE_DIRS_KEY")) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("STALE_DIRS_KEY");
                    if (stringArrayList != null) {
                        Iterator<T> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            AbstractC6357p.m28546a(new File(vmDir, (String) it.next()), (Set) null);
                        }
                    }
                } else {
                    File[] listFiles = vmDir.listFiles();
                    if (listFiles == null) {
                        return 0;
                    }
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            AbstractC6357p.m28546a(file2, (Set) null);
                        }
                    }
                }
            } else {
                AbstractC6357p.m28546a(file, (Set) null);
            }
            return 0;
        } catch (IOException unused) {
            return 1;
        }
    }

    /* renamed from: a */
    public final void m28372a(ServiceLocator serviceLocator) {
        FilePreferences filePreferences = (FilePreferences) serviceLocator.getService(FilePreferences.class);
        int m28185a = filePreferences.m28185a("VERSION_CODE", -1);
        if (m28185a < 70801) {
            if (m28185a < 70000) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("CleanupJob", "CleanupJob: drop old files data");
                File file = new File(this.f42583a.getNoBackupFilesDir(), "vungle_db");
                if (file.exists()) {
                    AbstractC6357p.m28546a(file, (Set) null);
                    AbstractC6357p.m28546a(new File(file.getPath() + "-journal"), (Set) null);
                } else {
                    this.f42583a.deleteDatabase("vungle_db");
                }
                String string = this.f42583a.getSharedPreferences("com.vungle.sdk", 0).getString("cache_path", null);
                this.f42583a.deleteSharedPreferences("com.vungle.sdk");
                File noBackupFilesDir = this.f42583a.getNoBackupFilesDir();
                AbstractC10379bz0.m10864p(noBackupFilesDir, "context.noBackupFilesDir");
                AbstractC6357p.m28546a(new File(noBackupFilesDir, "vungle_settings"), (Set) null);
                if (string != null) {
                    AbstractC6357p.m28546a(new File(string), (Set) null);
                }
            }
            if (m28185a < 70100) {
                AbstractC6357p.m28546a(new File(this.f42583a.getApplicationInfo().dataDir, "vungle"), (Set) null);
            }
            if (m28185a < 70301) {
                try {
                    AbstractC6357p.m28546a(new File(this.f42584b.m28491a(), "vungleSettings"), (Set) null);
                    AbstractC6357p.m28546a(new File(this.f42584b.m28491a(), "failedTpatSet"), (Set) null);
                } catch (Exception e) {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("CleanupJob", "Failed to delete temp data", e);
                }
            }
            if (m28185a < 70500) {
                File noBackupFilesDir2 = this.f42583a.getNoBackupFilesDir();
                try {
                    AbstractC6357p.m28546a(new File(noBackupFilesDir2, "failedTpats"), (Set) null);
                    AbstractC6357p.m28546a(new File(noBackupFilesDir2, "failedGenericTpats"), (Set) null);
                } catch (Exception e2) {
                    boolean z3 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("CleanupJob", "Failed to delete 742 tpat data", e2);
                }
            }
            if (m28185a < 70600) {
                File noBackupFilesDir3 = this.f42583a.getNoBackupFilesDir();
                try {
                    AbstractC6357p.m28546a(new File(noBackupFilesDir3, "vungle_cache/downloads"), (Set) null);
                    AbstractC6357p.m28546a(new File(noBackupFilesDir3, "vungle_cache/js"), (Set) null);
                } catch (Exception e3) {
                    boolean z4 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("CleanupJob", "Failed to delete 750 data", e3);
                }
            }
            filePreferences.m28190b("VERSION_CODE", BuildConfig.VERSION_CODE).m28192b();
        }
    }
}
