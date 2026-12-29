package com.vungle.ads.internal.session;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6039f4;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12994s00;
import p000.C14084yj1;
import p000.CallableC7767nr;
import p000.GF0;
import p000.IF1;
import p000.JF1;
import p000.RunnableC10212ax2;
import p000.RunnableC11336hr2;

/* renamed from: com.vungle.ads.internal.session.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6259b {

    /* renamed from: f */
    public static final AbstractC13190tB0 f42527f = AbstractC12586pY0.m33275c(C6258a.f42526a);

    /* renamed from: a */
    public final String f42528a;

    /* renamed from: b */
    public final InterfaceC5931a f42529b;

    /* renamed from: c */
    public File f42530c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f42531d;

    /* renamed from: e */
    public boolean f42532e;

    public C6259b(Context context, String str, InterfaceC5931a interfaceC5931a, PathProvider pathProvider) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "sessionId");
        AbstractC10379bz0.m10865q(interfaceC5931a, "executors");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f42528a = str;
        this.f42529b = interfaceC5931a;
        this.f42530c = pathProvider.m28492b();
        this.f42531d = new CopyOnWriteArrayList();
        boolean z = true;
        if (!this.f42530c.exists()) {
            try {
                m34972o = Boolean.valueOf(this.f42530c.createNewFile());
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Fail to create unclosed ad file: ");
                m17298a.append(m31478a.getMessage());
                AbstractC6363v.m28588b("UnclosedAdDetector", m17298a.toString());
            }
            z = true ^ (m34972o instanceof C11411iI1);
        }
        this.f42532e = z;
    }

    /* renamed from: a */
    public final void m28327a(C6039f4 c6039f4) {
        AbstractC10379bz0.m10865q(c6039f4, "ad");
        if (this.f42532e) {
            c6039f4.m27898a(this.f42528a);
            this.f42531d.add(c6039f4);
            m28328a(this.f42531d);
        }
    }

    /* renamed from: b */
    public final void m28330b(C6039f4 c6039f4) {
        AbstractC10379bz0.m10865q(c6039f4, "ad");
        if (this.f42532e && this.f42531d.contains(c6039f4)) {
            this.f42531d.remove(c6039f4);
            m28328a(this.f42531d);
        }
    }

    /* renamed from: a */
    public final List m28326a() {
        if (!this.f42532e) {
            return C12994s00.f56619a;
        }
        return (List) new FutureC5932b(((C5934d) this.f42529b).m27773c().submit(new CallableC7767nr(this.f42530c, 9))).get(1000L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public final ArrayList m28329b() {
        ArrayList arrayList = new ArrayList();
        if (!this.f42532e) {
            return arrayList;
        }
        List m28326a = m28326a();
        if (m28326a != null) {
            arrayList.addAll(m28326a);
        }
        ((C5934d) this.f42529b).f41791a.execute(new RunnableC10212ax2(this.f42530c, 0));
        return arrayList;
    }

    /* renamed from: b */
    public static final void m28325b(File file) {
        AbstractC10379bz0.m10865q(file, "$fileToDelete");
        try {
            AbstractC6357p.m28548b(file);
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Fail to delete file ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28588b("UnclosedAdDetector", m17298a.toString());
        }
    }

    /* renamed from: a */
    public static final List m28323a(File file) {
        AbstractC10379bz0.m10865q(file, "$fileToRead");
        try {
            String m28550d = AbstractC6357p.m28550d(file);
            if (m28550d != null && m28550d.length() != 0) {
                AbstractC13190tB0 abstractC13190tB0 = f42527f;
                C14084yj1 c14084yj1 = abstractC13190tB0.f57602b;
                GF0 gf0 = GF0.f4863c;
                GF0 m29876I = AbstractC11188gw2.m29876I(IF1.m3439d(C6039f4.class));
                JF1 jf1 = IF1.f6249a;
                return (List) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(c14084yj1, jf1.mo3778l(jf1.mo3768b(List.class), Collections.singletonList(m29876I), false)), m28550d);
            }
            return new ArrayList();
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Fail to read unclosed ad file ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28588b("UnclosedAdDetector", m17298a.toString());
            return new ArrayList();
        }
    }

    /* renamed from: a */
    public final void m28328a(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (this.f42532e) {
            try {
                AbstractC13190tB0 abstractC13190tB0 = f42527f;
                C14084yj1 c14084yj1 = abstractC13190tB0.f57602b;
                GF0 gf0 = GF0.f4863c;
                GF0 m29876I = AbstractC11188gw2.m29876I(IF1.m3439d(C6039f4.class));
                JF1 jf1 = IF1.f6249a;
                String m34609c = abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(c14084yj1, jf1.mo3778l(jf1.mo3768b(List.class), Collections.singletonList(m29876I), false)), copyOnWriteArrayList);
                ((C5934d) this.f42529b).m27773c().execute(new RunnableC11336hr2(15, this.f42530c, m34609c));
            } catch (Throwable th) {
                boolean z = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Fail to write unclosed ad file ");
                m17298a.append(th.getMessage());
                AbstractC6363v.m28588b("UnclosedAdDetector", m17298a.toString());
            }
        }
    }

    /* renamed from: a */
    public static final void m28324a(File file, String str) {
        AbstractC10379bz0.m10865q(file, "$fileToWrite");
        AbstractC10379bz0.m10865q(str, "$jsonContent");
        AbstractC6357p.m28545a(file, str);
    }
}
