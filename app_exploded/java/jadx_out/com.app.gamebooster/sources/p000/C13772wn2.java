package p000;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: wn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13772wn2 {

    /* renamed from: d */
    public static final ArrayList f59970d = new ArrayList();

    /* renamed from: a */
    public WeakHashMap f59971a;

    /* renamed from: b */
    public SparseArray f59972b;

    /* renamed from: c */
    public WeakReference f59973c;

    /* renamed from: a */
    public final View m35509a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f59971a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View m35509a = m35509a(viewGroup.getChildAt(childCount));
                if (m35509a != null) {
                    return m35509a;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(2131362594);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        throw AbstractC13186t92.m34590h(size, arrayList);
    }
}
