package p000;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ee2 {

    /* renamed from: g */
    public static final Ee2 f3543g = new Ee2();

    /* renamed from: h */
    public static final Handler f3544h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public static Handler f3545i = null;

    /* renamed from: j */
    public static final RunnableC1172RZ f3546j = new RunnableC1172RZ(2);

    /* renamed from: k */
    public static final RunnableC1172RZ f3547k = new RunnableC1172RZ(4);

    /* renamed from: f */
    public long f3553f;

    /* renamed from: a */
    public final ArrayList f3548a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f3549b = new ArrayList();

    /* renamed from: d */
    public final Ew2 f3551d = new Ew2();

    /* renamed from: c */
    public final PH1 f3550c = new PH1(9);

    /* renamed from: e */
    public final C11250hJ1 f3552e = new C11250hJ1(new C12555pI1(16));

    /* renamed from: b */
    public static void m1934b() {
        if (f3545i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f3545i = handler;
            handler.post(f3546j);
            f3545i.postDelayed(f3547k, 200L);
        }
    }

    /* renamed from: a */
    public final void m1935a(View view, QU1 qu1, JSONObject jSONObject, boolean z) {
        String str;
        if (AbstractC10853et2.m29215a(view) == null) {
            Ew2 ew2 = this.f3551d;
            char c = ew2.f3860d.contains(view) ? (char) 1 : ew2.f3865i ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject m6043c = qu1.m6043c(view);
            Wx2.m8089c(jSONObject, m6043c);
            HashMap hashMap = ew2.f3857a;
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
                    m6043c.put("adSessionId", str);
                } catch (JSONException e) {
                    Log.e("OMIDLIB", "Error with setting ad session id", e);
                }
                WeakHashMap weakHashMap = ew2.f3864h;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z2 = true;
                }
                try {
                    m6043c.put("hasWindowFocus", Boolean.valueOf(z2));
                } catch (JSONException e2) {
                    Log.e("OMIDLIB", "Error with setting has window focus", e2);
                }
                ew2.f3865i = true;
                return;
            }
            GD0.m2537s(ew2.f3858b.get(view));
            boolean z3 = c == 1;
            qu1.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i = 0;
                if (!z3) {
                    while (i < viewGroup.getChildCount()) {
                        m1935a(viewGroup.getChildAt(i), qu1, m6043c, z);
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
                        m1935a((View) it2.next(), qu1, m6043c, z);
                    }
                }
            }
        }
    }
}
