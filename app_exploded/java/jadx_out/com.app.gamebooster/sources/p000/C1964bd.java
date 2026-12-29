package p000;

import android.os.Looper;
import java.util.ArrayList;

/* renamed from: bd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1964bd {

    /* renamed from: i */
    public static final ThreadLocal f21887i = new ThreadLocal();

    /* renamed from: e */
    public final C11197gz2 f21892e;

    /* renamed from: h */
    public C9568Qz0 f21895h;

    /* renamed from: a */
    public final C10456cU1 f21888a = new C10456cU1(0);

    /* renamed from: b */
    public final ArrayList f21889b = new ArrayList();

    /* renamed from: c */
    public final K71 f21890c = new K71(this, 5);

    /* renamed from: d */
    public final RunnableC7512k5 f21891d = new RunnableC7512k5(this, 5);

    /* renamed from: f */
    public boolean f21893f = false;

    /* renamed from: g */
    public float f21894g = 1.0f;

    public C1964bd(C11197gz2 c11197gz2) {
        this.f21892e = c11197gz2;
    }

    /* renamed from: a */
    public final boolean m10676a() {
        C11197gz2 c11197gz2 = this.f21892e;
        c11197gz2.getClass();
        return Thread.currentThread() == ((Looper) c11197gz2.f45980c).getThread();
    }
}
