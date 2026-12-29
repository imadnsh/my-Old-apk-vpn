package p000;

import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.IOUtils;

/* renamed from: d70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10567d70 implements InterfaceC10996fn0 {

    /* renamed from: c */
    public static final /* synthetic */ int f43099c = 0;

    /* renamed from: a */
    public final String f43100a;

    /* renamed from: b */
    public final C7665mH f43101b;

    /* renamed from: d70$a */
    public static final class C6412a {
        public /* synthetic */ C6412a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6412a() {
        }
    }

    static {
        new C6412a(null);
    }

    public C10567d70(String str) {
        AbstractC10379bz0.m10865q(str, "rootPath");
        this.f43100a = str;
        C7597lH.f51452a.getClass();
        this.f43101b = C7597lH.f51453b;
    }

    /* renamed from: a */
    public static final C10061a12 m28730a(C10567d70 c10567d70, File file) {
        c10567d70.getClass();
        try {
            String name = file.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            return new C10061a12(name, F70.m2104u0(file));
        } catch (Throwable th) {
            PS0.m5640g("FileLogStore: failed to read " + file.getName() + ": " + th.getMessage(), null);
            return null;
        }
    }

    /* renamed from: b */
    public static final Set m28731b(C10567d70 c10567d70, List list, long j) {
        Long m32186a;
        Long m32186a2;
        c10567d70.getClass();
        C7597lH c7597lH = C7597lH.f51452a;
        C7665mH c7665mH = c10567d70.f43101b;
        c7597lH.getClass();
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        long j2 = c7665mH.f52305a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6618gH c6618gH = (C6618gH) obj;
            C7597lH c7597lH2 = C7597lH.f51452a;
            String str = c6618gH.f45494a;
            c7597lH2.getClass();
            if (C7597lH.m32188c(str, c7665mH) && (((m32186a = C7597lH.m32186a(c6618gH, c7665mH)) != null && j - m32186a.longValue() > j2) || ((m32186a2 = C7597lH.m32186a(c6618gH, c7665mH)) != null && m32186a2.longValue() - j > j2))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return C13972y00.f60869a;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            C6618gH c6618gH2 = (C6618gH) it.next();
            if (new File(c10567d70.m28735e(), c6618gH2.f45494a).delete()) {
                i++;
            } else {
                PS0.m5640g("FileLogStore: failed to reclaim expired record ".concat(c6618gH2.f45494a), null);
            }
        }
        PS0.m5636c("FileLogStore: reclaimed " + i + IOUtils.DIR_SEPARATOR_UNIX + arrayList.size() + " expired record(s) in " + c10567d70.m28735e().getPath() + ": " + AbstractC8207tz.m34802X0(AbstractC8207tz.m34820p1(arrayList, 10), ", ", null, null, C11382i70.f46921i, 30), null);
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            hashSet.add(((C6618gH) it2.next()).f45494a);
        }
        return hashSet;
    }

    /* renamed from: c */
    public static final Set m28732c(C10567d70 c10567d70, ArrayList arrayList, long j) {
        c10567d70.getClass();
        C7597lH c7597lH = C7597lH.f51452a;
        C7665mH c7665mH = c10567d70.f43101b;
        c7597lH.getClass();
        C13972y00 c13972y00 = C13972y00.f60869a;
        List<C6618gH> m32191f = C7597lH.m32191f(arrayList, j, c13972y00, c7665mH);
        if (m32191f.isEmpty()) {
            return c13972y00;
        }
        int i = 0;
        for (C6618gH c6618gH : m32191f) {
            if (new File(c10567d70.m28735e(), c6618gH.f45494a).delete()) {
                i++;
            } else {
                PS0.m5640g("FileLogStore: failed to evict over-cap record ".concat(c6618gH.f45494a), null);
            }
        }
        StringBuilder sb = new StringBuilder("FileLogStore: evicted ");
        sb.append(i);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(m32191f.size());
        sb.append(" over-cap record(s) in ");
        sb.append(c10567d70.m28735e().getPath());
        sb.append(": ");
        List list = m32191f;
        sb.append(AbstractC8207tz.m34802X0(AbstractC8207tz.m34820p1(list, 10), ", ", null, null, C11545j70.f49810i, 30));
        PS0.m5636c(sb.toString(), null);
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((C6618gH) it.next()).f45494a);
        }
        return hashSet;
    }

    /* renamed from: f */
    public static List m28733f(File file) {
        File[] listFiles = file.listFiles();
        ArrayList arrayList = null;
        if (listFiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    arrayList2.add(file2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                File file3 = (File) it.next();
                String name = file3.getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                long lastModified = file3.lastModified();
                Long valueOf = Long.valueOf(lastModified);
                if (lastModified <= 0) {
                    valueOf = null;
                }
                arrayList3.add(new C6618gH(name, valueOf, file3.length()));
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? C12994s00.f56619a : arrayList;
    }

    /* renamed from: d */
    public final void m28734d(File file, Set set) {
        C7665mH c7665mH = this.f43101b;
        try {
            List m28733f = m28733f(file);
            C7597lH.f51452a.getClass();
            if (C7597lH.m32189d(m28733f, set, c7665mH)) {
                return;
            }
            List m32191f = C7597lH.m32191f(m28733f, System.currentTimeMillis(), set, c7665mH);
            if (m32191f.isEmpty()) {
                return;
            }
            Iterator it = m32191f.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (new File(file, ((C6618gH) it.next()).f45494a).delete()) {
                    i++;
                }
            }
            Log.i("OneSignal", "FileLogStore: evicted " + i + IOUtils.DIR_SEPARATOR_UNIX + m32191f.size() + " over-cap record(s) in " + file.getPath() + ": " + AbstractC8207tz.m34802X0(AbstractC8207tz.m34820p1(m32191f, 10), ", ", null, null, C11056g70.f45381i, 30));
        } catch (Throwable th) {
            AbstractC6925S.m30769z("OneSignal", "FileLogStore: cap enforcement failed: " + th.getMessage());
        }
    }

    /* renamed from: e */
    public final File m28735e() {
        return new File(this.f43100a);
    }
}
