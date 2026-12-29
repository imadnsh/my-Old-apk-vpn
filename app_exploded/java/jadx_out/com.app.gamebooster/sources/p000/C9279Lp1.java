package p000;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* renamed from: Lp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9279Lp1 {

    /* renamed from: a */
    public final Object f8964a;

    /* renamed from: b */
    public final C11437iV1 f8965b;

    /* renamed from: c */
    public final int f8966c;

    /* renamed from: d */
    public final int f8967d;

    /* renamed from: e */
    public final int f8968e;

    /* renamed from: f */
    public int f8969f;

    public C9279Lp1(List list, C11437iV1 c11437iV1) {
        MotionEvent m4548a;
        this.f8964a = list;
        this.f8965b = c11437iV1;
        int i = 0;
        this.f8966c = (Build.VERSION.SDK_INT < 29 || (m4548a = m4548a()) == null) ? 0 : m4548a.getClassification();
        MotionEvent m4548a2 = m4548a();
        this.f8967d = m4548a2 != null ? m4548a2.getButtonState() : 0;
        MotionEvent m4548a3 = m4548a();
        this.f8968e = m4548a3 != null ? m4548a3.getMetaState() : 0;
        MotionEvent m4548a4 = m4548a();
        if (m4548a4 != null) {
            int actionMasked = m4548a4.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i = 6;
                                break;
                            case 9:
                                i = 4;
                                break;
                            case 10:
                                i = 5;
                                break;
                        }
                    }
                    i = 3;
                }
                i = 2;
            }
            i = 1;
        } else {
            int size = list.size();
            while (i < size) {
                C9765Up1 c9765Up1 = (C9765Up1) list.get(i);
                if (AbstractC12586pY0.m33281i(c9765Up1)) {
                    i = 2;
                } else if (AbstractC12586pY0.m33279g(c9765Up1)) {
                    i = 1;
                } else {
                    i++;
                }
            }
            i = 3;
        }
        this.f8969f = i;
    }

    /* renamed from: a */
    public final MotionEvent m4548a() {
        C11437iV1 c11437iV1 = this.f8965b;
        if (c11437iV1 != null) {
            return (MotionEvent) ((C9076Hw0) c11437iV1.f47149d).f6091c;
        }
        return null;
    }
}
