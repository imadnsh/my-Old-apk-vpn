package com.unity3d.ads.adplayer;

import android.graphics.Rect;
import android.view.DisplayCutout;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.AbstractC8539yz;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a,\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001\u001a(\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0002\u001a&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0001\u001a6\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0001H\u0000\u001a6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0000\"\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m32050d2 = {"roundedCornerRadii", "", "Lkotlin/Pair;", "", "", "insets", "Landroid/view/WindowInsets;", "density", "", "CORNERS", "cornerRadii", "radii", "cutoutRects", "cutout", "Landroid/view/DisplayCutout;", "regionRects", "kind", "rects", "outwardDpRect", "left", "top", "right", "bottom", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidWebViewContainerKt {
    private static final List<String> CORNERS = Uv2.m7484S(C5126m4.e.f35834c, C5126m4.e.f35833b, C5126m4.e.f35836e, C5126m4.e.f35835d);

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<String, Integer>> cornerRadii(List<Integer> list) {
        List<String> list2 = CORNERS;
        Iterator<T> it = list2.iterator();
        List<Integer> list3 = list;
        Iterator<T> it2 = list3.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC8272uz.m35021t0(list2, 10), AbstractC8272uz.m35021t0(list3, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(AbstractC8323vk.m35202m("corner-radius-", (String) it.next()), Integer.valueOf(((Number) it2.next()).intValue())));
        }
        return arrayList;
    }

    public static final List<List<Integer>> cutoutRects(DisplayCutout displayCutout, float f) {
        List boundingRects = displayCutout != null ? displayCutout.getBoundingRects() : null;
        if (boundingRects == null) {
            boundingRects = C12994s00.f56619a;
        }
        List<Rect> list = boundingRects;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        for (Rect rect : list) {
            arrayList.add(outwardDpRect(rect.left, rect.top, rect.right, rect.bottom, f));
        }
        return arrayList;
    }

    public static final List<Integer> outwardDpRect(int i, int i2, int i3, int i4, float f) {
        int floor = (int) Math.floor(i / f);
        int floor2 = (int) Math.floor(i2 / f);
        return Uv2.m7484S(Integer.valueOf(floor), Integer.valueOf(floor2), Integer.valueOf(((int) Math.ceil(i3 / f)) - floor), Integer.valueOf(((int) Math.ceil(i4 / f)) - floor2));
    }

    public static final List<Pair<String, Integer>> regionRects(String str, List<? extends List<Integer>> list) {
        AbstractC10379bz0.m10865q(str, "kind");
        AbstractC10379bz0.m10865q(list, "rects");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            List m7484S = Uv2.m7484S("x", "y", "width", "height");
            Iterator it = m7484S.iterator();
            List list2 = (List) obj;
            Iterator it2 = list2.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(AbstractC8272uz.m35021t0(m7484S, 10), AbstractC8272uz.m35021t0(list2, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList2.add(new Pair(str + '-' + i + '-' + ((String) it.next()), Integer.valueOf(((Number) it2.next()).intValue())));
            }
            AbstractC8539yz.m36252x0(arrayList2, arrayList);
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x003f, code lost:
    
        r3 = r5.getRoundedCorner(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<kotlin.Pair<java.lang.String, java.lang.Integer>> roundedCornerRadii(android.view.WindowInsets r5, float r6) {
        /*
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2, r3, r4}
            java.util.List r1 = p000.Uv2.m7484S(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p000.AbstractC8272uz.m35021t0(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5c
            java.lang.Object r3 = r1.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r5 == 0) goto L4a
            android.view.RoundedCorner r3 = p000.EB2.m1820f(r5, r3)
            if (r3 == 0) goto L4a
            int r3 = p000.AbstractC9277Lo1.m4523d(r3)
            goto L4b
        L4a:
            r3 = r0
        L4b:
            float r3 = (float) r3
            float r3 = r3 / r6
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.add(r3)
            goto L2d
        L5c:
            java.util.List r5 = cornerRadii(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidWebViewContainerKt.roundedCornerRadii(android.view.WindowInsets, float):java.util.List");
    }
}
