package com.iab.omid.library.vungle.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3242c;
import com.iab.omid.library.vungle.internal.C3250k;
import com.iab.omid.library.vungle.processor.C3255b;
import com.iab.omid.library.vungle.processor.InterfaceC3254a;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3266f;
import com.iab.omid.library.vungle.utils.C3268h;
import com.iab.omid.library.vungle.walking.C3273a;
import com.iab.omid.library.vungle.walking.async.C3276c;
import com.iab.omid.library.vungle.weakreference.C3282a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class TreeWalker implements InterfaceC3254a.a {

    /* renamed from: i */
    private static TreeWalker f27895i = new TreeWalker();

    /* renamed from: j */
    private static Handler f27896j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f27897k = null;

    /* renamed from: l */
    private static final Runnable f27898l = new RunnableC3271b();

    /* renamed from: m */
    private static final Runnable f27899m = new RunnableC3272c();

    /* renamed from: b */
    private int f27901b;

    /* renamed from: h */
    private long f27907h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f27900a = new ArrayList();

    /* renamed from: c */
    private boolean f27902c = false;

    /* renamed from: d */
    private final List<C3282a> f27903d = new ArrayList();

    /* renamed from: f */
    private C3273a f27905f = new C3273a();

    /* renamed from: e */
    private C3255b f27904e = new C3255b();

    /* renamed from: g */
    private C3280b f27906g = new C3280b(new C3276c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i, long j);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i, long j);
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$a */
    public class RunnableC3270a implements Runnable {
        public RunnableC3270a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f27906g.m17474b();
        }
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$b */
    public class RunnableC3271b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m17436l();
        }
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$c */
    public class RunnableC3272c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f27897k != null) {
                TreeWalker.f27897k.post(TreeWalker.f27898l);
                TreeWalker.f27897k.postDelayed(TreeWalker.f27899m, 200L);
            }
        }
    }

    /* renamed from: d */
    private void m17432d() {
        m17424a(C3266f.m17398b() - this.f27907h);
    }

    /* renamed from: e */
    private void m17433e() {
        this.f27901b = 0;
        this.f27903d.clear();
        this.f27902c = false;
        Iterator<C3220a> it = C3242c.m17233c().m17234a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m17166g()) {
                this.f27902c = true;
                break;
            }
        }
        this.f27907h = C3266f.m17398b();
    }

    public static TreeWalker getInstance() {
        return f27895i;
    }

    /* renamed from: i */
    private void m17434i() {
        if (f27897k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f27897k = handler;
            handler.post(f27898l);
            f27897k.postDelayed(f27899m, 200L);
        }
    }

    /* renamed from: k */
    private void m17435k() {
        Handler handler = f27897k;
        if (handler != null) {
            handler.removeCallbacks(f27899m);
            f27897k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m17436l() {
        m17433e();
        m17437f();
        m17432d();
        C3250k.m17294b().m17295a();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f27900a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f27900a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    public void m17437f() {
        TreeWalker treeWalker;
        this.f27905f.m17455e();
        long m17398b = C3266f.m17398b();
        InterfaceC3254a m17306a = this.f27904e.m17306a();
        if (this.f27905f.m17449b().size() > 0) {
            Iterator<String> it = this.f27905f.m17449b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo17303a = m17306a.mo17303a(null);
                m17426a(next, this.f27905f.m17445a(next), mo17303a);
                C3263c.m17382c(mo17303a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f27906g.m17473a(mo17303a, hashSet, m17398b);
            }
        }
        if (this.f27905f.m17451c().size() > 0) {
            JSONObject mo17303a2 = m17306a.mo17303a(null);
            treeWalker = this;
            treeWalker.m17425a(null, m17306a, mo17303a2, EnumC3281c.PARENT_VIEW, false);
            C3263c.m17382c(mo17303a2);
            treeWalker.f27906g.m17475b(mo17303a2, treeWalker.f27905f.m17451c(), m17398b);
            if (treeWalker.f27902c) {
                Iterator<C3220a> it2 = C3242c.m17233c().m17234a().iterator();
                while (it2.hasNext()) {
                    it2.next().m17160a(treeWalker.f27903d);
                }
            }
        } else {
            treeWalker = this;
            treeWalker.f27906g.m17474b();
        }
        treeWalker.f27905f.m17446a();
    }

    /* renamed from: g */
    public void m17438g() {
        m17435k();
    }

    /* renamed from: h */
    public void m17439h() {
        m17434i();
    }

    /* renamed from: j */
    public void m17440j() {
        m17438g();
        this.f27900a.clear();
        f27896j.post(new RunnableC3270a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f27900a.contains(treeWalkerTimeLogger)) {
            this.f27900a.remove(treeWalkerTimeLogger);
        }
    }

    /* renamed from: a */
    private void m17424a(long j) {
        if (this.f27900a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f27900a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f27901b, TimeUnit.NANOSECONDS.toMillis(j));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f27901b, j);
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m17430b(View view, JSONObject jSONObject) {
        String m17450c = this.f27905f.m17450c(view);
        if (m17450c == null) {
            return false;
        }
        C3263c.m17370a(jSONObject, m17450c);
        C3263c.m17369a(jSONObject, Boolean.valueOf(this.f27905f.m17456e(view)));
        C3263c.m17378b(jSONObject, Boolean.valueOf(this.f27905f.m17452c(m17450c)));
        this.f27905f.m17454d();
        return true;
    }

    /* renamed from: a */
    private void m17425a(View view, InterfaceC3254a interfaceC3254a, JSONObject jSONObject, EnumC3281c enumC3281c, boolean z) {
        interfaceC3254a.mo17304a(view, jSONObject, this, enumC3281c == EnumC3281c.PARENT_VIEW, z);
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC3254a.a
    /* renamed from: a */
    public void mo17305a(View view, InterfaceC3254a interfaceC3254a, JSONObject jSONObject, boolean z) {
        EnumC3281c m17453d;
        TreeWalker treeWalker;
        if (C3268h.m17418f(view) && (m17453d = this.f27905f.m17453d(view)) != EnumC3281c.UNDERLYING_VIEW) {
            JSONObject mo17303a = interfaceC3254a.mo17303a(view);
            C3263c.m17372a(jSONObject, mo17303a);
            if (m17430b(view, mo17303a)) {
                treeWalker = this;
            } else {
                boolean z2 = z || m17427a(view, mo17303a);
                if (this.f27902c && m17453d == EnumC3281c.OBSTRUCTION_VIEW && !z2) {
                    this.f27903d.add(new C3282a(view));
                }
                treeWalker = this;
                treeWalker.m17425a(view, interfaceC3254a, mo17303a, m17453d, z2);
            }
            treeWalker.f27901b++;
        }
    }

    /* renamed from: a */
    private void m17426a(String str, View view, JSONObject jSONObject) {
        InterfaceC3254a m17307b = this.f27904e.m17307b();
        String m17448b = this.f27905f.m17448b(str);
        if (m17448b != null) {
            JSONObject mo17303a = m17307b.mo17303a(view);
            C3263c.m17370a(mo17303a, str);
            C3263c.m17379b(mo17303a, m17448b);
            C3263c.m17372a(jSONObject, mo17303a);
        }
    }

    /* renamed from: a */
    private boolean m17427a(View view, JSONObject jSONObject) {
        C3273a.a m17447b = this.f27905f.m17447b(view);
        if (m17447b == null) {
            return false;
        }
        C3263c.m17368a(jSONObject, m17447b);
        return true;
    }
}
