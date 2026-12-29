package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.m1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnLayoutChangeListenerC3864m1 extends AbstractC4052 implements InterfaceC3858k1, View.OnLayoutChangeListener {

    /* renamed from: ﮌ */
    public static final String f30852 = StringFog.decrypt("ekNMEFjoPrtIXWMQf/4GtkFPUA==\n", "LSoidDefaNI=\n");

    /* renamed from: ﮐ */
    public C3861l1 f30853;

    /* renamed from: ﱟ */
    public final WeakHashMap f30854;

    /* renamed from: ﱡ */
    public Class f30855;

    public ViewOnLayoutChangeListenerC3864m1(JSONObject jSONObject) {
        super(null);
        this.f30854 = new WeakHashMap();
        this.f30853 = new C3861l1();
        m20531(jSONObject);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            View m20525 = m20525(view, this.f30855);
            if (m20525 != null) {
                if (!this.f30854.containsKey(m20525)) {
                    this.f30854.put(m20525, Boolean.TRUE);
                    m20634(IronSourceNetworkBridge.jsonObjectInit(), (Object) m20525, Integer.toHexString(m20525.hashCode()));
                }
                view.removeOnLayoutChangeListener(this);
            }
        } catch (Throwable th) {
            AbstractC4831.m21035(f30852, StringFog.decrypt("GavZWXbiFtF8tsV6ZbsQyiiaw1dqpRo=\n", "XNmrNgTCf78=\n"), th, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final void mo20529(Object obj, ArrayList arrayList) {
        View view = (View) obj;
        C3861l1 c3861l1 = this.f30853;
        AbstractC3869o0.m20550(view, WebView.class, c3861l1.f30835, true, false, null, c3861l1.f31707, arrayList);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾒ */
    public final InterfaceC4237 mo20530() {
        return this;
    }

    /* renamed from: ﾒ */
    public final void m20531(JSONObject jSONObject) {
        C3861l1 c3861l1 = new C3861l1(jSONObject);
        this.f31597 = c3861l1;
        this.f30853 = c3861l1;
        try {
            this.f30855 = Class.forName(c3861l1.f30836);
            C4424.m20767().m20769(this);
        } catch (ClassNotFoundException e) {
            AbstractC4050.m20619(f30852, StringFog.decrypt("r3MhXHNrUeaZdTZdaCVar55uc1Z3LlP7mSE1QW4mHQ==\n", "6gFTMwFLPY8=\n") + c3861l1.f30836 + StringFog.decrypt("KwY=\n", "ESYFVGsurDc=\n") + e.getLocalizedMessage());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final View mo20527(Object obj) {
        return (View) obj;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4052
    /* renamed from: ﾇ */
    public final AbstractViewOnLayoutChangeListenerC3800M0 mo20528() {
        return new C3804O0();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾇ */
    public final void mo20512(View view) {
        View m20525 = m20525(view, this.f30855);
        if (m20525 == null || this.f30854.remove(m20525) == null) {
            return;
        }
        m20631(view);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾒ */
    public final void mo20513(View view) {
        View m20526;
        View m20525 = m20525(view, this.f30855);
        if (m20525 != null) {
            if (this.f30854.containsKey(m20525)) {
                return;
            }
            this.f30854.put(m20525, Boolean.TRUE);
            m20634(IronSourceNetworkBridge.jsonObjectInit(), (Object) m20525, Integer.toHexString(m20525.hashCode()));
            return;
        }
        if (TextUtils.isEmpty(this.f30853.f30834) || (m20526 = m20526(view, this.f30853.f30834)) == null) {
            return;
        }
        m20526.addOnLayoutChangeListener(this);
    }

    /* renamed from: ﾒ */
    public static View m20525(View view, Class cls) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (cls.isAssignableFrom(childAt.getClass())) {
                return childAt;
            }
            View m20525 = m20525(childAt, cls);
            if (m20525 != null) {
                return m20525;
            }
        }
        return null;
    }

    /* renamed from: ﾒ */
    public static View m20526(View view, String str) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getClass().getName().startsWith(str)) {
                return childAt;
            }
            View m20526 = m20526(childAt, str);
            if (m20526 != null) {
                return m20526;
            }
        }
        return null;
    }
}
