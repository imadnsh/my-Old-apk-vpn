package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.o7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2707o7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f25179a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f25180b;

    /* renamed from: com.applovin.impl.o7$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return d.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return i == d.SETTINGS.ordinal() ? AbstractActivityC2707o7.this.m13621c() : AbstractActivityC2707o7.this.m13616a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return i == d.SETTINGS.ordinal() ? e.values().length : c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return i == d.SETTINGS.ordinal() ? new C2502a5("SETTINGS") : new C2502a5("GDPR APPLICABILITY");
        }
    }

    /* renamed from: com.applovin.impl.o7$b */
    public class b implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ C2782l f25182a;

        public b(C2782l c2782l) {
            this.f25182a = c2782l;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            if (c2692n2.m13507b() == d.SETTINGS.ordinal()) {
                if (c2692n2.m13506a() == e.PRIVACY_POLICY_URL.ordinal()) {
                    if (this.f25182a.m14717y().m15412f() != null) {
                        AbstractC2734q7.m13870a(this.f25182a.m14717y().m15412f(), C2782l.m14609p(), this.f25182a);
                        return;
                    } else {
                        AbstractC2817t7.m15178a("Missing Privacy Policy URL", "You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", AbstractActivityC2707o7.this);
                        return;
                    }
                }
                if (c2692n2.m13506a() != e.TERMS_OF_SERVICE_URL.ordinal() || this.f25182a.m14717y().m15414h() == null) {
                    return;
                }
                AbstractC2734q7.m13870a(this.f25182a.m14717y().m15414h(), C2782l.m14609p(), this.f25182a);
            }
        }
    }

    /* renamed from: com.applovin.impl.o7$c */
    public enum c {
        DESCRIPTION,
        CONSENT_FLOW_GEOGRAPHY,
        DEBUG_USER_GEOGRAPHY
    }

    /* renamed from: com.applovin.impl.o7$d */
    public enum d {
        SETTINGS,
        GDPR_APPLICABILITY
    }

    /* renamed from: com.applovin.impl.o7$e */
    public enum e {
        PRIVACY_POLICY_URL,
        TERMS_OF_SERVICE_URL
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public List m13621c() {
        ArrayList arrayList = new ArrayList(e.values().length);
        arrayList.add(m13618b());
        arrayList.add(m13622d());
        return arrayList;
    }

    /* renamed from: d */
    private C2832v2 m13622d() {
        C2832v2.b m15454d = C2832v2.m15430a().m15454d("Terms of Service URL");
        if (this.f25179a.m14717y().m15414h() != null) {
            m15454d.m15441a(C2912R.drawable.applovin_ic_check_mark_bordered);
            m15454d.m15447b(getColor(C2912R.color.applovin_sdk_checkmarkColor));
            m15454d.m15445a(true);
        } else {
            m15454d.m15452c("None");
            m15454d.m15445a(false);
        }
        return m15454d.m15446a();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f25179a;
    }

    public void initialize(C2782l c2782l) {
        this.f25179a = c2782l;
        a aVar = new a(this);
        this.f25180b = aVar;
        aVar.m15490a(new b(c2782l));
        this.f25180b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle("MAX Terms and Privacy Policy Flow");
        ((ListView) findViewById(C2912R.id.listView)).setAdapter((ListAdapter) this.f25180b);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC2841w2 abstractViewOnClickListenerC2841w2 = this.f25180b;
        if (abstractViewOnClickListenerC2841w2 != null) {
            abstractViewOnClickListenerC2841w2.m15490a((AbstractViewOnClickListenerC2841w2.a) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List m13616a() {
        ArrayList arrayList = new ArrayList(c.values().length);
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f25179a.m14713w().getConsentFlowUserGeography();
        AppLovinSdkConfiguration.ConsentFlowUserGeography m15410d = this.f25179a.m14717y().m15410d();
        boolean z = AbstractC2817t7.m15214c(this.f25179a) && m15410d != AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
        arrayList.add(C2832v2.m15430a().m15454d("AppLovin determines whether the user is located in a GDPR region. If the user is in a GDPR region, the MAX SDK presents Google UMP.\n\nYou can test the flow on debug mode by overriding the region check by setting the debug user geography.").m15446a());
        arrayList.add(m13615a(consentFlowUserGeography, !z));
        arrayList.add(m13619b(m15410d, z));
        return arrayList;
    }

    /* renamed from: b */
    private C2832v2 m13618b() {
        boolean z = this.f25179a.m14717y().m15412f() != null;
        return C2832v2.m15430a().m15454d("Privacy Policy URL").m15441a(z ? C2912R.drawable.applovin_ic_check_mark_bordered : C2912R.drawable.applovin_ic_x_mark).m15447b(getColor(z ? C2912R.color.applovin_sdk_checkmarkColor : C2912R.color.applovin_sdk_xmarkColor)).m15445a(true).m15446a();
    }

    /* renamed from: a */
    private C2832v2 m13615a(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography, boolean z) {
        return C2832v2.m15430a().m15454d("Consent Flow Geography").m15452c(consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown").m15450b(z).m15446a();
    }

    /* renamed from: b */
    private C2832v2 m13619b(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography, boolean z) {
        return C2832v2.m15430a().m15454d("Debug User Geography").m15452c(consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "None").m15450b(z).m15446a();
    }
}
