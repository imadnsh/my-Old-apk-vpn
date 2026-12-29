package com.ironsource.adqualitysdk.sdk.p016i;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ףּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4733 extends AbstractC4052 implements InterfaceC4190 {

    /* renamed from: ﭴ */
    public C4742 f34038;

    /* renamed from: ﭸ */
    public boolean f34039;

    /* renamed from: ﮉ */
    public boolean f34040;

    /* renamed from: ﮌ */
    public boolean f34041;

    /* renamed from: ﮐ */
    public boolean f34042;

    /* renamed from: ﱟ */
    public Class f34043;

    /* renamed from: ﱡ */
    public C4457 f34044;

    /* renamed from: ﭖ */
    public static final String f34037 = StringFog.decrypt("0lUz7QXx9UrSUg/lHfztVuE=\n", "kzZHhHOYgTM=\n");

    /* renamed from: ףּ */
    public static final String f34036 = StringFog.decrypt("WpZJkLOUnM1KllHMuYPdwl2IUd+2j4faSp1PkKmCmI14nXfWtZGd\n", "Ofkkvtrm86M=\n");

    public C4733(JSONObject jSONObject, C4161 c4161) {
        super(c4161);
        this.f34042 = false;
        this.f34041 = false;
        this.f34040 = false;
        this.f34039 = false;
        C4742 c4742 = new C4742(jSONObject);
        this.f31597 = c4742;
        this.f34038 = c4742;
        AbstractC3865n.m20533(new C4825(this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C4807 c4807 = new C4807(this, activity, bundle);
        if (this.f34038.f34080) {
            AbstractC3865n.m20532(c4807);
        } else {
            AbstractC3865n.m20534(c4807);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C4848 c4848 = new C4848(this, activity);
        if (this.f34038.f34080) {
            AbstractC3865n.m20532(c4848);
        } else {
            AbstractC3865n.m20534(c4848);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AbstractC3865n.m20536(new C4763(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C4767 c4767 = new C4767(this, activity);
        if (this.f34038.f34080) {
            AbstractC3865n.m20532(c4767);
        } else {
            AbstractC3865n.m20534(c4767);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C4766 c4766 = new C4766(this, activity, bundle);
        if (this.f34038.f34080) {
            AbstractC3865n.m20532(c4766);
        } else {
            AbstractC3865n.m20534(c4766);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC3865n.m20536(new C4779(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C4754 c4754 = new C4754(this, activity);
        if (this.f34038.f34080) {
            AbstractC3865n.m20532(c4754);
        } else {
            AbstractC3865n.m20534(c4754);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final void mo20529(Object obj, ArrayList arrayList) {
        Activity activity = (Activity) obj;
        C4742 c4742 = this.f34038;
        AbstractC3869o0.m20553(activity, WebView.class, c4742.f34082, c4742.f34083, false, false, null, c4742.f31707, arrayList);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾒ */
    public final InterfaceC4237 mo20530() {
        return this;
    }

    /* renamed from: ﾒ */
    public static boolean m21002(C4733 c4733, Activity activity) {
        c4733.getClass();
        Class<?> cls = activity.getClass();
        Class cls2 = c4733.f34043;
        if (cls2 != null) {
            return c4733.f34038.f34081 ? cls2.equals(cls) : cls2.isAssignableFrom(cls);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final View mo20527(Object obj) {
        return ((Activity) obj).findViewById(R.id.content);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4190
    /* renamed from: ﾇ */
    public final void mo20601(Activity activity) {
        AbstractC3865n.m20536(new C4823(this, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final AbstractViewOnLayoutChangeListenerC3800M0 mo20528() {
        return new C3802N0();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4190
    /* renamed from: ﾒ */
    public final void mo20602(Activity activity) {
        AbstractC3865n.m20536(new C4824(this, activity));
    }
}
