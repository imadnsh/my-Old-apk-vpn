package p000;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.AbstractC1905q;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: JO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0618JO implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f7083a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f7084b;

    /* renamed from: c */
    public final /* synthetic */ C1026PO f7085c;

    public /* synthetic */ RunnableC0618JO(C1026PO c1026po, ArrayList arrayList, int i) {
        this.f7083a = i;
        this.f7085c = c1026po;
        this.f7084b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7083a) {
            case 0:
                ArrayList arrayList = this.f7084b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    C1026PO c1026po = this.f7085c;
                    if (!hasNext) {
                        arrayList.clear();
                        c1026po.f11543m.remove(arrayList);
                        break;
                    } else {
                        C0960OO c0960oo = (C0960OO) it.next();
                        AbstractC1905q abstractC1905q = c0960oo.f10866a;
                        int i = c0960oo.f10867b;
                        int i2 = c0960oo.f10868c;
                        int i3 = c0960oo.f10869d;
                        int i4 = c0960oo.f10870e;
                        c1026po.getClass();
                        View view = abstractC1905q.itemView;
                        int i5 = i3 - i;
                        int i6 = i4 - i2;
                        if (i5 != 0) {
                            view.animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        if (i6 != 0) {
                            view.animate().translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        c1026po.f11546p.add(abstractC1905q);
                        animate.setDuration(c1026po.f21442e).setListener(new C0764LO(c1026po, abstractC1905q, i5, view, i6, animate)).start();
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f7084b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    C1026PO c1026po2 = this.f7085c;
                    if (!hasNext2) {
                        arrayList2.clear();
                        c1026po2.f11544n.remove(arrayList2);
                        break;
                    } else {
                        C0895NO c0895no = (C0895NO) it2.next();
                        ArrayList arrayList3 = c1026po2.f11548r;
                        long j = c1026po2.f21443f;
                        AbstractC1905q abstractC1905q2 = c0895no.f10103a;
                        View view2 = abstractC1905q2 == null ? null : abstractC1905q2.itemView;
                        AbstractC1905q abstractC1905q3 = c0895no.f10104b;
                        View view3 = abstractC1905q3 != null ? abstractC1905q3.itemView : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList3.add(c0895no.f10103a);
                            duration.translationX(c0895no.f10107e - c0895no.f10105c);
                            duration.translationY(c0895no.f10108f - c0895no.f10106d);
                            duration.alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(new C0831MO(c1026po2, c0895no, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList3.add(c0895no.f10104b);
                            animate2.translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(j).alpha(1.0f).setListener(new C0831MO(c1026po2, c0895no, animate2, view3, 1)).start();
                        }
                    }
                }
            default:
                ArrayList arrayList4 = this.f7084b;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it3.hasNext();
                    C1026PO c1026po3 = this.f7085c;
                    if (!hasNext3) {
                        arrayList4.clear();
                        c1026po3.f11542l.remove(arrayList4);
                        break;
                    } else {
                        AbstractC1905q abstractC1905q4 = (AbstractC1905q) it3.next();
                        c1026po3.getClass();
                        View view4 = abstractC1905q4.itemView;
                        ViewPropertyAnimator animate3 = view4.animate();
                        c1026po3.f11545o.add(abstractC1905q4);
                        animate3.alpha(1.0f).setDuration(c1026po3.f21440c).setListener(new C0693KO(c1026po3, abstractC1905q4, view4, animate3)).start();
                    }
                }
        }
    }
}
