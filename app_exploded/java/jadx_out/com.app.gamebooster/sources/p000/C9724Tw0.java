package p000;

import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.List;

/* renamed from: Tw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9724Tw0 extends AbstractC12320nt2 {

    /* renamed from: a */
    public final View f15087a;

    /* renamed from: b */
    public int f15088b;

    /* renamed from: c */
    public int f15089c;

    /* renamed from: d */
    public final int[] f15090d;

    public C9724Tw0(View view) {
        super(0);
        this.f15090d = new int[2];
        this.f15087a = view;
    }

    @Override // p000.AbstractC12320nt2
    public final void onEnd(C13464ut2 c13464ut2) {
        this.f15087a.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.AbstractC12320nt2
    public final void onPrepare(C13464ut2 c13464ut2) {
        View view = this.f15087a;
        int[] iArr = this.f15090d;
        view.getLocationOnScreen(iArr);
        this.f15088b = iArr[1];
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((C13464ut2) it.next()).f58704a.mo34464d() & 8) != 0) {
                this.f15087a.setTranslationY(AbstractC7547kd.m32017c(r0.f58704a.mo34463c(), this.f15089c, 0));
                break;
            }
        }
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        View view = this.f15087a;
        int[] iArr = this.f15090d;
        view.getLocationOnScreen(iArr);
        int i = this.f15088b - iArr[1];
        this.f15089c = i;
        view.setTranslationY(i);
        return c12157mt2;
    }
}
