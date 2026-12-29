package p000;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: Pf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1044Pf extends AbstractC13100sh0 {

    /* renamed from: k */
    public final /* synthetic */ int f11735k;

    /* renamed from: l */
    public final /* synthetic */ int f11736l;

    /* renamed from: m */
    public final /* synthetic */ WeakReference f11737m;

    /* renamed from: n */
    public final /* synthetic */ C1370Uf f11738n;

    public C1044Pf(C1370Uf c1370Uf, int i, int i2, WeakReference weakReference) {
        this.f11738n = c1370Uf;
        this.f11735k = i;
        this.f11736l = i2;
        this.f11737m = weakReference;
    }

    @Override // p000.AbstractC13100sh0
    /* renamed from: P */
    public final void mo5668P(int i) {
    }

    @Override // p000.AbstractC13100sh0
    /* renamed from: Q */
    public final void mo5669Q(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.f11735k) != -1) {
            typeface = AbstractC1307Tf.m7056a(typeface, i, (this.f11736l & 2) != 0);
        }
        C1370Uf c1370Uf = this.f11738n;
        if (c1370Uf.f15630m) {
            c1370Uf.f15629l = typeface;
            TextView textView = (TextView) this.f11737m.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC1112Qf(textView, typeface, c1370Uf.f15627j, 0));
                } else {
                    textView.setTypeface(typeface, c1370Uf.f15627j);
                }
            }
        }
    }
}
