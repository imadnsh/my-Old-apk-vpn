package p000;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class FV0 {

    /* renamed from: a */
    public int f4281a;

    /* renamed from: b */
    public int f4282b;

    /* renamed from: c */
    public int f4283c;

    /* renamed from: d */
    public Object f4284d;

    public FV0() {
        if (C9695Th1.f14922a == null) {
            C9695Th1.f14922a = new C9695Th1();
        }
    }

    /* renamed from: a */
    public int m2293a(int i) {
        if (i < this.f4283c) {
            return ((ByteBuffer) this.f4284d).getShort(this.f4282b + i);
        }
        return 0;
    }

    /* renamed from: b */
    public void m2294b() {
        if (((GV0) this.f4284d).f5036h != this.f4283c) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public abstract Object mo2295c(View view);

    /* renamed from: d */
    public abstract void mo2296d(View view, Object obj);

    /* renamed from: e */
    public void m2297e() {
        while (true) {
            int i = this.f4281a;
            GV0 gv0 = (GV0) this.f4284d;
            if (i >= gv0.f5034f || gv0.f5031c[i] >= 0) {
                return;
            } else {
                this.f4281a = i + 1;
            }
        }
    }

    /* renamed from: f */
    public void m2298f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f4282b) {
            mo2296d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f4282b) {
            tag = mo2295c(view);
        } else {
            tag = view.getTag(this.f4281a);
            if (!((Class) this.f4284d).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo2299g(tag, obj)) {
            C0134C2 m35845e = AbstractC13935xn2.m35845e(view);
            if (m35845e == null) {
                m35845e = new C0134C2();
            }
            AbstractC13935xn2.m35857q(view, m35845e);
            view.setTag(this.f4281a, obj);
            AbstractC13935xn2.m35850j(this.f4283c, view);
        }
    }

    /* renamed from: g */
    public abstract boolean mo2299g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f4281a < ((GV0) this.f4284d).f5034f;
    }

    public void remove() {
        GV0 gv0 = (GV0) this.f4284d;
        m2294b();
        if (this.f4282b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        gv0.m2640c();
        gv0.m2649n(this.f4282b);
        this.f4282b = -1;
        this.f4283c = gv0.f5036h;
    }
}
