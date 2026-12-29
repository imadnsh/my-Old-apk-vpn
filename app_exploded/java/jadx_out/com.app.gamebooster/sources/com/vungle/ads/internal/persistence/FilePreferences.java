package com.vungle.ads.internal.persistence;

import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.RunnableC1614YN;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, m32050d2 = {"Lcom/vungle/ads/internal/persistence/FilePreferences;", "", "", "key", "getString", "com/vungle/ads/internal/persistence/a", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class FilePreferences {

    /* renamed from: d */
    public static final C6196a f42364d = new C6196a();

    /* renamed from: e */
    public static final ConcurrentHashMap f42365e = new ConcurrentHashMap();

    /* renamed from: a */
    public final Executor f42366a;

    /* renamed from: b */
    public final File f42367b;

    /* renamed from: c */
    public final ConcurrentHashMap f42368c;

    public /* synthetic */ FilePreferences(C5940j c5940j, PathProvider pathProvider, String str, int i) {
        this(c5940j, pathProvider, str);
    }

    /* renamed from: b */
    public final void m28192b() {
        HashMap hashMap = new HashMap(this.f42368c);
        this.f42366a.execute(new RunnableC1614YN(7, this.f42367b, hashMap));
    }

    /* renamed from: c */
    public final String m28193c() {
        Object obj = this.f42368c.get("previous_tcf_token");
        return obj instanceof String ? (String) obj : "";
    }

    public final String getString(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        Object obj = this.f42368c.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public FilePreferences(C5940j c5940j, PathProvider pathProvider, String str) {
        this.f42366a = c5940j;
        File file = new File(pathProvider.m28491a(), str);
        this.f42367b = file;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f42368c = concurrentHashMap;
        Object m28549c = AbstractC6357p.m28549c(file);
        if (m28549c instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) m28549c);
        }
    }

    /* renamed from: a */
    public static final void m28184a(File file, Serializable serializable) {
        AbstractC10379bz0.m10865q(file, "$fileToWrite");
        AbstractC10379bz0.m10865q(serializable, "$serializable");
        AbstractC6357p.m28544a(file, serializable);
    }

    /* renamed from: a */
    public final FilePreferences m28188a(boolean z, String str) {
        AbstractC10379bz0.m10865q(str, "key");
        this.f42368c.put(str, Boolean.valueOf(z));
        return this;
    }

    /* renamed from: a */
    public final Boolean m28189a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        Object obj = this.f42368c.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    /* renamed from: b */
    public final FilePreferences m28190b(String str, int i) {
        AbstractC10379bz0.m10865q(str, "key");
        this.f42368c.put(str, Integer.valueOf(i));
        return this;
    }

    /* renamed from: b */
    public final FilePreferences m28191b(String str, long j) {
        AbstractC10379bz0.m10865q(str, "key");
        this.f42368c.put(str, Long.valueOf(j));
        return this;
    }

    /* renamed from: a */
    public final FilePreferences m28187a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        this.f42368c.put(str, str2);
        return this;
    }

    /* renamed from: a */
    public final int m28185a(String str, int i) {
        AbstractC10379bz0.m10865q(str, "key");
        Object obj = this.f42368c.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i;
    }

    /* renamed from: a */
    public final long m28186a(String str, long j) {
        AbstractC10379bz0.m10865q(str, "key");
        Object obj = this.f42368c.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }
}
