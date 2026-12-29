package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.n0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3866n0 extends AbstractC4690 {

    /* renamed from: ﭸ */
    public static final String f30859 = StringFog.decrypt("JISSnGejTagTg5OHQ7U=\n", "cu336ybHPuA=\n");

    /* renamed from: ﮌ */
    public C3863m0 f30861;

    /* renamed from: ﮐ */
    public Class f30862;

    /* renamed from: ﺙ */
    public final C3851i0 f30865;

    /* renamed from: ﻐ */
    public C4160 f30867;

    /* renamed from: ﻛ */
    public final WeakHashMap f30868 = new WeakHashMap();

    /* renamed from: ﱡ */
    public final WeakHashMap f30864 = new WeakHashMap();

    /* renamed from: ﱟ */
    public final WeakHashMap f30863 = new WeakHashMap();

    /* renamed from: ﮉ */
    public final ArrayList f30860 = new ArrayList();

    /* renamed from: ﻏ */
    public final ViewOnLayoutChangeListenerC3848h0 f30866 = new ViewOnLayoutChangeListenerC3848h0(this);

    public C3866n0(JSONObject jSONObject, C4160 c4160) {
        this.f30861 = new C3863m0();
        this.f30861 = new C3863m0(jSONObject);
        this.f30867 = c4160;
        C3851i0 c3851i0 = new C3851i0(this);
        this.f30865 = c3851i0;
        C4424.m20767().m20769(c3851i0);
    }

    /* renamed from: ﾒ */
    public static void m20538(C3866n0 c3866n0, ArrayList arrayList) {
        int i;
        c3866n0.getClass();
        for (0; i < arrayList.size(); i + 1) {
            View view = (View) arrayList.get(i);
            C3863m0 c3863m0 = c3866n0.f30861;
            if (c3866n0.f30867 != null) {
                List<String> list = c3863m0.f30837;
                if (list != null && !list.isEmpty()) {
                    String name = view.getClass().getPackage().getName();
                    for (String str : list) {
                        if (TextUtils.isEmpty(str)) {
                            str = null;
                        } else {
                            List asList = Arrays.asList(str.split(StringFog.decrypt("dbVA\n", "LpsdX+I7s6E=\n")));
                            if (asList.size() > 3) {
                                str = TextUtils.join(StringFog.decrypt("hw==\n", "qUWrUNn/Np0=\n"), asList.subList(0, 3));
                            }
                        }
                        if (TextUtils.isEmpty(str) || !name.startsWith(str)) {
                        }
                    }
                }
                C4160 c4160 = c3866n0.f30867;
                C4671 c4671 = c4160.f31970;
                C4740 c4740 = c4160.f31969;
                C4431 c4431 = c4740.f34078;
                i = c4671.m20968(c4431, c4431.f32835, c4740, Collections.singletonList(view)).m20885() ? 0 : i + 1;
            }
            if (!c3863m0.f30846) {
                ArrayList arrayList2 = new ArrayList();
                AbstractC3869o0.m20550(view, WebView.class, null, false, c3863m0.f30844, c3863m0.f30840, c3863m0.f30838, arrayList2);
                if (view instanceof WebView) {
                    arrayList2.add((WebView) view);
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    WebView webView = (WebView) it.next();
                    if (c3866n0.f30864.get(webView) == null && webView.getClass().getName().startsWith(c3863m0.f30850)) {
                        C3802N0 c3802n0 = new C3802N0();
                        c3866n0.f30868.put(webView, c3802n0);
                        String str2 = c3863m0.f30849;
                        List asList2 = TextUtils.isEmpty(c3863m0.f30847) ? null : Arrays.asList(c3863m0.f30847.split(StringFog.decrypt("Ug==\n", "fou8/vpvCnE=\n")));
                        boolean z = c3863m0.f30843;
                        boolean z2 = c3863m0.f30848;
                        boolean z3 = c3863m0.f30842;
                        c3802n0.f30634 = z;
                        c3802n0.f30630 = new C3817V0(str2, z3);
                        c3802n0.f30633 = z2;
                        c3802n0.f30636 = asList2;
                        c3802n0.f33781 = new C3860l0(c3866n0);
                        c3802n0.m20480(webView);
                        c3802n0.f30635 = Integer.toHexString(webView.hashCode());
                        c3866n0.f30864.put(webView, c3866n0);
                    }
                }
            } else if (((C3866n0) c3866n0.f30864.get(view)) == null) {
                c3866n0.f30864.put(view, c3866n0);
                c3866n0.mo20477(IronSourceNetworkBridge.jsonObjectInit(), view, null);
            } else if (c3863m0.f30845) {
                c3866n0.mo20477(IronSourceNetworkBridge.jsonObjectInit(), view, null);
            }
        }
    }

    /* renamed from: ｋ */
    public final void m20539(View view) {
        Activity m20551;
        try {
            if (this.f30862 == null) {
                this.f30862 = Class.forName(this.f30861.f30851);
            }
            Activity mo21018 = AbstractC4768.m21015().mo21018();
            if (mo21018 == null) {
                return;
            }
            if (this.f30861.f30839.isEmpty() || (m20551 = AbstractC3869o0.m20551(view)) == null || !this.f30861.f30839.contains(m20551.getClass().getName())) {
                AbstractC3865n.m20536(new C3857k0(this, mo21018, view));
            }
        } catch (Throwable th) {
            AbstractC4050.m20618(f30859, StringFog.decrypt("wWpoJfzCIUPwbHMk6cIlSuVraWo=\n", "hBgaSo7iRiY=\n") + this.f30861.f30851 + StringFog.decrypt("O+37\n", "G8DbWNuyrzk=\n") + th.getLocalizedMessage());
            m20540();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690
    /* renamed from: ﾒ */
    public final /* bridge */ /* synthetic */ String mo20479(Object obj) {
        return null;
    }

    /* renamed from: ﾒ */
    public final void m20540() {
        this.f33781 = null;
        C4424.m20767().m20768(this.f30865);
        HashSet hashSet = new HashSet(this.f30863.keySet());
        this.f30863.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((View) it.next()).removeOnLayoutChangeListener(this.f30866);
        }
    }
}
