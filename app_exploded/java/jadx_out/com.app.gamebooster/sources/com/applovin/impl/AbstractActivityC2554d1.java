package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2564e1;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.d1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2554d1 extends Activity {

    /* renamed from: a */
    private C2564e1 f23907a;

    /* renamed from: b */
    private FrameLayout f23908b;

    /* renamed from: c */
    private ListView f23909c;

    /* renamed from: com.applovin.impl.d1$a */
    public class a implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ C2542c f23910a;

        /* renamed from: com.applovin.impl.d1$a$a, reason: collision with other inner class name */
        public class C8609a implements AbstractC2552d.b {

            /* renamed from: a */
            final /* synthetic */ C2692n2 f23912a;

            public C8609a(C2692n2 c2692n2) {
                this.f23912a = c2692n2;
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                maxCreativeDebuggerDisplayedAdActivity.m13688a((C2738r1) AbstractActivityC2554d1.this.f23907a.m12128d().get(this.f23912a.m13506a()), AbstractActivityC2554d1.this.f23907a.m12129e());
            }
        }

        public a(C2542c c2542c) {
            this.f23910a = c2542c;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            if (c2692n2.m13507b() != C2564e1.a.RECENT_ADS.ordinal()) {
                return;
            }
            AbstractC2552d.m12027a(AbstractActivityC2554d1.this, MaxCreativeDebuggerDisplayedAdActivity.class, this.f23910a, new C8609a(c2692n2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(C2912R.layout.mediation_debugger_list_view);
        this.f23908b = (FrameLayout) findViewById(R.id.content);
        this.f23909c = (ListView) findViewById(C2912R.id.listView);
        AbstractC2621j8.m12752a(this.f23908b, C2782l.f25691E0);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C2564e1 c2564e1 = this.f23907a;
        if (c2564e1 != null) {
            c2564e1.m15490a((AbstractViewOnClickListenerC2841w2.a) null);
            this.f23907a.m12131g();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        C2564e1 c2564e1 = this.f23907a;
        if (c2564e1 == null) {
            finish();
            return;
        }
        this.f23909c.setAdapter((ListAdapter) c2564e1);
        C2564e1 c2564e12 = this.f23907a;
        if (c2564e12 != null && !c2564e12.m12129e().m14719z().m12225g()) {
            m12050a(C2912R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        C2564e1 c2564e13 = this.f23907a;
        if (c2564e13 == null || !c2564e13.m12130f()) {
            return;
        }
        m12050a(C2912R.string.applovin_creative_debugger_no_ads_text);
    }

    /* renamed from: a */
    public void m12051a(C2564e1 c2564e1, C2542c c2542c) {
        this.f23907a = c2564e1;
        c2564e1.m15490a(new a(c2542c));
    }

    /* renamed from: a */
    private void m12050a(int i) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i);
        this.f23908b.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f23908b.bringChildToFront(textView);
    }
}
