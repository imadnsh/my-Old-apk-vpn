package p000;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: rt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12975rt2 extends WindowInsetsAnimation$Callback {

    /* renamed from: a */
    public final AbstractC12320nt2 f56516a;

    /* renamed from: b */
    public List f56517b;

    /* renamed from: c */
    public ArrayList f56518c;

    /* renamed from: d */
    public final HashMap f56519d;

    public C12975rt2(AbstractC12320nt2 abstractC12320nt2) {
        super(abstractC12320nt2.getDispatchMode());
        this.f56519d = new HashMap();
        this.f56516a = abstractC12320nt2;
    }

    /* renamed from: a */
    public final C13464ut2 m33990a(WindowInsetsAnimation windowInsetsAnimation) {
        C13464ut2 c13464ut2 = (C13464ut2) this.f56519d.get(windowInsetsAnimation);
        if (c13464ut2 == null) {
            c13464ut2 = new C13464ut2(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c13464ut2.f58704a = new C13138st2(windowInsetsAnimation);
            }
            this.f56519d.put(windowInsetsAnimation, c13464ut2);
        }
        return c13464ut2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f56516a.onEnd(m33990a(windowInsetsAnimation));
        this.f56519d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f56516a.onPrepare(m33990a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f56518c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f56518c = arrayList2;
            this.f56517b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation m35421j = AbstractC13726wX1.m35421j(list.get(size));
            C13464ut2 m33990a = m33990a(m35421j);
            fraction = m35421j.getFraction();
            m33990a.f58704a.mo34465e(fraction);
            this.f56518c.add(m33990a);
        }
        return this.f56516a.onProgress(Qt2.m6113g(null, windowInsets), this.f56517b).m6118f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C12157mt2 onStart = this.f56516a.onStart(m33990a(windowInsetsAnimation), new C12157mt2(bounds));
        onStart.getClass();
        AbstractC13726wX1.m35424m();
        return AbstractC13726wX1.m35419h(onStart.f52807a.m6815e(), onStart.f52808b.m6815e());
    }
}
