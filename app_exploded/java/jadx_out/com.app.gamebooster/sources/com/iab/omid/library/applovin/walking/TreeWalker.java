package com.iab.omid.library.applovin.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3173c;
import com.iab.omid.library.applovin.internal.C3181k;
import com.iab.omid.library.applovin.processor.C3185b;
import com.iab.omid.library.applovin.processor.InterfaceC3184a;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3196f;
import com.iab.omid.library.applovin.utils.C3198h;
import com.iab.omid.library.applovin.walking.C3203a;
import com.iab.omid.library.applovin.walking.async.C3206c;
import com.iab.omid.library.applovin.weakreference.C3212a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class TreeWalker implements InterfaceC3184a.a {

    /* renamed from: i */
    private static TreeWalker f27723i = new TreeWalker();

    /* renamed from: j */
    private static Handler f27724j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f27725k = null;

    /* renamed from: l */
    private static final Runnable f27726l = new RunnableC3201b();

    /* renamed from: m */
    private static final Runnable f27727m = new RunnableC3202c();

    /* renamed from: b */
    private int f27729b;

    /* renamed from: h */
    private long f27735h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f27728a = new ArrayList();

    /* renamed from: c */
    private boolean f27730c = false;

    /* renamed from: d */
    private final List<C3212a> f27731d = new ArrayList();

    /* renamed from: f */
    private C3203a f27733f = new C3203a();

    /* renamed from: e */
    private C3185b f27732e = new C3185b();

    /* renamed from: g */
    private C3210b f27734g = new C3210b(new C3206c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i, long j);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i, long j);
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$a */
    public class RunnableC3200a implements Runnable {
        public RunnableC3200a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f27734g.m17149b();
        }
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$b */
    public class RunnableC3201b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m17111l();
        }
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$c */
    public class RunnableC3202c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f27725k != null) {
                TreeWalker.f27725k.post(TreeWalker.f27726l);
                TreeWalker.f27725k.postDelayed(TreeWalker.f27727m, 200L);
            }
        }
    }

    /* renamed from: d */
    private void m17107d() {
        m17099a(C3196f.m17073b() - this.f27735h);
    }

    /* renamed from: e */
    private void m17108e() {
        this.f27729b = 0;
        this.f27731d.clear();
        this.f27730c = false;
        Iterator<C3152a> it = C3173c.m16920c().m16921a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m16854g()) {
                this.f27730c = true;
                break;
            }
        }
        this.f27735h = C3196f.m17073b();
    }

    public static TreeWalker getInstance() {
        return f27723i;
    }

    /* renamed from: i */
    private void m17109i() {
        if (f27725k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f27725k = handler;
            handler.post(f27726l);
            f27725k.postDelayed(f27727m, 200L);
        }
    }

    /* renamed from: k */
    private void m17110k() {
        Handler handler = f27725k;
        if (handler != null) {
            handler.removeCallbacks(f27727m);
            f27725k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m17111l() {
        m17108e();
        m17112f();
        m17107d();
        C3181k.m16979b().m16980a();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f27728a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f27728a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    public void m17112f() {
        TreeWalker treeWalker;
        this.f27733f.m17130e();
        long m17073b = C3196f.m17073b();
        InterfaceC3184a m16990a = this.f27732e.m16990a();
        if (this.f27733f.m17124b().size() > 0) {
            Iterator<String> it = this.f27733f.m17124b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo16987a = m16990a.mo16987a(null);
                m17101a(next, this.f27733f.m17120a(next), mo16987a);
                C3193c.m17058c(mo16987a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f27734g.m17148a(mo16987a, hashSet, m17073b);
            }
        }
        if (this.f27733f.m17126c().size() > 0) {
            JSONObject mo16987a2 = m16990a.mo16987a(null);
            treeWalker = this;
            treeWalker.m17100a(null, m16990a, mo16987a2, EnumC3211c.PARENT_VIEW, false);
            C3193c.m17058c(mo16987a2);
            treeWalker.f27734g.m17150b(mo16987a2, treeWalker.f27733f.m17126c(), m17073b);
            if (treeWalker.f27730c) {
                Iterator<C3152a> it2 = C3173c.m16920c().m16921a().iterator();
                while (it2.hasNext()) {
                    it2.next().m16848a(treeWalker.f27731d);
                }
            }
        } else {
            treeWalker = this;
            treeWalker.f27734g.m17149b();
        }
        treeWalker.f27733f.m17121a();
    }

    /* renamed from: g */
    public void m17113g() {
        m17110k();
    }

    /* renamed from: h */
    public void m17114h() {
        m17109i();
    }

    /* renamed from: j */
    public void m17115j() {
        m17113g();
        this.f27728a.clear();
        f27724j.post(new RunnableC3200a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f27728a.contains(treeWalkerTimeLogger)) {
            this.f27728a.remove(treeWalkerTimeLogger);
        }
    }

    /* renamed from: a */
    private void m17099a(long j) {
        if (this.f27728a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f27728a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f27729b, TimeUnit.NANOSECONDS.toMillis(j));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f27729b, j);
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m17105b(View view, JSONObject jSONObject) {
        String m17125c = this.f27733f.m17125c(view);
        if (m17125c == null) {
            return false;
        }
        C3193c.m17049a(jSONObject, m17125c);
        C3193c.m17048a(jSONObject, Boolean.valueOf(this.f27733f.m17131e(view)));
        C3193c.m17055b(jSONObject, Boolean.valueOf(this.f27733f.m17127c(m17125c)));
        this.f27733f.m17129d();
        return true;
    }

    /* renamed from: a */
    private void m17100a(View view, InterfaceC3184a interfaceC3184a, JSONObject jSONObject, EnumC3211c enumC3211c, boolean z) {
        interfaceC3184a.mo16988a(view, jSONObject, this, enumC3211c == EnumC3211c.PARENT_VIEW, z);
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC3184a.a
    /* renamed from: a */
    public void mo16989a(View view, InterfaceC3184a interfaceC3184a, JSONObject jSONObject, boolean z) {
        EnumC3211c m17128d;
        TreeWalker treeWalker;
        if (C3198h.m17093f(view) && (m17128d = this.f27733f.m17128d(view)) != EnumC3211c.UNDERLYING_VIEW) {
            JSONObject mo16987a = interfaceC3184a.mo16987a(view);
            C3193c.m17051a(jSONObject, mo16987a);
            if (m17105b(view, mo16987a)) {
                treeWalker = this;
            } else {
                boolean z2 = z || m17102a(view, mo16987a);
                if (this.f27730c && m17128d == EnumC3211c.OBSTRUCTION_VIEW && !z2) {
                    this.f27731d.add(new C3212a(view));
                }
                treeWalker = this;
                treeWalker.m17100a(view, interfaceC3184a, mo16987a, m17128d, z2);
            }
            treeWalker.f27729b++;
        }
    }

    /* renamed from: a */
    private void m17101a(String str, View view, JSONObject jSONObject) {
        InterfaceC3184a m16991b = this.f27732e.m16991b();
        String m17123b = this.f27733f.m17123b(str);
        if (m17123b != null) {
            JSONObject mo16987a = m16991b.mo16987a(view);
            C3193c.m17049a(mo16987a, str);
            C3193c.m17056b(mo16987a, m17123b);
            C3193c.m17051a(jSONObject, mo16987a);
        }
    }

    /* renamed from: a */
    private boolean m17102a(View view, JSONObject jSONObject) {
        C3203a.a m17122b = this.f27733f.m17122b(view);
        if (m17122b == null) {
            return false;
        }
        C3193c.m17047a(jSONObject, m17122b);
        return true;
    }
}
