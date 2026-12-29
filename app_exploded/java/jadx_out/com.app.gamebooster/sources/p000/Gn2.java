package p000;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Gn2 {

    /* renamed from: a */
    public final TC1 f5245a;

    /* renamed from: b */
    public int f5246b;

    /* renamed from: c */
    public int[] f5247c;

    public Gn2(TC1 tc1) {
        this.f5245a = tc1;
    }

    /* renamed from: a */
    public final int m2790a(int i, int i2) {
        TC1 tc1;
        int[] iArr = this.f5247c;
        if (iArr != null && (i2 >= iArr.length || iArr[i2] >= i)) {
            AbstractC13498v50.m35075u("ReactNative", "getChildDrawingOrder index out of bounds! Please check any custom view manipulations you may have done. childCount = %d, index = %d", Integer.valueOf(i), Integer.valueOf(i2));
            m2791b();
        }
        if (iArr == null) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                tc1 = this.f5245a;
                if (i3 >= i) {
                    break;
                }
                arrayList.add(tc1.getChildAt(i3));
                i3++;
            }
            AbstractC8471xz.m35964w0(arrayList, new C0880NA(new NQ1(6), 5));
            int[] iArr2 = new int[i];
            for (int i4 = 0; i4 < i; i4++) {
                Object obj = arrayList.get(i4);
                AbstractC10379bz0.m10864p(obj, "get(...)");
                iArr2[i4] = tc1.indexOfChild((View) obj);
            }
            this.f5247c = iArr2;
            iArr = iArr2;
        }
        return iArr[i2];
    }

    /* renamed from: b */
    public final void m2791b() {
        this.f5246b = 0;
        TC1 tc1 = this.f5245a;
        int childCount = tc1.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tc1.getChildAt(i);
            ViewGroupManager.Companion.getClass();
            if (Hn2.m3323a(childAt) != null) {
                this.f5246b++;
            }
        }
        this.f5247c = null;
    }
}
