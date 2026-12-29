package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.C2498a1;
import com.applovin.impl.C2830v0;
import com.applovin.impl.C2839w0;
import com.applovin.impl.C2857y0;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.C2912R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p000.RunnableC12808qs1;

/* renamed from: com.applovin.impl.a1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2498a1 {

    /* renamed from: a */
    private final C2782l f23127a;

    /* renamed from: b */
    private final int f23128b;

    /* renamed from: d */
    private List f23130d;

    /* renamed from: e */
    private String f23131e;

    /* renamed from: f */
    private C2839w0 f23132f;

    /* renamed from: g */
    private C2830v0.c f23133g;

    /* renamed from: h */
    private C2839w0 f23134h;

    /* renamed from: i */
    private Dialog f23135i;

    /* renamed from: j */
    private long f23136j;

    /* renamed from: k */
    private long f23137k;

    /* renamed from: l */
    private long f23138l;

    /* renamed from: c */
    private final C2820u0 f23129c = new C2820u0();

    /* renamed from: m */
    private C2830v0.b f23139m = new C2830v0.b();

    /* renamed from: n */
    private final AbstractC2532b f23140n = new a();

    /* renamed from: com.applovin.impl.a1$a */
    public class a extends AbstractC2532b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || C2498a1.this.f23134h == null) {
                return;
            }
            if (C2498a1.this.f23135i != null) {
                C2498a1 c2498a1 = C2498a1.this;
                if (!AbstractC2552d.m12031d(c2498a1.m11475a(c2498a1.f23135i))) {
                    C2498a1.this.f23135i.dismiss();
                }
                C2498a1.this.f23135i = null;
            }
            C2839w0 c2839w0 = C2498a1.this.f23134h;
            C2498a1.this.f23134h = null;
            C2498a1 c2498a12 = C2498a1.this;
            c2498a12.m11492a(c2498a12.f23132f, c2839w0, activity);
        }
    }

    /* renamed from: com.applovin.impl.a1$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ boolean f23142a;

        /* renamed from: b */
        final /* synthetic */ C2857y0 f23143b;

        /* renamed from: c */
        final /* synthetic */ C2839w0 f23144c;

        /* renamed from: d */
        final /* synthetic */ Activity f23145d;

        public b(boolean z, C2857y0 c2857y0, C2839w0 c2839w0, Activity activity) {
            this.f23142a = z;
            this.f23143b = c2857y0;
            this.f23144c = c2839w0;
            this.f23145d = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2498a1.this.f23134h = null;
            C2498a1.this.f23135i = null;
            HashMap<String, String> hashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - C2498a1.this.f23138l));
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, String.valueOf(this.f23142a), hashMap);
            C2498a1.this.f23127a.m14716x0().m12568d(C2595h2.f24337s, hashMap);
            C2839w0 m11477a = C2498a1.this.m11477a(this.f23143b.m15697a());
            if (m11477a == null) {
                C2498a1.this.m11494a("Destination state for TOS/PP alert is null");
                return;
            }
            C2498a1.this.m11492a(this.f23144c, m11477a, this.f23145d);
            if (m11477a.m15483d() != C2839w0.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    /* renamed from: com.applovin.impl.a1$c */
    public class c extends ClickableSpan {

        /* renamed from: a */
        final /* synthetic */ Uri f23147a;

        /* renamed from: b */
        final /* synthetic */ Activity f23148b;

        public c(Uri uri, Activity activity) {
            this.f23147a = uri;
            this.f23148b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AbstractC2817t7.m15168a(this.f23147a, this.f23148b, C2498a1.this.f23127a);
        }
    }

    /* renamed from: com.applovin.impl.a1$d */
    public class d extends ClickableSpan {

        /* renamed from: a */
        final /* synthetic */ Uri f23150a;

        /* renamed from: b */
        final /* synthetic */ Activity f23151b;

        public d(Uri uri, Activity activity) {
            this.f23150a = uri;
            this.f23151b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AbstractC2817t7.m15168a(this.f23150a, this.f23151b, C2498a1.this.f23127a);
        }
    }

    /* renamed from: com.applovin.impl.a1$e */
    public class e implements CmpServiceImpl.InterfaceC2723e {

        /* renamed from: a */
        final /* synthetic */ long f23153a;

        /* renamed from: b */
        final /* synthetic */ C2839w0 f23154b;

        /* renamed from: c */
        final /* synthetic */ Activity f23155c;

        public e(long j, C2839w0 c2839w0, Activity activity) {
            this.f23153a = j;
            this.f23154b = c2839w0;
            this.f23155c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC2723e
        /* renamed from: a */
        public void mo11509a(AppLovinCmpError appLovinCmpError) {
            C2498a1.this.f23139m.m15422a(appLovinCmpError);
            C2498a1.this.m11493a(appLovinCmpError, SystemClock.elapsedRealtime() - this.f23153a);
            C2498a1.this.m11491a(this.f23154b, this.f23155c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    /* renamed from: com.applovin.impl.a1$f */
    public class f implements CmpServiceImpl.InterfaceC2723e {

        /* renamed from: a */
        final /* synthetic */ long f23157a;

        /* renamed from: b */
        final /* synthetic */ C2839w0 f23158b;

        /* renamed from: c */
        final /* synthetic */ Activity f23159c;

        public f(long j, C2839w0 c2839w0, Activity activity) {
            this.f23157a = j;
            this.f23158b = c2839w0;
            this.f23159c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC2723e
        /* renamed from: a */
        public void mo11509a(AppLovinCmpError appLovinCmpError) {
            C2498a1.this.f23139m.m15422a(appLovinCmpError);
            C2498a1.this.m11493a(appLovinCmpError, SystemClock.elapsedRealtime() - this.f23157a);
            C2498a1.this.m11491a(this.f23158b, this.f23159c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    /* renamed from: com.applovin.impl.a1$g */
    public class g implements CmpServiceImpl.InterfaceC2724f {

        /* renamed from: a */
        final /* synthetic */ long f23161a;

        /* renamed from: b */
        final /* synthetic */ C2839w0 f23162b;

        /* renamed from: c */
        final /* synthetic */ Activity f23163c;

        public g(long j, C2839w0 c2839w0, Activity activity) {
            this.f23161a = j;
            this.f23162b = c2839w0;
            this.f23163c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC2724f
        /* renamed from: a */
        public void mo11510a(AppLovinCmpError appLovinCmpError) {
            HashMap<String, String> hashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f23161a));
            if (appLovinCmpError != null) {
                C2498a1.this.f23139m.m15422a(appLovinCmpError);
                hashMap.putAll(C2498a1.this.m11482a(appLovinCmpError));
                C2498a1.this.f23127a.m14716x0().m12568d(C2595h2.f24347x, hashMap);
            } else {
                C2498a1.this.f23139m.m15425c();
                C2498a1.this.f23127a.m14716x0().m12568d(C2595h2.f24349y, hashMap);
            }
            C2498a1.this.m11499b(this.f23162b, this.f23163c);
        }
    }

    /* renamed from: com.applovin.impl.a1$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C2839w0 f23165a;

        public h(C2839w0 c2839w0) {
            this.f23165a = c2839w0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2498a1 c2498a1 = C2498a1.this;
            c2498a1.m11492a(c2498a1.f23132f, this.f23165a, C2498a1.this.f23127a.m14714w0());
        }
    }

    public C2498a1(C2782l c2782l) {
        this.f23127a = c2782l;
        this.f23128b = ((Integer) c2782l.m14652a(C2548c5.f23744m7)).intValue();
    }

    /* renamed from: c */
    private void m11502c(C2839w0 c2839w0, Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC12808qs1(this, c2839w0, activity, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11499b(C2839w0 c2839w0, Activity activity) {
        m11491a(c2839w0, activity, (Boolean) null);
    }

    /* renamed from: b */
    private void m11497b() {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f23136j));
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, this.f23129c.toString(), hashMap);
        this.f23127a.m14716x0().m12568d(C2595h2.f24351z, hashMap);
        this.f23130d = null;
        this.f23132f = null;
        this.f23136j = 0L;
        this.f23137k = 0L;
        this.f23138l = 0L;
        this.f23129c.m15273a();
        this.f23127a.m14679e().m11865b(this.f23140n);
        C2830v0.c cVar = this.f23133g;
        if (cVar != null) {
            cVar.mo14722a(this.f23139m);
            this.f23133g = null;
        }
        this.f23139m = new C2830v0.b();
    }

    /* renamed from: a */
    public void m11507a(Activity activity, C2830v0.c cVar) {
        m11506a(C2839w0.a.IS_AL_GDPR.m15486b(), activity, cVar);
    }

    /* renamed from: a */
    public void m11506a(int i, Activity activity, C2830v0.c cVar) {
        if (this.f23130d != null) {
            this.f23127a.m14635Q();
            if (C2803p.m15039a()) {
                this.f23127a.m14635Q().m15050a("ConsentFlowStateMachine", "Unable to start states: " + this.f23130d);
            }
            this.f23127a.m14635Q();
            if (C2803p.m15039a()) {
                this.f23127a.m14635Q().m15050a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.f23130d);
            }
            cVar.mo14722a(new C2830v0.b(new C2810t0(C2810t0.f25965d, "Consent flow is already in progress.")));
            return;
        }
        List m11806a = AbstractC2534b1.m11806a(this.f23127a);
        this.f23130d = m11806a;
        this.f23131e = String.valueOf(m11806a);
        this.f23133g = cVar;
        C2839w0 m11477a = m11477a(i);
        this.f23127a.m14635Q();
        if (C2803p.m15039a()) {
            this.f23127a.m14635Q().m15050a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.f23130d + "\nInitial state: " + m11477a);
        }
        C2782l.m14570a(activity).m11863a(this.f23140n);
        this.f23127a.m14716x0().m14007a(C2595h2.f24332q);
        this.f23136j = SystemClock.elapsedRealtime();
        m11492a((C2839w0) null, m11477a, activity);
    }

    /* renamed from: a */
    public boolean m11508a() {
        return this.f23130d != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11491a(C2839w0 c2839w0, Activity activity, Boolean bool) {
        m11492a(c2839w0, m11477a(c2839w0.m15478a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11492a(C2839w0 c2839w0, C2839w0 c2839w02, Activity activity) {
        this.f23132f = c2839w0;
        m11502c(c2839w02, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11490a(C2839w0 c2839w0, final Activity activity) {
        boolean z;
        SpannableString spannableString;
        if (c2839w0 == null) {
            m11494a("Consent flow state is null");
            return;
        }
        this.f23127a.m14635Q();
        if (C2803p.m15039a()) {
            this.f23127a.m14635Q().m15050a("ConsentFlowStateMachine", "Transitioning to state: " + c2839w0);
        }
        long elapsedRealtime = this.f23132f != null ? SystemClock.elapsedRealtime() - this.f23137k : 0L;
        this.f23137k = SystemClock.elapsedRealtime();
        this.f23129c.m15274a(c2839w0, elapsedRealtime);
        if (c2839w0.m15483d() == C2839w0.b.ALERT) {
            if (AbstractC2552d.m12031d(activity)) {
                m11489a(c2839w0);
                return;
            }
            this.f23127a.m14621G().trackEvent("cf_start");
            C2848x0 c2848x0 = (C2848x0) c2839w0;
            this.f23134h = c2848x0;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            Uri m15414h = this.f23127a.m14717y().m15414h();
            final boolean z2 = m15414h != null;
            for (C2857y0 c2857y0 : c2848x0.m15517f()) {
                b bVar = new b(z2, c2857y0, c2839w0, activity);
                if (c2857y0.m15699c() == C2857y0.a.POSITIVE) {
                    builder.setPositiveButton(c2857y0.m15700d(), bVar);
                } else if (c2857y0.m15699c() == C2857y0.a.NEGATIVE) {
                    builder.setNegativeButton(c2857y0.m15700d(), bVar);
                } else {
                    builder.setNeutralButton(c2857y0.m15700d(), bVar);
                }
            }
            String m15519h = c2848x0.m15519h();
            if (StringUtils.isValidString(m15519h)) {
                spannableString = new SpannableString(m15519h);
                String m14573a = C2782l.m14573a(C2912R.string.applovin_terms_of_service_text);
                String m14573a2 = C2782l.m14573a(C2912R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(m15519h, Arrays.asList(m14573a, m14573a2))) {
                    if (z2) {
                        StringUtils.addLinks(spannableString, Pattern.compile(m14573a), new c(m15414h, activity), true);
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(m14573a2), new d(this.f23127a.m14717y().m15412f(), activity), true);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog create = builder.setTitle(spannableString).setMessage(c2848x0.m15518g()).create();
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Bw2
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C2498a1.this.m11483a(create, activity, z2, dialogInterface);
                }
            });
            this.f23135i = create;
            create.show();
            this.f23139m.m15426d();
            return;
        }
        if (c2839w0.m15483d() == C2839w0.b.POST_ALERT) {
            if (this.f23127a.m14717y().m15417k() && this.f23127a.m14717y().m15419m()) {
                if (AbstractC2552d.m12031d(activity)) {
                    m11489a(c2839w0);
                    return;
                } else {
                    this.f23127a.m14716x0().m14007a(C2595h2.f24339t);
                    this.f23127a.m14707t().loadCmp(activity, new e(SystemClock.elapsedRealtime(), c2839w0, activity));
                    return;
                }
            }
            m11491a(c2839w0, activity, Boolean.FALSE);
            return;
        }
        if (c2839w0.m15483d() == C2839w0.b.EVENT) {
            C2866z0 c2866z0 = (C2866z0) c2839w0;
            String m15825g = c2866z0.m15825g();
            Map<String, ?> m15824f = c2866z0.m15824f();
            if (m15824f == null) {
                m15824f = new HashMap<>(1);
            }
            m15824f.put("flow_type", "unified");
            this.f23127a.m14621G().trackEvent(m15825g, m15824f);
            m11499b(c2866z0, activity);
            return;
        }
        if (c2839w0.m15483d() == C2839w0.b.CMP_LOAD) {
            if (AbstractC2552d.m12031d(activity)) {
                m11489a(c2839w0);
                return;
            } else if (this.f23127a.m14717y().m15419m()) {
                this.f23127a.m14707t().preloadCmp(activity);
                m11491a(c2839w0, activity, Boolean.FALSE);
                return;
            } else {
                this.f23127a.m14716x0().m14007a(C2595h2.f24339t);
                this.f23127a.m14707t().loadCmp(activity, new f(SystemClock.elapsedRealtime(), c2839w0, activity));
                return;
            }
        }
        if (c2839w0.m15483d() == C2839w0.b.CMP_SHOW) {
            if (AbstractC2552d.m12031d(activity)) {
                m11489a(c2839w0);
                return;
            }
            if (!this.f23127a.m14717y().m15419m()) {
                this.f23127a.m14621G().trackEvent("cf_start");
            }
            this.f23127a.m14716x0().m14007a(C2595h2.f24345w);
            this.f23127a.m14707t().showCmp(activity, new g(SystemClock.elapsedRealtime(), c2839w0, activity));
            return;
        }
        if (c2839w0.m15483d() == C2839w0.b.DECISION) {
            C2839w0.a m15479a = c2839w0.m15479a();
            if (m15479a == C2839w0.a.IS_AL_GDPR) {
                boolean m15417k = this.f23127a.m14717y().m15417k();
                this.f23129c.m15275a(c2839w0, m15417k, elapsedRealtime);
                m11491a(c2839w0, activity, Boolean.valueOf(m15417k));
                return;
            } else if (m15479a == C2839w0.a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT) {
                z = !this.f23127a.m14613B0() || ((Boolean) this.f23127a.m14654a(C2568e5.f24026t, Boolean.FALSE)).booleanValue();
                this.f23129c.m15275a(c2839w0, z, elapsedRealtime);
                m11491a(c2839w0, activity, Boolean.valueOf(z));
                return;
            } else {
                if (m15479a != C2839w0.a.HAS_TERMS_OF_SERVICE_URI) {
                    m11494a("Invalid consent flow decision type: " + m15479a);
                    return;
                }
                z = this.f23127a.m14717y().m15414h() != null;
                this.f23129c.m15275a(c2839w0, z, elapsedRealtime);
                m11491a(c2839w0, activity, Boolean.valueOf(z));
                return;
            }
        }
        if (c2839w0.m15483d() == C2839w0.b.REINIT) {
            m11497b();
            return;
        }
        m11494a("Invalid consent flow destination state: " + c2839w0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11483a(AlertDialog alertDialog, Activity activity, boolean z, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.f23128b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
        this.f23138l = SystemClock.elapsedRealtime();
        this.f23127a.m14716x0().m12568d(C2595h2.f24335r, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, String.valueOf(z)));
    }

    /* renamed from: a */
    private void m11489a(C2839w0 c2839w0) {
        this.f23129c.m15276b();
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(c2839w0), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11494a(String str) {
        AbstractC2644m1.m12970a(str, new Object[0]);
        this.f23127a.m14617E().m12564a(C2595h2.f24287a1, str, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "Last started states: " + this.f23131e + "\nLast successful state: " + this.f23132f));
        this.f23129c.m15277b(str);
        C2830v0.b bVar = this.f23139m;
        if (bVar != null) {
            bVar.m15421a(new C2810t0(C2810t0.f25966e, str));
        }
        m11497b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2839w0 m11477a(int i) {
        List<C2839w0> list = this.f23130d;
        if (list == null) {
            return null;
        }
        for (C2839w0 c2839w0 : list) {
            if (i == c2839w0.m15482c()) {
                return c2839w0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Activity m11475a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11493a(AppLovinCmpError appLovinCmpError, long j) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(j));
        if (appLovinCmpError == null) {
            this.f23127a.m14716x0().m12568d(C2595h2.f24341u, hashMap);
        } else {
            hashMap.putAll(m11482a(appLovinCmpError));
            this.f23127a.m14716x0().m12568d(C2595h2.f24343v, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HashMap m11482a(AppLovinCmpError appLovinCmpError) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", appLovinCmpError.getMessage());
        CollectionUtils.putStringIfValid("mediated_network_error_message", appLovinCmpError.getCmpMessage(), hashMap);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(appLovinCmpError.getCode().getValue()), hashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(appLovinCmpError.getCmpCode()), hashMap);
        return hashMap;
    }
}
