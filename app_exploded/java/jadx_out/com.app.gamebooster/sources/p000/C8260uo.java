package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* renamed from: uo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8260uo implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f58655a;

    /* renamed from: b */
    public final Object f58656b;

    /* renamed from: c */
    public final Object f58657c;

    public /* synthetic */ C8260uo(int i, Object obj, Object obj2) {
        this.f58655a = i;
        this.f58656b = obj;
        this.f58657c = obj2;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f58655a) {
            case 0:
                return ((NH1) this.f58656b).mo225a(obj, c8721Bg1);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        boolean z;
        C12547pE1 c12547pE1;
        I20 i20;
        switch (this.f58655a) {
            case 0:
                JH1 mo226b = ((NH1) this.f58656b).mo226b(obj, i, i2, c8721Bg1);
                Resources resources = (Resources) this.f58657c;
                if (mo226b == null) {
                    return null;
                }
                return new C0726Ko(resources, mo226b);
            case 1:
                JH1 m5999c = ((QH1) this.f58656b).m5999c((Uri) obj, c8721Bg1);
                if (m5999c == null) {
                    return null;
                }
                return AbstractC10216az0.m10510f((InterfaceC0655Jo) this.f58657c, (Drawable) ((C13423ug0) m5999c).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof C12547pE1) {
                    c12547pE1 = (C12547pE1) inputStream;
                    z = false;
                } else {
                    z = true;
                    c12547pE1 = new C12547pE1(inputStream, (C13210tK0) this.f58657c);
                }
                ArrayDeque arrayDeque = I20.f6159c;
                synchronized (arrayDeque) {
                    i20 = (I20) arrayDeque.poll();
                }
                if (i20 == null) {
                    i20 = new I20();
                }
                I20 i202 = i20;
                i202.f6160a = c12547pE1;
                C0069B1 c0069b1 = new C0069B1(i202);
                C11250hJ1 c11250hJ1 = new C11250hJ1(c12547pE1, i202);
                try {
                    C0295EV c0295ev = (C0295EV) this.f58656b;
                    C0726Ko m1897a = c0295ev.m1897a(new C7473jU(c0069b1, c0295ev.f3431d, c0295ev.f3430c), i, i2, c8721Bg1, c11250hJ1);
                    i202.f6161b = null;
                    i202.f6160a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(i202);
                    }
                    if (z) {
                        c12547pE1.release();
                    }
                    return m1897a;
                } catch (Throwable th) {
                    i202.f6161b = null;
                    i202.f6160a = null;
                    ArrayDeque arrayDeque2 = I20.f6159c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(i202);
                        if (!z) {
                            throw th;
                        }
                        c12547pE1.release();
                        throw th;
                    }
                }
        }
    }

    public C8260uo(Resources resources, NH1 nh1) {
        this.f58655a = 0;
        this.f58657c = resources;
        this.f58656b = nh1;
    }
}
