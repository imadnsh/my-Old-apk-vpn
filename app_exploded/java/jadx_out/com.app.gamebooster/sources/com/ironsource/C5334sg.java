package com.ironsource;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC9327Mm1;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.Uv2;

/* renamed from: com.ironsource.sg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5334sg {

    /* renamed from: a */
    public static final C5334sg f37810a = new C5334sg();

    /* renamed from: b */
    private static final String f37811b = ",";

    /* renamed from: c */
    private static final String f37812c = "[";

    /* renamed from: d */
    private static final String f37813d = "]";

    /* renamed from: e */
    private static final int f37814e = 118;

    private C5334sg() {
    }

    /* renamed from: a */
    public final List<Object> m24190a(Object... objArr) {
        AbstractC10379bz0.m10865q(objArr, "items");
        return Uv2.m7484S(Arrays.copyOf(objArr, objArr.length));
    }

    /* renamed from: b */
    public final String m24191b(List<? extends Object> list) {
        AbstractC10379bz0.m10865q(list, "methodArgs");
        String str = new String();
        for (Object obj : list) {
            str = ((Object) (((Object) str) + (obj instanceof List ? f37810a.m24186a((List<?>) obj) : f37810a.m24185a(obj)))) + f37811b;
        }
        return AbstractC13814x12.m35607S0(str, f37811b);
    }

    /* renamed from: a */
    private final String m24186a(List<?> list) {
        Iterator<?> it = list.iterator();
        String str = "[";
        while (it.hasNext()) {
            str = ((Object) str) + f37810a.m24185a(it.next()) + f37811b;
        }
        return ((Object) AbstractC13814x12.m35607S0(str, f37811b)) + "]";
    }

    /* renamed from: a */
    private final String m24185a(Object obj) {
        if (obj instanceof String) {
            return AbstractC9327Mm1.m4810q(obj, "'", "'");
        }
        return String.valueOf(obj);
    }

    /* renamed from: a */
    public final AdInfo m24188a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "<this>");
        return new AdInfo(new C5216o9(c12400oN0), null);
    }

    /* renamed from: a */
    public final IronSourceError m24189a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "<this>");
        IronSourceError ironSourceError = c12235nN0.f53176a;
        return new IronSourceError(ironSourceError != null ? ironSourceError.getErrorCode() : 0, c12235nN0.m32696a());
    }

    /* renamed from: a */
    public final ViewGroup.LayoutParams m24187a(Context context) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        layoutParams.bottomMargin = m24184a(context, 118);
        return layoutParams;
    }

    /* renamed from: a */
    private final int m24184a(Context context, int i) {
        Resources resources;
        DisplayMetrics displayMetrics;
        return (int) (i * ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : displayMetrics.density));
    }
}
