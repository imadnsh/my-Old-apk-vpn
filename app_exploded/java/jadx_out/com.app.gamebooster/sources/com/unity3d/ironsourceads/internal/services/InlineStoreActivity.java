package com.unity3d.ironsourceads.internal.services;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.ironsource.C3327C4;
import com.ironsource.C4957dc;
import com.ironsource.C5053ia;
import com.ironsource.EnumC3544O5;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.C5328v;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import p000.AbstractC0804Lz;
import p000.AbstractC9327Mm1;
import p000.RunnableC1614YN;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class InlineStoreActivity extends Activity {

    /* renamed from: c */
    public static final /* synthetic */ int f41393c = 0;

    /* renamed from: a */
    public C5328v f41394a;

    /* renamed from: b */
    public boolean f41395b = false;

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m27287xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001) {
            C5328v c5328v = this.f41394a;
            if (c5328v != null) {
                c5328v.m24060a(i2, this.f41395b);
            }
            HashMap hashMap = new HashMap();
            String m4805l = AbstractC9327Mm1.m4805l(i2, "resultCode:");
            if (this.f41395b) {
                m4805l = AbstractC0804Lz.m4593j(m4805l, ",destroyCalled:true");
            }
            hashMap.put(IronSourceConstants.EVENTS_EXT1, m4805l);
            new Thread(new RunnableC1614YN(16, hashMap, EnumC3544O5.f29353h7)).start();
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ironsource.sdk.utils.Logger.m24169i("InlineStoreActivity", "onCreate()");
        if (bundle != null) {
            this.f41395b = bundle.getBoolean("destroy_inline_store", false);
        }
        Object obj = null;
        try {
            this.f41394a = (C5328v) C5053ia.m22031b((Context) this).mo22040a().m23852k();
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            if (bundle != null) {
                C5328v c5328v = this.f41394a;
                if (c5328v != null ? c5328v.m24057K() : C4957dc.m21521o0().mo20259h().mo18099u()) {
                    return;
                }
            }
            m27287xcc933c3a(this, (Intent) getIntent().getExtras().getParcelable("inline_store_intent"), 1001);
            C5328v c5328v2 = this.f41394a;
            if (c5328v2 != null) {
                c5328v2.m24104z();
            }
            new Thread(new RunnableC1614YN(16, obj, EnumC3544O5.f29317d7)).start();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            C5328v c5328v3 = this.f41394a;
            if (c5328v3 != null) {
                c5328v3.m24090j(e.toString());
            }
            new Thread(new RunnableC1614YN(16, obj, EnumC3544O5.f29344g7)).start();
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!isFinishing() && isChangingConfigurations()) {
            C5328v c5328v = this.f41394a;
            if (c5328v != null ? c5328v.m24057K() : C4957dc.m21521o0().mo20259h().mo18099u()) {
                return;
            }
        }
        C5328v c5328v2 = this.f41394a;
        if (c5328v2 != null) {
            c5328v2.m24076a(true, "inlineStoreClose");
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.hasExtra("destroy_inline_store")) {
            IronLog.INTERNAL.verbose("onNewIntent() - destroy inline store request detected");
            this.f41395b = true;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C5328v c5328v = this.f41394a;
        if (c5328v != null) {
            c5328v.m24076a(false, "inlineStoreOpen");
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("destroy_inline_store", this.f41395b);
    }
}
