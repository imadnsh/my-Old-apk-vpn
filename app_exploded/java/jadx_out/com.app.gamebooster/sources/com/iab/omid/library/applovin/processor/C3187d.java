package com.iab.omid.library.applovin.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.applovin.processor.InterfaceC3184a;
import com.iab.omid.library.applovin.utils.C3193c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.processor.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C3187d implements InterfaceC3184a {

    /* renamed from: a */
    private final int[] f27696a = new int[2];

    @TargetApi(21)
    /* renamed from: b */
    private void m16994b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC3184a.a aVar, boolean z) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            ArrayList arrayList = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
            if (arrayList == null) {
                arrayList = new ArrayList();
                hashMap.put(Float.valueOf(childAt.getZ()), arrayList);
            }
            arrayList.add(childAt);
        }
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) hashMap.get((Float) it.next())).iterator();
            while (it2.hasNext()) {
                aVar.mo16989a((View) it2.next(), this, jSONObject, z);
            }
        }
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC3184a
    /* renamed from: a */
    public JSONObject mo16987a(View view) {
        if (view == null) {
            return C3193c.m17044a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f27696a);
        int[] iArr = this.f27696a;
        return C3193c.m17044a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC3184a
    /* renamed from: a */
    public void mo16988a(View view, JSONObject jSONObject, InterfaceC3184a.a aVar, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z) {
                m16994b(viewGroup, jSONObject, aVar, z2);
            } else {
                m16993a(viewGroup, jSONObject, aVar, z2);
            }
        }
    }

    /* renamed from: a */
    private void m16993a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC3184a.a aVar, boolean z) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            aVar.mo16989a(viewGroup.getChildAt(i), this, jSONObject, z);
        }
    }
}
