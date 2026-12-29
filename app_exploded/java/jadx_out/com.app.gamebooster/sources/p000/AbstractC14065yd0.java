package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: yd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC14065yd0 {

    /* renamed from: a */
    public static final C8822Dd0 f61304a = new C8822Dd0();

    /* renamed from: b */
    public static final AbstractC8930Fd0 f61305b;

    static {
        AbstractC8930Fd0 abstractC8930Fd0 = null;
        try {
            abstractC8930Fd0 = (AbstractC8930Fd0) C9200Kd0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f61305b = abstractC8930Fd0;
    }

    /* renamed from: a */
    public static final void m36166a(int i, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "views");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
