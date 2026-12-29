package io.sentry.android.replay;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7385a;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.C1082QD;
import p000.C13497v42;
import p000.C6773ig;
import p000.C7749nc;
import p000.F70;
import p000.IK1;
import p000.Uv2;
import p000.YE1;

/* renamed from: io.sentry.android.replay.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7070i implements Closeable {

    /* renamed from: a */
    public final C6864U2 f48425a;

    /* renamed from: b */
    public final C7307w f48426b;

    /* renamed from: c */
    public final AtomicBoolean f48427c;

    /* renamed from: d */
    public final C7385a f48428d;

    /* renamed from: e */
    public final C7385a f48429e;

    /* renamed from: f */
    public C6773ig f48430f;

    /* renamed from: g */
    public final C13497v42 f48431g;

    /* renamed from: h */
    public final ArrayList f48432h;

    /* renamed from: i */
    public final LinkedHashMap f48433i;

    /* renamed from: j */
    public final C13497v42 f48434j;

    public C7070i(C6864U2 c6864u2, C7307w c7307w) {
        AbstractC10379bz0.m10865q(c6864u2, "options");
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        this.f48425a = c6864u2;
        this.f48426b = c7307w;
        this.f48427c = new AtomicBoolean(false);
        this.f48428d = new C7385a();
        this.f48429e = new C7385a();
        this.f48431g = AbstractC13019s81.m34078U(new C7069h(this, 1));
        this.f48432h = new ArrayList();
        this.f48433i = new LinkedHashMap();
        this.f48434j = AbstractC13019s81.m34078U(new C7069h(this, 0));
    }

    /* renamed from: c */
    public final void m30934c(File file, long j, String str) {
        C7071j c7071j = new C7071j(file, j, str);
        C7385a c7385a = this.f48429e;
        c7385a.m31259c();
        try {
            this.f48432h.add(c7071j);
            IK1.m3472U(c7385a, null);
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicBoolean atomicBoolean = this.f48427c;
        try {
            C6773ig c6773ig = this.f48430f;
            if (c6773ig != null) {
                c6773ig.m30361j();
            }
            this.f48430f = null;
            atomicBoolean.set(true);
        } catch (Throwable th) {
            atomicBoolean.set(true);
            throw th;
        }
    }

    /* renamed from: e */
    public final void m30935e(File file) {
        C6864U2 c6864u2 = this.f48425a;
        try {
            if (file.delete()) {
                return;
            }
            c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    /* renamed from: g */
    public final File m30936g() {
        return (File) this.f48431g.getValue();
    }

    /* renamed from: h */
    public final void m30937h(String str, String str2) {
        File file;
        File file2;
        C13497v42 c13497v42 = this.f48434j;
        LinkedHashMap linkedHashMap = this.f48433i;
        C7385a c7385a = this.f48428d;
        c7385a.m31259c();
        try {
            if (this.f48427c.get()) {
                IK1.m3472U(c7385a, null);
                return;
            }
            File file3 = (File) c13497v42.getValue();
            if ((file3 == null || !file3.exists()) && (file = (File) c13497v42.getValue()) != null) {
                file.createNewFile();
            }
            if (linkedHashMap.isEmpty() && (file2 = (File) c13497v42.getValue()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), AbstractC6595fw.f45310a), 8192);
                try {
                    Iterator it = ((C1082QD) Uv2.m7482Q(bufferedReader)).iterator();
                    while (it.hasNext()) {
                        List m35612X0 = AbstractC13814x12.m35612X0((String) it.next(), new String[]{"="}, 2);
                        linkedHashMap.put((String) m35612X0.get(0), (String) m35612X0.get(1));
                    }
                    bufferedReader.close();
                } finally {
                }
            }
            if (str2 == null) {
                linkedHashMap.remove(str);
            } else {
                linkedHashMap.put(str, str2);
            }
            File file4 = (File) c13497v42.getValue();
            if (file4 != null) {
                Set entrySet = linkedHashMap.entrySet();
                AbstractC10379bz0.m10864p(entrySet, "<get-entries>(...)");
                F70.m2109z0(file4, AbstractC8207tz.m34802X0(entrySet, IOUtils.LINE_SEPARATOR_UNIX, null, null, C7048b.f48352k, 30), AbstractC6595fw.f45310a);
            }
            IK1.m3472U(c7385a, null);
        } finally {
        }
    }

    /* renamed from: i */
    public final String m30938i(long j) {
        YE1 ye1 = new YE1();
        C7385a c7385a = this.f48429e;
        c7385a.m31259c();
        try {
            AbstractC8539yz.m36248A0(this.f48432h, new C7749nc(j, this, ye1, 1));
            IK1.m3472U(c7385a, null);
            return (String) ye1.f18428a;
        } finally {
        }
    }
}
