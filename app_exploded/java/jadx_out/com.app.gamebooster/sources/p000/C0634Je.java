package p000;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Iterator;

/* renamed from: Je */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0634Je implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f7283a;

    /* renamed from: b */
    public final /* synthetic */ Object f7284b;

    /* renamed from: c */
    public final /* synthetic */ Object f7285c;

    public /* synthetic */ C0634Je(int i, Object obj, Object obj2) {
        this.f7283a = i;
        this.f7284b = obj;
        this.f7285c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f7283a) {
            case 0:
                C0977Oe c0977Oe = (C0977Oe) this.f7284b;
                RW0 rw0 = (RW0) this.f7285c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rw0.m6416p(floatValue);
                Drawable drawable = c0977Oe.f11034w;
                if (drawable instanceof RW0) {
                    ((RW0) drawable).m6416p(floatValue);
                }
                Iterator it = c0977Oe.f11028q.iterator();
                if (it.hasNext()) {
                    throw GD0.m2522d(it);
                }
                Iterator it2 = c0977Oe.f11029r.iterator();
                if (it2.hasNext()) {
                    throw GD0.m2522d(it2);
                }
                return;
            default:
                ((View) ((C11342ht2) ((C14213zX1) this.f7284b).f61867a).f46679z.getParent()).invalidate();
                return;
        }
    }
}
