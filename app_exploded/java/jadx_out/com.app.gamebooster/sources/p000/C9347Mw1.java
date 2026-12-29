package p000;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;

/* renamed from: Mw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9347Mw1 {

    /* renamed from: a */
    public final SparseArray f9756a = new SparseArray();

    /* renamed from: b */
    public final SparseArray f9757b = new SparseArray();

    /* renamed from: c */
    public final SparseArray f9758c = new SparseArray();

    /* renamed from: a */
    public final synchronized boolean m4852a(int i, int i2, int i3) {
        boolean z;
        AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) this.f9756a.get(i);
        if (abstractC11627jg0 != null) {
            m4853b(abstractC11627jg0);
            abstractC11627jg0.f50209j = i3;
            m4858g(i2, abstractC11627jg0);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public final synchronized void m4853b(AbstractC11627jg0 abstractC11627jg0) {
        try {
            Integer num = (Integer) this.f9757b.get(abstractC11627jg0.f50203d);
            if (num != null) {
                this.f9757b.remove(abstractC11627jg0.f50203d);
                ArrayList arrayList = (ArrayList) this.f9758c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(abstractC11627jg0);
                    }
                    if (arrayList.size() == 0) {
                        this.f9758c.remove(num.intValue());
                    }
                }
            }
            if (abstractC11627jg0.f50204e != null) {
                UiThreadUtil.runOnUiThread(new RunnableC11301hg0(1, abstractC11627jg0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final synchronized void m4854c(int i) {
        AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) this.f9756a.get(i);
        if (abstractC11627jg0 != null) {
            m4853b(abstractC11627jg0);
            this.f9756a.remove(i);
        }
    }

    /* renamed from: d */
    public final synchronized AbstractC11627jg0 m4855d(int i) {
        return (AbstractC11627jg0) this.f9756a.get(i);
    }

    /* renamed from: e */
    public final synchronized ArrayList m4856e(View view) {
        ArrayList arrayList;
        int id = view.getId();
        synchronized (this) {
            arrayList = (ArrayList) this.f9758c.get(id);
        }
        return arrayList;
        return arrayList;
    }

    /* renamed from: f */
    public final synchronized void m4857f(AbstractC11627jg0 abstractC11627jg0) {
        this.f9756a.put(abstractC11627jg0.f50203d, abstractC11627jg0);
    }

    /* renamed from: g */
    public final synchronized void m4858g(int i, AbstractC11627jg0 abstractC11627jg0) {
        try {
            if (this.f9757b.get(abstractC11627jg0.f50203d) != null) {
                throw new IllegalStateException(("Handler " + abstractC11627jg0 + " already attached").toString());
            }
            this.f9757b.put(abstractC11627jg0.f50203d, Integer.valueOf(i));
            Object obj = this.f9758c.get(i);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(abstractC11627jg0);
                this.f9758c.put(i, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(abstractC11627jg0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
