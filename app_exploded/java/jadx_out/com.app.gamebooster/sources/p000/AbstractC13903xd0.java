package p000;

import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import java.util.ArrayList;

/* renamed from: xd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC13903xd0 {

    /* renamed from: a */
    public ArrayList f60475a;

    /* renamed from: b */
    public int f60476b;

    /* renamed from: c */
    public int f60477c;

    /* renamed from: d */
    public int f60478d;

    /* renamed from: e */
    public int f60479e;

    /* renamed from: f */
    public int f60480f;

    /* renamed from: g */
    public boolean f60481g;

    /* renamed from: h */
    public boolean f60482h;

    /* renamed from: i */
    public String f60483i;

    /* renamed from: j */
    public int f60484j;

    /* renamed from: k */
    public CharSequence f60485k;

    /* renamed from: l */
    public int f60486l;

    /* renamed from: m */
    public CharSequence f60487m;

    /* renamed from: n */
    public ArrayList f60488n;

    /* renamed from: o */
    public ArrayList f60489o;

    /* renamed from: p */
    public boolean f60490p;

    /* renamed from: q */
    public ArrayList f60491q;

    /* renamed from: b */
    public final void m35812b(C13740wd0 c13740wd0) {
        this.f60475a.add(c13740wd0);
        c13740wd0.f59829d = this.f60476b;
        c13740wd0.f59830e = this.f60477c;
        c13740wd0.f59831f = this.f60478d;
        c13740wd0.f59832g = this.f60479e;
    }

    /* renamed from: c */
    public abstract void mo9803c(int i, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, String str, int i2);

    /* renamed from: d */
    public final void m35813d(boolean z, Runnable runnable) {
        if (!z) {
            if (this.f60481g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            this.f60482h = false;
        }
        if (this.f60491q == null) {
            this.f60491q = new ArrayList();
        }
        this.f60491q.add(runnable);
    }

    /* renamed from: e */
    public final void m35814e(int i, int i2) {
        this.f60476b = i;
        this.f60477c = i2;
        this.f60478d = 0;
        this.f60479e = 0;
    }
}
