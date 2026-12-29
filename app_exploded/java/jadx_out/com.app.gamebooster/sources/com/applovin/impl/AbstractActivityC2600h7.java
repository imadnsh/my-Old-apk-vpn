package com.applovin.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.TextView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.applovin.impl.h7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2600h7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f24381a;

    /* renamed from: b */
    private String f24382b;

    /* renamed from: c */
    private String f24383c;

    /* renamed from: a */
    private void m12521a() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.f24383c);
        intent.putExtra("android.intent.extra.TITLE", this.f24382b);
        intent.putExtra("android.intent.extra.SUBJECT", this.f24382b);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, Intent.createChooser(intent, null));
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
        return this.f24381a;
    }

    public void initialize(String str, String str2, C2782l c2782l) {
        this.f24381a = c2782l;
        this.f24382b = str;
        this.f24383c = str2;
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_text_view_activity);
        setTitle(this.f24382b);
        ((TextView) findViewById(C2912R.id.textView)).setText(this.f24383c);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C2912R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C2912R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        m12521a();
        return true;
    }
}
