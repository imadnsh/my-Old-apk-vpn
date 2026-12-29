package p000;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fe2 {

    /* renamed from: g */
    public static final Fe2 f4435g = new Fe2();

    /* renamed from: h */
    public static final Handler f4436h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public static Handler f4437i = null;

    /* renamed from: j */
    public static final RunnableC1172RZ f4438j = new RunnableC1172RZ(3);

    /* renamed from: k */
    public static final RunnableC1172RZ f4439k = new RunnableC1172RZ(5);

    /* renamed from: c */
    public final HU1 f4442c;

    /* renamed from: e */
    public final C11254hL1 f4444e;

    /* renamed from: f */
    public long f4445f;

    /* renamed from: a */
    public final ArrayList f4440a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f4441b = new ArrayList();

    /* renamed from: d */
    public final C0575Ij f4443d = new C0575Ij();

    public Fe2() {
        HU1 hu1 = new HU1();
        GU1 gu1 = new GU1(7);
        hu1.f5806a = gu1;
        hu1.f5807b = new C13340u62(gu1);
        this.f4442c = hu1;
        C12555pI1 c12555pI1 = new C12555pI1(15);
        C11254hL1 c11254hL1 = new C11254hL1();
        c11254hL1.f46235b = c12555pI1;
        this.f4444e = c11254hL1;
    }

    /* renamed from: b */
    public static void m2326b() {
        if (f4437i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f4437i = handler;
            handler.post(f4438j);
            f4437i.postDelayed(f4439k, 200L);
        }
    }

    /* renamed from: a */
    public final void m2327a(View view, GU1 gu1, JSONObject jSONObject, boolean z) {
        String str;
        if (Vs2.m7769a(view) == null) {
            C0575Ij c0575Ij = this.f4443d;
            char c = ((HashSet) c0575Ij.f6553e).contains(view) ? (char) 1 : c0575Ij.f6549a ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject m2631a = gu1.m2631a(view);
            Ux2.m7543c(jSONObject, m2631a);
            HashMap hashMap = (HashMap) c0575Ij.f6550b;
            if (hashMap.size() == 0) {
                str = null;
            } else {
                String str2 = (String) hashMap.get(view);
                if (str2 != null) {
                    hashMap.remove(view);
                }
                str = str2;
            }
            boolean z2 = false;
            if (str != null) {
                try {
                    m2631a.put("adSessionId", str);
                } catch (JSONException e) {
                    Log.e("OMIDLIB", "Error with setting ad session id", e);
                }
                WeakHashMap weakHashMap = (WeakHashMap) c0575Ij.f6558j;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z2 = true;
                }
                try {
                    m2631a.put("hasWindowFocus", Boolean.valueOf(z2));
                } catch (JSONException e2) {
                    Log.e("OMIDLIB", "Error with setting has window focus", e2);
                }
                boolean contains = ((HashSet) c0575Ij.f6557i).contains(str);
                Boolean valueOf = Boolean.valueOf(contains);
                if (contains) {
                    try {
                        m2631a.put("isPipActive", valueOf);
                    } catch (JSONException e3) {
                        Log.e("OMIDLIB", "Error with setting is picture-in-picture active", e3);
                    }
                }
                c0575Ij.f6549a = true;
                return;
            }
            GD0.m2537s(((HashMap) c0575Ij.f6551c).get(view));
            boolean z3 = c == 1;
            gu1.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i = 0;
                if (!z3) {
                    while (i < viewGroup.getChildCount()) {
                        m2327a(viewGroup.getChildAt(i), gu1, m2631a, z);
                        i++;
                    }
                    return;
                }
                HashMap hashMap2 = new HashMap();
                while (i < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i);
                    ArrayList arrayList = (ArrayList) hashMap2.get(Float.valueOf(childAt.getZ()));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap2.put(Float.valueOf(childAt.getZ()), arrayList);
                    }
                    arrayList.add(childAt);
                    i++;
                }
                ArrayList arrayList2 = new ArrayList(hashMap2.keySet());
                Collections.sort(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((ArrayList) hashMap2.get((Float) it.next())).iterator();
                    while (it2.hasNext()) {
                        m2327a((View) it2.next(), gu1, m2631a, z);
                    }
                }
            }
        }
    }
}
