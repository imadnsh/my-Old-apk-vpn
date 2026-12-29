package p000;

import android.app.Activity;
import android.util.TypedValue;
import android.view.Window;
import java.util.LinkedHashMap;

/* renamed from: YY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1625YY {

    /* renamed from: a */
    public static final LinkedHashMap f18654a = new LinkedHashMap();

    /* renamed from: b */
    public static boolean f18655b;

    /* renamed from: c */
    public static boolean f18656c;

    /* renamed from: a */
    public static Wt2 m8633a(Window window) {
        Wt2 wt2 = new Wt2(window, window.getDecorView());
        wt2.f17239a.mo6493n();
        if (f18655b) {
            wt2.m8033a(1);
        } else {
            wt2.m8035c(1);
        }
        if (f18656c) {
            wt2.m8033a(2);
            return wt2;
        }
        wt2.m8035c(2);
        return wt2;
    }

    /* renamed from: b */
    public static boolean m8634b(Activity activity) {
        return m8635c(activity, 2130969094) || (activity.getWindow().getDecorView().getResources().getConfiguration().uiMode & 48) != 32;
    }

    /* renamed from: c */
    public static boolean m8635c(Activity activity, int i) {
        Integer valueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = f18654a;
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            TypedValue typedValue = new TypedValue();
            obj = Boolean.valueOf(activity.getTheme().resolveAttribute(i, typedValue, true) && typedValue.data != 0);
            linkedHashMap.put(valueOf, obj);
        }
        return ((Boolean) obj).booleanValue();
    }
}
