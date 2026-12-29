package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000.AbstractC13935xn2;
import p000.C0693KO;
import p000.C0895NO;
import p000.C0960OO;
import p000.C1026PO;
import p000.RunnableC0618JO;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1896h implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21435a;

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f21436b;

    public /* synthetic */ RunnableC1896h(RecyclerView recyclerView, int i) {
        this.f21435a = i;
        this.f21436b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f21435a;
        RecyclerView recyclerView = this.f21436b;
        switch (i) {
            case 0:
                if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.mIsAttached) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.mLayoutSuppressed) {
                        recyclerView.consumePendingUpdateOperations();
                        break;
                    } else {
                        recyclerView.mLayoutWasDefered = true;
                        break;
                    }
                }
                break;
            default:
                AbstractC1899k abstractC1899k = recyclerView.mItemAnimator;
                if (abstractC1899k != null) {
                    C1026PO c1026po = (C1026PO) abstractC1899k;
                    long j = c1026po.f21441d;
                    ArrayList arrayList = c1026po.f11538h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c1026po.f11540j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c1026po.f11541k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c1026po.f11539i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            AbstractC1905q abstractC1905q = (AbstractC1905q) it.next();
                            View view = abstractC1905q.itemView;
                            ViewPropertyAnimator animate = view.animate();
                            c1026po.f11547q.add(abstractC1905q);
                            animate.setDuration(j).alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(new C0693KO(c1026po, abstractC1905q, animate, view)).start();
                            arrayList = arrayList;
                            isEmpty = isEmpty;
                        }
                        boolean z2 = isEmpty;
                        arrayList.clear();
                        if (!isEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            c1026po.f11543m.add(arrayList5);
                            arrayList2.clear();
                            RunnableC0618JO runnableC0618JO = new RunnableC0618JO(c1026po, arrayList5, 0);
                            if (z2) {
                                runnableC0618JO.run();
                            } else {
                                View view2 = ((C0960OO) arrayList5.get(0)).f10866a.itemView;
                                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                                view2.postOnAnimationDelayed(runnableC0618JO, j);
                            }
                        }
                        if (!isEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            c1026po.f11544n.add(arrayList6);
                            arrayList3.clear();
                            RunnableC0618JO runnableC0618JO2 = new RunnableC0618JO(c1026po, arrayList6, 1);
                            if (z2) {
                                runnableC0618JO2.run();
                            } else {
                                View view3 = ((C0895NO) arrayList6.get(0)).f10103a.itemView;
                                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                                view3.postOnAnimationDelayed(runnableC0618JO2, j);
                            }
                        }
                        if (!isEmpty4) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            c1026po.f11542l.add(arrayList7);
                            arrayList4.clear();
                            RunnableC0618JO runnableC0618JO3 = new RunnableC0618JO(c1026po, arrayList7, 2);
                            if (!z2 || !isEmpty2 || !isEmpty3) {
                                if (z2) {
                                    j = 0;
                                }
                                long max = Math.max(!isEmpty2 ? c1026po.f21442e : 0L, isEmpty3 ? 0L : c1026po.f21443f) + j;
                                z = false;
                                View view4 = ((AbstractC1905q) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                                view4.postOnAnimationDelayed(runnableC0618JO3, max);
                                recyclerView.mPostedAnimatorRunner = z;
                                break;
                            } else {
                                runnableC0618JO3.run();
                            }
                        }
                    }
                }
                z = false;
                recyclerView.mPostedAnimatorRunner = z;
        }
    }
}
