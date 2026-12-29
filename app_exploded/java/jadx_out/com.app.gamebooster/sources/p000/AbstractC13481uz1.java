package p000;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: uz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13481uz1 {

    /* renamed from: a */
    public static final ArrayList f58772a = new ArrayList();

    /* renamed from: b */
    public static final HashMap f58773b = new HashMap();

    /* renamed from: a */
    public static final View m35023a(View view, String str) {
        AbstractC10379bz0.m10865q(view, "root");
        Object tag = view.getTag(2131362649);
        if (AbstractC10379bz0.m10859k(tag instanceof String ? (String) tag : null, str)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                View m35023a = m35023a(childAt, str);
                if (m35023a != null) {
                    return m35023a;
                }
            }
        }
        return null;
    }
}
