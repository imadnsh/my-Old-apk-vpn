package p000;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2033cg {

    /* renamed from: a */
    public int f22698a = 0;

    /* renamed from: b */
    public float f22699b = -1.0f;

    /* renamed from: c */
    public float f22700c = -1.0f;

    /* renamed from: d */
    public float f22701d = -1.0f;

    /* renamed from: e */
    public int[] f22702e = new int[0];

    /* renamed from: f */
    public boolean f22703f = false;

    /* renamed from: g */
    public final TextView f22704g;

    /* renamed from: h */
    public final Context f22705h;

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public C2033cg(TextView textView) {
        this.f22704g = textView;
        this.f22705h = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            new C1771ag();
        } else {
            new C1700Zf();
        }
    }

    /* renamed from: a */
    public static int[] m11120a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    public final boolean m11121b() {
        return !(this.f22704g instanceof C8115sf);
    }
}
