package com.applovin.impl;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2750s3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerAxonEventsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import p000.FA2;

/* renamed from: com.applovin.impl.q3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractActivityC2730q3 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2750s3 f25286a;

    /* renamed from: b */
    private DataSetObserver f25287b;

    /* renamed from: c */
    private FrameLayout f25288c;

    /* renamed from: d */
    private ListView f25289d;

    /* renamed from: e */
    private C2496a f25290e;

    /* renamed from: com.applovin.impl.q3$a */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractActivityC2730q3.this.m13778a();
            AbstractActivityC2730q3 abstractActivityC2730q3 = AbstractActivityC2730q3.this;
            abstractActivityC2730q3.m13784b((Context) abstractActivityC2730q3);
        }
    }

    /* renamed from: com.applovin.impl.q3$b */
    public class b implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ C2542c f25292a;

        /* renamed from: com.applovin.impl.q3$b$a */
        public class a implements AbstractC2552d.b {
            public a() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerUnifiedFlowActivity maxDebuggerUnifiedFlowActivity) {
                maxDebuggerUnifiedFlowActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$b, reason: collision with other inner class name */
        public class C8614b implements AbstractC2552d.b {
            public C8614b() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                maxDebuggerTcfInfoListActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14091d(), AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$c */
        public class c implements AbstractC2552d.b {
            public c() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                maxDebuggerTcfConsentStatusesListActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14091d(), AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$d */
        public class d implements AbstractC2552d.b {
            public d() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14092f(), false, AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$e */
        public class e implements AbstractC2552d.b {
            public e() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                maxDebuggerTestLiveNetworkActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14095k(), AbstractActivityC2730q3.this.f25286a.m14100x(), AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$f */
        public class f implements AbstractC2552d.b {
            public f() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                maxDebuggerTestModeNetworkActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14099w(), AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$g */
        public class g implements AbstractC2552d.b {
            public g() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(AbstractActivityC2730q3.this.f25286a.m14096p(), true, AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$h */
        public class h implements AbstractC2552d.b {
            public h() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(AbstractActivityC2583g0 abstractActivityC2583g0) {
                abstractActivityC2583g0.initialize(AbstractActivityC2730q3.this.f25286a.m14098u().m14621G().getTrackedAxonEvents(), AbstractActivityC2730q3.this.f25286a.m14098u());
            }
        }

        /* renamed from: com.applovin.impl.q3$b$i */
        public class i implements AbstractC2552d.b {

            /* renamed from: a */
            final /* synthetic */ C2832v2 f25302a;

            public i(C2832v2 c2832v2) {
                this.f25302a = c2832v2;
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                maxDebuggerDetailActivity.initialize(((C2567e4) this.f25302a).m12151r());
            }
        }

        public b(C2542c c2542c) {
            this.f25292a = c2542c;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            int m13507b = c2692n2.m13507b();
            if (m13507b == C2750s3.e.APP_INFO.ordinal()) {
                AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2730q3.this);
                return;
            }
            if (m13507b == C2750s3.e.MAX.ordinal()) {
                if (AbstractActivityC2730q3.this.f25286a.m14089a(c2832v2)) {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerUnifiedFlowActivity.class, this.f25292a, new a());
                    return;
                } else {
                    AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2730q3.this);
                    return;
                }
            }
            if (m13507b == C2750s3.e.PRIVACY.ordinal()) {
                if (c2692n2.m13506a() != C2750s3.d.CMP.ordinal()) {
                    if (c2692n2.m13506a() == C2750s3.d.NETWORK_CONSENT_STATUSES.ordinal()) {
                        AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerTcfConsentStatusesListActivity.class, this.f25292a, new c());
                        return;
                    }
                    return;
                } else if (StringUtils.isValidString(AbstractActivityC2730q3.this.f25286a.m14098u().m14708t0().m12301j())) {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerTcfInfoListActivity.class, this.f25292a, new C8614b());
                    return;
                } else {
                    AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2730q3.this);
                    return;
                }
            }
            if (m13507b != C2750s3.e.ADS.ordinal()) {
                if (m13507b == C2750s3.e.EVENTS.ordinal()) {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerAxonEventsListActivity.class, this.f25292a, new h());
                    return;
                } else {
                    if ((m13507b == C2750s3.e.INCOMPLETE_NETWORKS.ordinal() || m13507b == C2750s3.e.COMPLETED_NETWORKS.ordinal()) && (c2832v2 instanceof C2567e4)) {
                        AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerDetailActivity.class, this.f25292a, new i(c2832v2));
                        return;
                    }
                    return;
                }
            }
            if (c2692n2.m13506a() == C2750s3.b.AD_UNITS.ordinal()) {
                if (AbstractActivityC2730q3.this.f25286a.m14092f().size() > 0) {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerAdUnitsListActivity.class, this.f25292a, new d());
                    return;
                } else {
                    AbstractC2817t7.m15178a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", AbstractActivityC2730q3.this);
                    return;
                }
            }
            if (c2692n2.m13506a() == C2750s3.b.SELECT_LIVE_NETWORKS.ordinal()) {
                if (AbstractActivityC2730q3.this.f25286a.m14095k().size() <= 0 && AbstractActivityC2730q3.this.f25286a.m14100x().size() <= 0) {
                    AbstractC2817t7.m15178a("Complete Integrations", "Please complete integrations in order to access this.", AbstractActivityC2730q3.this);
                    return;
                } else if (AbstractActivityC2730q3.this.f25286a.m14098u().m14710u0().m12941c()) {
                    AbstractC2817t7.m15178a("Restart Required", c2832v2.m15433b(), AbstractActivityC2730q3.this);
                    return;
                } else {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerTestLiveNetworkActivity.class, this.f25292a, new e());
                    return;
                }
            }
            if (c2692n2.m13506a() != C2750s3.b.SELECT_TEST_MODE_NETWORKS.ordinal()) {
                if (c2692n2.m13506a() == C2750s3.b.INITIALIZATION_AD_UNITS.ordinal()) {
                    AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerAdUnitsListActivity.class, this.f25292a, new g());
                }
            } else if (!AbstractActivityC2730q3.this.f25286a.m14098u().m14710u0().m12941c()) {
                AbstractActivityC2730q3.this.getSdk().m14710u0().m12936a();
                AbstractC2817t7.m15178a("Restart Required", c2832v2.m15433b(), AbstractActivityC2730q3.this);
            } else if (AbstractActivityC2730q3.this.f25286a.m14099w().size() > 0) {
                AbstractC2552d.m12027a(AbstractActivityC2730q3.this, MaxDebuggerTestModeNetworkActivity.class, this.f25292a, new f());
            } else {
                AbstractC2817t7.m15178a("Complete Integrations", "Please complete integrations in order to access this.", AbstractActivityC2730q3.this);
            }
        }
    }

    /* renamed from: c */
    private void m13786c() {
        m13778a();
        C2496a c2496a = new C2496a(this, 50, R.attr.progressBarStyleLarge);
        this.f25290e = c2496a;
        c2496a.setColor(-3355444);
        this.f25288c.addView(this.f25290e, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f25288c.bringChildToFront(this.f25290e);
        this.f25290e.m11462a();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        C2750s3 c2750s3 = this.f25286a;
        if (c2750s3 != null) {
            return c2750s3.m14098u();
        }
        return null;
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(C2912R.layout.mediation_debugger_list_view);
        this.f25288c = (FrameLayout) findViewById(R.id.content);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f25289d = listView;
        listView.setAdapter((ListAdapter) this.f25286a);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C2912R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C2750s3 c2750s3 = this.f25286a;
        if (c2750s3 != null) {
            c2750s3.unregisterDataSetObserver(this.f25287b);
            this.f25286a.m15490a((AbstractViewOnClickListenerC2841w2.a) null);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C2912R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        m13783b();
        return true;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C2750s3 c2750s3 = this.f25286a;
        if (c2750s3 == null || !c2750s3.m14102z()) {
            return;
        }
        this.f25286a.m15492c();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        C2750s3 c2750s3 = this.f25286a;
        if (c2750s3 == null || c2750s3.m14102z()) {
            return;
        }
        m13786c();
    }

    public void setListAdapter(C2750s3 c2750s3, C2542c c2542c) {
        DataSetObserver dataSetObserver;
        C2750s3 c2750s32 = this.f25286a;
        if (c2750s32 != null && (dataSetObserver = this.f25287b) != null) {
            c2750s32.unregisterDataSetObserver(dataSetObserver);
        }
        this.f25286a = c2750s3;
        this.f25287b = new a();
        m13784b((Context) this);
        this.f25286a.registerDataSetObserver(this.f25287b);
        this.f25286a.m15490a(new b(c2542c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13778a() {
        C2496a c2496a = this.f25290e;
        if (c2496a != null) {
            c2496a.m11463b();
            this.f25288c.removeView(this.f25290e);
            this.f25290e = null;
        }
    }

    /* renamed from: b */
    private void m13783b() {
        C2750s3 c2750s3 = this.f25286a;
        if (c2750s3 == null) {
            return;
        }
        String m14097q = c2750s3.m14097q();
        if (TextUtils.isEmpty(m14097q)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", m14097q);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, Intent.createChooser(intent, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13779a(Context context) {
        AbstractC2817t7.m15178a(this.f25286a.m14094i(), this.f25286a.m14093h(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13784b(Context context) {
        if (!StringUtils.isValidString(this.f25286a.m14093h()) || this.f25286a.m14101y()) {
            return;
        }
        this.f25286a.m14090b(true);
        runOnUiThread(new FA2(2, this, context));
    }
}
