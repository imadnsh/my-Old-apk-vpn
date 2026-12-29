package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Τ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4052 extends AbstractC4690 {

    /* renamed from: ﻏ */
    public C4161 f31598;

    /* renamed from: ﻐ */
    public AbstractViewOnLayoutChangeListenerC3800M0 f31599;

    /* renamed from: ﻛ */
    public final WeakHashMap f31600 = new WeakHashMap();

    /* renamed from: ﺙ */
    public C4063 f31597 = new C4063();

    static {
        StringFog.decrypt("ZU2/UDVXDQxGVpJYDlURDU9doQ==\n", "IzjTPEY0f2k=\n");
    }

    public AbstractC4052(C4161 c4161) {
        this.f31598 = c4161;
    }

    /* renamed from: ﻛ */
    public final void m20631(Object obj) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        C3823Y0 c3823y0 = m20632(obj).f30632;
        mo20505(jsonObjectInit, c3823y0 != null ? (WebView) c3823y0.f30747.f30649.get() : null, obj);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690, com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4237
    /* renamed from: ｋ */
    public final void mo20477(JSONObject jSONObject, View view, Object obj) {
        mo20475(jSONObject, (WebView) view, obj);
    }

    /* renamed from: ﾇ */
    public abstract View mo20527(Object obj);

    /* renamed from: ﾇ */
    public abstract AbstractViewOnLayoutChangeListenerC3800M0 mo20528();

    /* renamed from: ﾇ */
    public abstract void mo20529(Object obj, ArrayList arrayList);

    /* renamed from: ﾒ */
    public abstract InterfaceC4237 mo20530();

    /* renamed from: ﾒ */
    public final void m20634(JSONObject jSONObject, Object obj, String str) {
        C4063 c4063 = this.f31597;
        boolean z = c4063.f31714 && !TextUtils.isEmpty(c4063.f31717);
        AbstractViewOnLayoutChangeListenerC3800M0 m20632 = m20632(obj);
        if (m20632 == null) {
            m20632 = mo20528();
            if (this.f31597.f31709) {
                this.f31600.put(obj, m20632);
            } else {
                this.f31599 = m20632;
            }
            m20632.f33781 = mo20530();
        }
        for (WebView webView : m20632.f30631.keySet()) {
            webView.removeOnLayoutChangeListener(m20632);
            C3823Y0 c3823y0 = (C3823Y0) m20632.f30631.get(webView);
            Iterator it = m20632.f30629.iterator();
            while (it.hasNext()) {
                c3823y0.f30746.remove((InterfaceC3979) it.next());
            }
        }
        m20632.f30629.clear();
        m20632.f30632 = null;
        m20632.f30631.clear();
        C4063 c40632 = this.f31597;
        String str2 = c40632.f31717;
        List list = c40632.f31716;
        boolean z2 = c40632.f31711;
        boolean z3 = c40632.f31710;
        m20632.f30634 = z;
        m20632.f30630 = new C3817V0(str2, z3);
        m20632.f30633 = z2;
        m20632.f30636 = list;
        m20632.f30635 = str;
        if (!this.f31597.f31712) {
            super.mo20477(jSONObject, null, obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        mo20529(obj, arrayList);
        List arrayList2 = new ArrayList();
        C4161 c4161 = this.f31598;
        if (c4161 != null) {
            try {
                C4671 c4671 = c4161.f31973;
                C4740 c4740 = c4161.f31971;
                C4431 c4431 = c4740.f34078;
                arrayList2 = (List) c4671.m20968(c4431, c4431.f32835, c4740, Collections.singletonList(obj)).f33461;
            } catch (Exception unused) {
                AbstractC4050.m20618(StringFog.decrypt("JZqXE8pN/HI7lokI20bYZA==\n", "d//6fL4ovRY=\n"), StringFog.decrypt("5dARRIBEzQHU1gpFlUTdAcL0Ck6FF4oC0s0OCw==\n", "oKJjK/JkqmQ=\n") + c4161.f31972);
                arrayList2 = null;
            }
        }
        String str3 = AbstractC3929.f31263;
        HashSet hashSet = new HashSet(arrayList);
        if (arrayList2 != null) {
            hashSet.addAll(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(hashSet);
        if (arrayList3.isEmpty() || this.f31597.f31713) {
            View mo20527 = mo20527(obj);
            if (mo20527 != null) {
                mo20527.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC4088(this, obj));
            }
            if (arrayList3.isEmpty()) {
                super.mo20477(jSONObject, null, obj);
                return;
            }
        }
        if (this.f31597.f31708) {
            AbstractC3865n.f30858.post(new RunnableC4066(this, obj, arrayList3, jSONObject));
        } else {
            m20633(obj, arrayList3);
            super.mo20477(jSONObject, (WebView) arrayList3.get(0), obj);
        }
    }

    /* renamed from: ｋ */
    public final AbstractViewOnLayoutChangeListenerC3800M0 m20632(Object obj) {
        if (this.f31597.f31709) {
            return (AbstractViewOnLayoutChangeListenerC3800M0) this.f31600.get(obj);
        }
        return this.f31599;
    }

    /* renamed from: ﾒ */
    public static void m20630(AbstractC4052 abstractC4052, JSONObject jSONObject, WebView webView, Object obj) {
        super.mo20477(jSONObject, webView, obj);
    }

    /* renamed from: ﾒ */
    public final void m20633(Object obj, ArrayList arrayList) {
        AbstractViewOnLayoutChangeListenerC3800M0 m20632 = m20632(obj);
        m20632.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m20632.m20480((WebView) it.next());
        }
        if (this.f31597.f31715) {
            m20632(obj).f30635 = Integer.toHexString(((WebView) arrayList.get(0)).hashCode());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690
    /* renamed from: ﾒ */
    public final String mo20479(Object obj) {
        return m20632(obj).f30635;
    }
}
