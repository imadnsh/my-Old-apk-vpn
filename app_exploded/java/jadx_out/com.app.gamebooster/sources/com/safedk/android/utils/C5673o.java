package com.safedk.android.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.brandsafety.C5628o;
import com.safedk.android.internal.C5649b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.safedk.android.utils.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5673o {
    /* renamed from: a */
    public static Activity m27028a(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static List<View> m27030b(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            arrayList2.addAll(m27030b(viewGroup.getChildAt(i)));
        }
        return arrayList2;
    }

    /* renamed from: a */
    public static Activity m27029a(C5628o c5628o) {
        if (c5628o.f40517ak) {
            return C5649b.getInstance().getForegroundActivity();
        }
        if (c5628o.f40523aq != null && c5628o.f40523aq.get() != null) {
            return c5628o.f40523aq.get();
        }
        return null;
    }
}
