package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2590g7;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.GD0;

/* renamed from: com.applovin.impl.e7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2570e7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f24036a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f24037b;

    /* renamed from: c */
    private final List f24038c = new ArrayList();

    /* renamed from: d */
    private final List f24039d = new ArrayList();

    /* renamed from: e */
    private final List f24040e = new ArrayList();

    /* renamed from: f */
    private final List f24041f = new ArrayList();

    /* renamed from: g */
    private final List f24042g = new ArrayList();

    /* renamed from: com.applovin.impl.e7$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return e.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? AbstractActivityC2570e7.this.m12162c() : AbstractActivityC2570e7.this.m12156a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? d.values().length : c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? new C2502a5("IAB TCF Parameters") : new C2502a5("CMP CONFIGURATION");
        }
    }

    /* renamed from: com.applovin.impl.e7$b */
    public class b implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2580f7 f24044a;

        /* renamed from: b */
        final /* synthetic */ C2782l f24045b;

        /* renamed from: com.applovin.impl.e7$b$a */
        public class a implements AbstractC2552d.b {

            /* renamed from: a */
            final /* synthetic */ String f24047a;

            /* renamed from: b */
            final /* synthetic */ String f24048b;

            public a(String str, String str2) {
                this.f24047a = str;
                this.f24048b = str2;
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                maxDebuggerTcfStringActivity.initialize(this.f24047a, this.f24048b, b.this.f24045b);
            }
        }

        /* renamed from: com.applovin.impl.e7$b$b, reason: collision with other inner class name */
        public class C8610b implements AbstractC2552d.b {
            public C8610b() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerCmpNetworksListActivity maxDebuggerCmpNetworksListActivity) {
                maxDebuggerCmpNetworksListActivity.initialize(AbstractActivityC2570e7.this.f24040e, AbstractActivityC2570e7.this.f24041f, AbstractActivityC2570e7.this.f24038c, AbstractActivityC2570e7.this.f24039d, AbstractActivityC2570e7.this.f24042g, b.this.f24045b);
            }
        }

        public b(SharedPreferencesOnSharedPreferenceChangeListenerC2580f7 sharedPreferencesOnSharedPreferenceChangeListenerC2580f7, C2782l c2782l) {
            this.f24044a = sharedPreferencesOnSharedPreferenceChangeListenerC2580f7;
            this.f24045b = c2782l;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            String m12152a;
            String m12294c;
            if (c2692n2.m13507b() != e.IAB_TCF_PARAMETERS.ordinal()) {
                if (c2692n2.m13506a() == c.CONFIGURED_NETWORKS.ordinal()) {
                    AbstractC2552d.m12027a(AbstractActivityC2570e7.this, MaxDebuggerCmpNetworksListActivity.class, this.f24045b.m14679e(), new C8610b());
                    return;
                } else {
                    AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2570e7.this);
                    return;
                }
            }
            if (c2692n2.m13506a() == d.TC_STRING.ordinal()) {
                m12152a = C2568e5.f24030x.m12152a();
                m12294c = this.f24044a.m12301j();
            } else {
                m12152a = C2568e5.f24031y.m12152a();
                m12294c = this.f24044a.m12294c();
            }
            AbstractC2552d.m12027a(AbstractActivityC2570e7.this, MaxDebuggerTcfStringActivity.class, this.f24045b.m14679e(), new a(m12152a, m12294c));
        }
    }

    /* renamed from: com.applovin.impl.e7$c */
    public enum c {
        CMP_SDK_ID,
        CMP_SDK_VERSION,
        INSTRUCTIONS,
        CONFIGURED_NETWORKS
    }

    /* renamed from: com.applovin.impl.e7$d */
    public enum d {
        GDPR_APPLIES,
        TC_STRING,
        AC_STRING
    }

    /* renamed from: com.applovin.impl.e7$e */
    public enum e {
        IAB_TCF_PARAMETERS,
        CMP_CONFIGURATION
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24036a;
    }

    public void initialize(List<C2590g7> list, C2782l c2782l) {
        this.f24036a = c2782l;
        SharedPreferencesOnSharedPreferenceChangeListenerC2580f7 m14708t0 = c2782l.m14708t0();
        m12159a(list);
        a aVar = new a(this);
        this.f24037b = aVar;
        aVar.m15490a(new b(m14708t0, c2782l));
        this.f24037b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(C2912R.id.listView)).setAdapter((ListAdapter) this.f24037b);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC2841w2 abstractViewOnClickListenerC2841w2 = this.f24037b;
        if (abstractViewOnClickListenerC2841w2 != null) {
            abstractViewOnClickListenerC2841w2.m15490a((AbstractViewOnClickListenerC2841w2.a) null);
        }
    }

    /* renamed from: a */
    private void m12159a(List list) {
        boolean m12292b = this.f24036a.m14708t0().m12292b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2590g7 c2590g7 = (C2590g7) it.next();
            if (c2590g7.m12435f() == C2590g7.a.TCF_VENDOR) {
                if (Boolean.TRUE.equals(c2590g7.m12429a())) {
                    m12158a(c2590g7, this.f24038c);
                } else {
                    m12158a(c2590g7, this.f24040e);
                }
            } else if (c2590g7.m12435f() != C2590g7.a.ATP_NETWORK) {
                this.f24042g.add(c2590g7);
            } else if (!m12292b) {
                this.f24042g.add(c2590g7);
            } else if (Boolean.TRUE.equals(c2590g7.m12429a())) {
                m12158a(c2590g7, this.f24039d);
            } else {
                m12158a(c2590g7, this.f24041f);
            }
        }
    }

    /* renamed from: b */
    private C2832v2 m12160b() {
        C2832v2.b m15445a;
        String m12152a = C2568e5.f24027u.m12152a();
        Integer m12297e = this.f24036a.m14708t0().m12297e();
        if (StringUtils.isValidString(this.f24036a.m14708t0().m12296d())) {
            m15445a = C2832v2.m15431a(C2832v2.c.RIGHT_DETAIL);
        } else {
            C2832v2.b m15449b = C2832v2.m15431a(C2832v2.c.DETAIL).m15449b("Unknown CMP SDK ID");
            m15445a = m15449b.m15444a("Your integrated CMP might not be Google-certified. " + ("SharedPreferences value for key " + m12152a + " is " + m12297e + ".") + "\n\nIf you use Google AdMob or Google Ad Manager, make sure that the integrated CMP is included in the list of Google-certified CMPs at: https://support.google.com/admob/answer/13554116").m15441a(C2912R.drawable.applovin_ic_warning).m15447b(getColor(C2912R.color.applovin_sdk_warningColor)).m15445a(true);
        }
        m15445a.m15454d(m12152a);
        m15445a.m15452c(m12297e != null ? m12297e.toString() : "No value set");
        m15445a.m15451c(m12297e != null ? -16777216 : -65536);
        return m15445a.m15446a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public List m12162c() {
        ArrayList arrayList = new ArrayList(d.values().length);
        Integer m12299g = this.f24036a.m14708t0().m12299g();
        String m12301j = this.f24036a.m14708t0().m12301j();
        String m12294c = this.f24036a.m14708t0().m12294c();
        arrayList.add(m12154a(C2568e5.f24029w.m12152a(), m12299g));
        arrayList.add(m12155a(C2568e5.f24030x.m12152a(), m12301j, !AbstractC2610i7.m12660b(m12301j)));
        arrayList.add(m12155a(C2568e5.f24031y.m12152a(), m12294c, false));
        return arrayList;
    }

    /* renamed from: a */
    private void m12158a(C2590g7 c2590g7, List list) {
        if (c2590g7.m12433d() != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (c2590g7.m12433d().equals(((C2590g7) it.next()).m12433d())) {
                    return;
                }
            }
        }
        list.add(c2590g7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List m12156a() {
        String str;
        ArrayList arrayList = new ArrayList(c.values().length);
        int size = this.f24041f.size() + this.f24040e.size();
        arrayList.add(m12160b());
        arrayList.add(m12154a(C2568e5.f24028v.m12152a(), this.f24036a.m14708t0().m12298f()));
        arrayList.add(C2832v2.m15431a(C2832v2.c.DETAIL).m15454d("To check which networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").m15446a());
        C2832v2.b m15454d = C2832v2.m15431a(C2832v2.c.RIGHT_DETAIL).m15454d("Configured CMP Networks");
        if (size > 0) {
            str = GD0.m2526h(size, "Missing ", " network(s)");
        } else {
            str = "";
        }
        arrayList.add(m15454d.m15452c(str).m15451c(size > 0 ? -65536 : -16777216).m15442a(this).m15445a(true).m15446a());
        return arrayList;
    }

    /* renamed from: a */
    private C2832v2 m12154a(String str, Integer num) {
        return C2832v2.m15431a(C2832v2.c.RIGHT_DETAIL).m15454d(str).m15452c(num != null ? num.toString() : "No value set").m15451c(num != null ? -16777216 : -65536).m15446a();
    }

    /* renamed from: a */
    private C2832v2 m12155a(String str, String str2, boolean z) {
        boolean isValidString = StringUtils.isValidString(str2);
        if (isValidString && str2.length() > 35) {
            str2 = str2.substring(0, 35) + "...";
        }
        C2832v2.b m15454d = C2832v2.m15431a(C2832v2.c.DETAIL).m15454d(str);
        if (!isValidString) {
            str2 = "No value set";
        }
        C2832v2.b m15445a = m15454d.m15452c(str2).m15451c(z ? -65536 : -16777216).m15445a(isValidString);
        if (isValidString) {
            m15445a.m15442a(this);
        }
        return m15445a.m15446a();
    }
}
