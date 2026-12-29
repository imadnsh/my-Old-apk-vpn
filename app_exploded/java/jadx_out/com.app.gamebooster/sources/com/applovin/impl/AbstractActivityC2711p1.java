package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import p000.ViewOnClickListenerC7924pv;

/* renamed from: com.applovin.impl.p1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2711p1 extends Activity {

    /* renamed from: a */
    private C2738r1 f25223a;

    /* renamed from: b */
    private C2782l f25224b;

    /* renamed from: c */
    private TextView f25225c;

    /* renamed from: d */
    private Button f25226d;

    /* renamed from: b */
    private void m13687b() {
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15844a(this.f25224b.m14719z().m12219a(this.f25223a));
        String m12222b = this.f25224b.m14719z().m12222b(this.f25223a);
        if (m12222b != null) {
            c2868z2.m15844a("\nBid Response Preview:\n");
            c2868z2.m15844a(m12222b);
        }
        TextView textView = (TextView) findViewById(C2912R.id.email_report_tv);
        this.f25225c = textView;
        textView.setText(c2868z2.toString());
        this.f25225c.setTextColor(-16777216);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!m13686a()) {
            finish();
            return;
        }
        setTitle(this.f25223a.m13935d() + " - " + this.f25223a.m13937f());
        setContentView(C2912R.layout.creative_debugger_displayed_ad_detail_activity);
        m13687b();
        AbstractC2621j8.m12752a(findViewById(R.id.content), this.f25224b);
        Button button = (Button) findViewById(C2912R.id.report_ad_button);
        this.f25226d = button;
        button.setOnClickListener(new ViewOnClickListenerC7924pv(this, 25));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C2912R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!m13686a()) {
            finish();
            return false;
        }
        if (C2912R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f25224b.m14719z().m12221a(this.f25223a, (Context) this, false);
        return true;
    }

    /* renamed from: a */
    public void m13688a(C2738r1 c2738r1, C2782l c2782l) {
        this.f25223a = c2738r1;
        this.f25224b = c2782l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13684a(View view) {
        this.f25224b.m14719z().m12221a(this.f25223a, (Context) this, true);
    }

    /* renamed from: a */
    private boolean m13686a() {
        return (this.f25223a == null || this.f25224b == null) ? false : true;
    }
}
