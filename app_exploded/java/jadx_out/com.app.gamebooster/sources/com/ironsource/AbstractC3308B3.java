package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.InterfaceC3615S5;
import com.ironsource.InterfaceC3617S7;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.B3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC3308B3 implements InterfaceC3599R7 {

    /* renamed from: O */
    static boolean f28058O;

    /* renamed from: A */
    private int[] f28059A;

    /* renamed from: B */
    private int[] f28060B;

    /* renamed from: C */
    private int[] f28061C;

    /* renamed from: G */
    int f28065G;

    /* renamed from: H */
    String f28066H;

    /* renamed from: I */
    String f28067I;

    /* renamed from: J */
    Set<Integer> f28068J;

    /* renamed from: K */
    private HandlerThreadC3580Q5 f28069K;

    /* renamed from: L */
    private C5366ua f28070L;

    /* renamed from: M */
    private C5184mf f28071M;

    /* renamed from: l */
    private boolean f28084l;

    /* renamed from: p */
    private C3596R4 f28088p;

    /* renamed from: q */
    private AbstractC4963e f28089q;

    /* renamed from: r */
    private ArrayList<C3526N5> f28090r;

    /* renamed from: t */
    private int f28092t;

    /* renamed from: u */
    private InterfaceC3744Z8 f28093u;

    /* renamed from: v */
    private Context f28094v;

    /* renamed from: z */
    private int[] f28098z;

    /* renamed from: a */
    final int f28073a = 1;

    /* renamed from: b */
    final int f28074b = 100;

    /* renamed from: c */
    final int f28075c = 5000;

    /* renamed from: d */
    final int f28076d = 90000;

    /* renamed from: e */
    final int f28077e = 1024;

    /* renamed from: f */
    final int f28078f = 5;

    /* renamed from: g */
    final String f28079g = "supersonic_sdk.db";

    /* renamed from: h */
    final String f28080h = IronSourceConstants.EVENTS_PROVIDER;

    /* renamed from: i */
    final String f28081i = "placement";

    /* renamed from: j */
    private final String f28082j = "abt";

    /* renamed from: k */
    private final String f28083k = C4933c7.f34722p1;

    /* renamed from: m */
    private boolean f28085m = false;

    /* renamed from: n */
    private boolean f28086n = false;

    /* renamed from: o */
    private int f28087o = -1;

    /* renamed from: s */
    private boolean f28091s = true;

    /* renamed from: w */
    private int f28095w = 100;

    /* renamed from: x */
    private int f28096x = 5000;

    /* renamed from: y */
    private int f28097y = 1;

    /* renamed from: D */
    private Map<String, String> f28062D = new HashMap();

    /* renamed from: E */
    private Map<String, String> f28063E = new HashMap();

    /* renamed from: F */
    private String f28064F = "";

    /* renamed from: N */
    private final Object f28072N = new Object();

    /* renamed from: com.ironsource.B3$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3308B3.this.m17718a();
        }
    }

    /* renamed from: com.ironsource.B3$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3526N5 f28100a;

        /* renamed from: b */
        final /* synthetic */ IronSource.EnumC5137a f28101b;

        public b(C3526N5 c3526n5, IronSource.EnumC5137a enumC5137a) {
            this.f28100a = c3526n5;
            this.f28101b = enumC5137a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28100a.m19106a("eventSessionId", AbstractC3308B3.this.f28093u.mo20350b());
            this.f28100a.m19106a("essn", Integer.valueOf(AbstractC3308B3.this.f28093u.mo20351c()));
            String m23025a = IronSourceUtils.m23025a(AbstractC3308B3.this.f28094v);
            if (AbstractC3308B3.this.mo17786g(this.f28100a)) {
                this.f28100a.m19106a("connectionType", m23025a);
            }
            if (AbstractC3308B3.m17749q(AbstractC3308B3.this, this.f28100a, m23025a)) {
                C3526N5 c3526n5 = this.f28100a;
                c3526n5.m19104a(AbstractC3308B3.this.m17727b(c3526n5));
            }
            String m22087d = C5066j4.m22087d(AbstractC3308B3.this.f28094v);
            if (m22087d != null) {
                this.f28100a.m19106a("rawConnectionType", m22087d);
            }
            int m17716a = AbstractC3308B3.this.m17716a(this.f28100a.m19108c(), this.f28101b);
            if (m17716a != e.NOT_SUPPORTED.m17794b()) {
                this.f28100a.m19106a("adUnit", Integer.valueOf(m17716a));
            }
            AbstractC3308B3.this.m17719a(this.f28100a, "reason");
            AbstractC3308B3.this.m17719a(this.f28100a, IronSourceConstants.EVENTS_EXT1);
            if (!AbstractC3308B3.this.f28063E.isEmpty()) {
                for (Map.Entry entry : AbstractC3308B3.this.f28063E.entrySet()) {
                    if (!this.f28100a.m19107b().has((String) entry.getKey()) && entry.getKey() != "eventId" && entry.getKey() != "timestamp") {
                        this.f28100a.m19106a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (AbstractC3308B3.this.m17741i(this.f28100a)) {
                if (AbstractC3308B3.this.mo17788h(this.f28100a) && !AbstractC3308B3.this.m17734e(this.f28100a)) {
                    this.f28100a.m19106a("sessionDepth", Integer.valueOf(AbstractC3308B3.this.mo17653c(this.f28100a)));
                }
                if (AbstractC3308B3.this.mo17658j(this.f28100a)) {
                    AbstractC3308B3.this.mo17657f(this.f28100a);
                }
                long mo20349a = AbstractC3308B3.this.f28093u.mo20349a();
                if (mo20349a > 0) {
                    this.f28100a.m19106a("firstSessionTimestamp", Long.valueOf(mo20349a));
                }
                IronLog.EVENT.verbose(this.f28100a.toString());
                AbstractC3308B3.this.f28090r.add(this.f28100a);
                AbstractC3308B3.this.f28092t++;
            }
            AbstractC3308B3 abstractC3308B3 = AbstractC3308B3.this;
            boolean m17722a = abstractC3308B3.m17725a(abstractC3308B3.f28060B) ? AbstractC3308B3.this.m17722a(this.f28100a.m19108c(), AbstractC3308B3.this.f28060B) : AbstractC3308B3.this.mo17655d(this.f28100a);
            AbstractC3308B3 abstractC3308B32 = AbstractC3308B3.this;
            if (!abstractC3308B32.f28085m && m17722a) {
                abstractC3308B32.f28085m = true;
            }
            if (abstractC3308B32.f28088p != null) {
                if (abstractC3308B32.m17738g()) {
                    AbstractC3308B3.this.m17736f();
                    return;
                }
                AbstractC3308B3 abstractC3308B33 = AbstractC3308B3.this;
                if (abstractC3308B33.m17730b((ArrayList<C3526N5>) abstractC3308B33.f28090r) || m17722a) {
                    AbstractC3308B3.this.m17718a();
                }
            }
        }
    }

    /* renamed from: com.ironsource.B3$c */
    public class c implements InterfaceC3617S7 {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m17790b(InterfaceC3617S7.a aVar) {
            try {
                if (aVar.m19578c()) {
                    AbstractC3308B3 abstractC3308B3 = AbstractC3308B3.this;
                    ArrayList<C3526N5> mo19445a = abstractC3308B3.f28088p.mo19445a(abstractC3308B3.f28067I);
                    AbstractC3308B3.this.f28092t = mo19445a.size() + AbstractC3308B3.this.f28090r.size();
                } else {
                    IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                    AbstractC3308B3.this.mo17767a(AbstractC3308B3.this.m17717a(aVar.m19577b(), aVar.m19576a()));
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
            m17792a(aVar.m19577b());
        }

        /* renamed from: a */
        public void m17792a(ArrayList<C3526N5> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error("clearData exception: " + e.getMessage());
                }
            }
        }

        @Override // com.ironsource.InterfaceC3617S7
        /* renamed from: a */
        public synchronized void mo17791a(InterfaceC3617S7.a aVar) {
            AbstractC3308B3.this.f28069K.m19380a(new RunnableC5411wh(0, this, aVar));
        }
    }

    /* renamed from: com.ironsource.B3$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3308B3.this.m17736f();
        }
    }

    /* renamed from: com.ironsource.B3$e */
    public enum e {
        NOT_SUPPORTED(-1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);


        /* renamed from: a */
        private int f28111a;

        e(int i) {
            this.f28111a = i;
        }

        /* renamed from: b */
        public int m17794b() {
            return this.f28111a;
        }
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ boolean m17749q(AbstractC3308B3 abstractC3308B3, C3526N5 c3526n5, String str) {
        return abstractC3308B3.m17723a(str, c3526n5);
    }

    /* renamed from: c */
    public abstract int mo17653c(C3526N5 c3526n5);

    /* renamed from: d */
    public abstract void mo17654d();

    /* renamed from: d */
    public abstract boolean mo17655d(C3526N5 c3526n5);

    /* renamed from: e */
    public abstract String mo17656e(int i);

    /* renamed from: f */
    public abstract void mo17657f(C3526N5 c3526n5);

    /* renamed from: j */
    public abstract boolean mo17658j(C3526N5 c3526n5);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized int m17727b(C3526N5 c3526n5) {
        return c3526n5.m19108c() + 90000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m17736f() {
        ArrayList<C3526N5> mo19445a;
        try {
            this.f28085m = false;
            ArrayList<C3526N5> arrayList = new ArrayList<>();
            try {
                synchronized (this.f28072N) {
                    mo19445a = this.f28088p.mo19445a(this.f28067I);
                    this.f28088p.mo19447b(this.f28067I);
                }
                InterfaceC3615S5.c cVar = new InterfaceC3615S5.c(new InterfaceC3615S5.a(mo19445a, this.f28090r), this.f28096x);
                this.f28088p.mo19446a(cVar.m19564a(), this.f28067I);
                arrayList.addAll(cVar.m19565b());
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                IronLog.INTERNAL.error("CombinedEventList exception: " + th.getMessage());
                arrayList.clear();
                arrayList.addAll(this.f28090r);
            }
            if (arrayList.size() > 0) {
                this.f28090r.clear();
                this.f28092t = 0;
                JSONObject m20346b = C3742Z6.m20342a().m20346b();
                try {
                    m17721a(m20346b);
                    String m17772b = m17772b();
                    if (!TextUtils.isEmpty(m17772b)) {
                        m20346b.put("abt", m17772b);
                    }
                    String m22931j = C5176p.m22887g().m22931j();
                    if (!TextUtils.isEmpty(m22931j)) {
                        m20346b.put(C4933c7.f34722p1, m22931j);
                    }
                    Map<String, String> m17778c = m17778c();
                    if (!m17778c.isEmpty()) {
                        for (Map.Entry<String, String> entry : m17778c.entrySet()) {
                            if (!m20346b.has(entry.getKey())) {
                                m20346b.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    JSONObject m20157a = new C3705X5().m20157a();
                    Iterator<String> keys = m20157a.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        m20346b.put(next, m20157a.get(next));
                    }
                } catch (Throwable th2) {
                    C3327C4.m17884d().m17887a(th2);
                    IronLog.INTERNAL.error("Exception while building the event general properties: " + th2.getMessage());
                }
                String mo17614a = this.f28089q.mo17614a(arrayList, m20346b);
                if (TextUtils.isEmpty(mo17614a)) {
                    IronLog.INTERNAL.error("Failed to parse events.");
                    return;
                }
                if (!f28058O && this.f28084l && m17724a(arrayList, EnumC3544O5.f29291b.m19232c())) {
                    IronLog.INTERNAL.verbose("events data: " + mo17614a);
                    f28058O = true;
                }
                if (this.f28086n) {
                    try {
                        mo17614a = Base64.encodeToString(C5091ka.m22204a(mo17614a, this.f28087o), 0);
                    } catch (Exception e2) {
                        C3327C4.m17884d().m17887a(e2);
                    }
                }
                C4904ag.f34521a.m21156b(new RunnableC3723Y5(new c(), mo17614a, this.f28089q.m21558b(), arrayList));
            }
        } catch (Throwable th3) {
            C3327C4.m17884d().m17887a(th3);
            IronLog.INTERNAL.error("Send event exception: " + th3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m17738g() {
        return (this.f28092t >= this.f28095w || this.f28085m) && this.f28084l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m17741i(C3526N5 c3526n5) {
        if (c3526n5 == null) {
            return false;
        }
        if (m17725a(this.f28098z)) {
            return !m17722a(c3526n5.m19108c(), this.f28098z);
        }
        if (m17725a(this.f28059A)) {
            return m17722a(c3526n5.m19108c(), this.f28059A);
        }
        return true;
    }

    /* renamed from: a */
    public synchronized void m17759a(Context context, C5366ua c5366ua) {
        String m23026a = IronSourceUtils.m23026a(context, this.f28067I, this.f28066H);
        this.f28066H = m23026a;
        m17729b(m23026a);
        this.f28089q.m21557a(IronSourceUtils.m23039b(context, this.f28067I, (String) null));
        this.f28088p = C3596R4.m19444a(context, "supersonic_sdk.db", 5);
        this.f28069K.m19380a(new a());
        this.f28098z = IronSourceUtils.m23054c(context, this.f28067I);
        this.f28059A = IronSourceUtils.m23048b(context, this.f28067I);
        this.f28060B = IronSourceUtils.m23060d(context, this.f28067I);
        this.f28061C = IronSourceUtils.m23036a(context, this.f28067I);
        this.f28070L = c5366ua;
        this.f28094v = context;
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: c */
    public void mo17781c(int[] iArr, Context context) {
        this.f28059A = iArr;
        IronSourceUtils.m23047b(context, this.f28067I, iArr);
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: d */
    public void mo17782d(int i) {
        if (i > 0) {
            this.f28096x = i;
        }
    }

    /* renamed from: e */
    public void m17784e() {
        this.f28090r = new ArrayList<>();
        this.f28092t = 0;
        this.f28089q = C3669V5.m19917a(this.f28066H, this.f28065G);
        HandlerThreadC3580Q5 handlerThreadC3580Q5 = new HandlerThreadC3580Q5(AbstractC0804Lz.m4595l(this.f28067I, "EventThread", new StringBuilder()));
        this.f28069K = handlerThreadC3580Q5;
        handlerThreadC3580Q5.start();
        this.f28069K.m19379a();
        this.f28093u = C4957dc.m21521o0().mo20261m();
        this.f28068J = new HashSet();
        mo17654d();
    }

    /* renamed from: h */
    public void m17787h() {
        this.f28069K.m19380a(new d());
    }

    /* renamed from: b */
    private void m17729b(String str) {
        AbstractC4963e abstractC4963e = this.f28089q;
        if (abstractC4963e == null || !abstractC4963e.mo17615c().equals(str)) {
            this.f28089q = C3669V5.m19917a(str, this.f28065G);
        }
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: d */
    public void mo17783d(int[] iArr, Context context) {
        this.f28061C = iArr;
        IronSourceUtils.m23032a(context, this.f28067I, iArr);
    }

    /* renamed from: g */
    public boolean mo17786g(C3526N5 c3526n5) {
        return (c3526n5.m19108c() == EnumC3544O5.f29300c.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29309d.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29354i.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29363j.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29372k.m19232c()) ? false : true;
    }

    /* renamed from: h */
    public boolean mo17788h(C3526N5 c3526n5) {
        return (c3526n5.m19108c() == EnumC3544O5.f29291b.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29163L.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29203Q.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29211R.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29219S.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29179N.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29300c.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29309d.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29354i.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29363j.m19232c() || c3526n5.m19108c() == EnumC3544O5.f29372k.m19232c()) ? false : true;
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: c */
    public void mo17779c(int i) {
        this.f28087o = i;
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: b */
    public void mo17773b(int i) {
        if (i > 0) {
            this.f28097y = i;
        }
    }

    /* renamed from: c */
    public void m17780c(boolean z) {
        this.f28084l = z;
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: b */
    public void mo17777b(int[] iArr, Context context) {
        this.f28098z = iArr;
        IronSourceUtils.m23052c(context, this.f28067I, iArr);
    }

    /* renamed from: c */
    public Map<String, String> m17778c() {
        return this.f28062D;
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: b */
    public void mo17774b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC4963e abstractC4963e = this.f28089q;
        if (abstractC4963e != null) {
            abstractC4963e.m21557a(str);
        }
        IronSourceUtils.m23065e(context, this.f28067I, str);
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: b */
    public void mo17776b(boolean z) {
        this.f28086n = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m17730b(ArrayList<C3526N5> arrayList) {
        return arrayList != null && arrayList.size() >= this.f28097y;
    }

    /* renamed from: a */
    public synchronized void m17762a(C5184mf c5184mf) {
        this.f28071M = c5184mf;
    }

    /* renamed from: b */
    public String m17772b() {
        return this.f28064F;
    }

    /* renamed from: a */
    private synchronized boolean m17723a(String str, C3526N5 c3526n5) {
        boolean contains;
        try {
            if (!str.equalsIgnoreCase("none")) {
                return false;
            }
            if (m17725a(this.f28061C)) {
                contains = m17722a(c3526n5.m19108c(), this.f28061C);
            } else {
                contains = this.f28068J.contains(Integer.valueOf(c3526n5.m19108c()));
            }
            return contains;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public void m17775b(Map<String, String> map) {
        this.f28063E.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m17734e(C3526N5 c3526n5) {
        JSONObject m19107b = c3526n5.m19107b();
        if (m19107b == null) {
            return false;
        }
        return m19107b.has("sessionDepth");
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: a */
    public synchronized void mo17760a(C3526N5 c3526n5) {
        m17761a(c3526n5, (IronSource.EnumC5137a) null);
    }

    /* renamed from: a */
    public synchronized void m17761a(C3526N5 c3526n5, IronSource.EnumC5137a enumC5137a) {
        if (c3526n5 != null) {
            if (this.f28091s) {
                this.f28069K.m19380a(new b(c3526n5, enumC5137a));
            }
        }
    }

    /* renamed from: a */
    private boolean m17724a(ArrayList<C3526N5> arrayList, int i) {
        Iterator<C3526N5> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().m19108c() == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<C3526N5> m17717a(ArrayList<C3526N5> arrayList, String str) {
        String m17757a = m17757a(str, 1024);
        Iterator<C3526N5> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m19105a(m17757a);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void mo17767a(ArrayList<C3526N5> arrayList) {
        if (arrayList != null) {
            synchronized (this.f28072N) {
                this.f28088p.mo19446a(arrayList, this.f28067I);
                this.f28092t = this.f28088p.mo19445a(this.f28067I).size() + this.f28090r.size();
            }
        }
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: a */
    public void mo17758a(int i) {
        if (i > 0) {
            this.f28095w = i;
        }
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: a */
    public void mo17771a(int[] iArr, Context context) {
        this.f28060B = iArr;
        IronSourceUtils.m23059d(context, this.f28067I, iArr);
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: a */
    public void mo17766a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f28066H = str;
        IronSourceUtils.m23058d(context, this.f28067I, str);
        m17729b(str);
    }

    @Override // com.ironsource.InterfaceC3599R7
    /* renamed from: a */
    public void mo17770a(boolean z) {
        this.f28091s = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17718a() {
        synchronized (this.f28072N) {
            this.f28088p.mo19446a(this.f28090r, this.f28067I);
            this.f28090r.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m17725a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m17722a(int i, int[] iArr) {
        if (m17725a(iArr)) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m17721a(JSONObject jSONObject) {
        try {
            C5366ua c5366ua = this.f28070L;
            if (c5366ua != null) {
                if (c5366ua.m24378a() > 0) {
                    jSONObject.put(C5366ua.f37982m, this.f28070L.m24378a());
                }
                if (!TextUtils.isEmpty(this.f28070L.m24385b())) {
                    jSONObject.put(C5366ua.f37983n, this.f28070L.m24385b());
                }
                if (this.f28070L.m24388e() > 0) {
                    jSONObject.put("lvl", this.f28070L.m24388e());
                }
                if (this.f28070L.m24387d() != null) {
                    jSONObject.put(C5366ua.f37985p, this.f28070L.m24387d().get());
                }
                if (this.f28070L.m24386c() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    jSONObject.put(C5366ua.f37986q, this.f28070L.m24386c());
                }
                if (this.f28070L.m24391h() > 0) {
                    jSONObject.put(C5366ua.f37987r, this.f28070L.m24391h());
                }
            }
            C5184mf c5184mf = this.f28071M;
            if (c5184mf != null) {
                String m23077b = c5184mf.m23077b();
                if (!TextUtils.isEmpty(m23077b)) {
                    jSONObject.put("segmentId", m23077b);
                }
                JSONObject m23076a = this.f28071M.m23076a();
                Iterator<String> keys = m23076a.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, m23076a.get(next));
                }
            }
        } catch (JSONException e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    /* renamed from: f */
    public int m17785f(int i) {
        return m17716a(i, (IronSource.EnumC5137a) null);
    }

    /* renamed from: a */
    public void m17765a(String str) {
        this.f28064F = str;
    }

    /* renamed from: a */
    public void m17768a(Map<String, String> map) {
        this.f28062D.putAll(map);
    }

    /* renamed from: a */
    public void m17769a(Map<String, Object> map, int i, String str) {
        map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        map.put(IronSourceConstants.AUCTION_FALLBACK, str);
    }

    /* renamed from: a */
    private void m17720a(C3526N5 c3526n5, String str, int i) {
        JSONObject m19107b = c3526n5.m19107b();
        if (m19107b == null || !m19107b.has(str)) {
            return;
        }
        try {
            c3526n5.m19106a(str, m17757a(m19107b.optString(str, null), i));
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    /* renamed from: a */
    public String m17757a(String str, int i) {
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17719a(C3526N5 c3526n5, String str) {
        m17720a(c3526n5, str, 1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m17716a(int i, IronSource.EnumC5137a enumC5137a) {
        int m17794b = e.NOT_SUPPORTED.m17794b();
        if (enumC5137a != IronSource.EnumC5137a.REWARDED_VIDEO && ((i < 1000 || i >= 2000) && (i < 91000 || i >= 92000))) {
            if (enumC5137a != IronSource.EnumC5137a.INTERSTITIAL && ((i < 2000 || i >= 3000) && (i < 92000 || i >= 93000))) {
                if (enumC5137a == IronSource.EnumC5137a.BANNER || ((i >= 3000 && i < 4000) || (i >= 93000 && i < 94000))) {
                    return e.BANNER.m17794b();
                }
                return (enumC5137a == IronSource.EnumC5137a.NATIVE_AD || (i >= 4000 && i < 5000) || (i >= 94000 && i < 95000)) ? e.NATIVE_AD.m17794b() : m17794b;
            }
            return e.INTERSTITIAL.m17794b();
        }
        return e.REWARDED_VIDEO.m17794b();
    }

    /* renamed from: a */
    public void m17763a(C5366ua c5366ua) {
        this.f28070L = c5366ua;
    }

    /* renamed from: a */
    public void m17764a(Runnable runnable) {
        this.f28069K.m19380a(runnable);
    }
}
