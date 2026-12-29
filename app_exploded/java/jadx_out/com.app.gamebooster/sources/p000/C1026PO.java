package p000;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.AbstractC1899k;
import androidx.recyclerview.widget.AbstractC1905q;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: PO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1026PO extends AbstractC1899k {

    /* renamed from: s */
    public static TimeInterpolator f11536s;

    /* renamed from: g */
    public boolean f11537g;

    /* renamed from: h */
    public ArrayList f11538h;

    /* renamed from: i */
    public ArrayList f11539i;

    /* renamed from: j */
    public ArrayList f11540j;

    /* renamed from: k */
    public ArrayList f11541k;

    /* renamed from: l */
    public ArrayList f11542l;

    /* renamed from: m */
    public ArrayList f11543m;

    /* renamed from: n */
    public ArrayList f11544n;

    /* renamed from: o */
    public ArrayList f11545o;

    /* renamed from: p */
    public ArrayList f11546p;

    /* renamed from: q */
    public ArrayList f11547q;

    /* renamed from: r */
    public ArrayList f11548r;

    /* renamed from: h */
    public static void m5607h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC1905q) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1899k
    /* renamed from: a */
    public final boolean mo5608a(AbstractC1905q abstractC1905q, AbstractC1905q abstractC1905q2, C13851xE1 c13851xE1, C13851xE1 c13851xE12) {
        int i;
        int i2;
        int i3 = c13851xE1.f60237a;
        int i4 = c13851xE1.f60238b;
        if (abstractC1905q2.shouldIgnore()) {
            int i5 = c13851xE1.f60237a;
            i2 = c13851xE1.f60238b;
            i = i5;
        } else {
            i = c13851xE12.f60237a;
            i2 = c13851xE12.f60238b;
        }
        if (abstractC1905q == abstractC1905q2) {
            return m5612g(abstractC1905q, i3, i4, i, i2);
        }
        float translationX = abstractC1905q.itemView.getTranslationX();
        float translationY = abstractC1905q.itemView.getTranslationY();
        float alpha = abstractC1905q.itemView.getAlpha();
        m5616l(abstractC1905q);
        abstractC1905q.itemView.setTranslationX(translationX);
        abstractC1905q.itemView.setTranslationY(translationY);
        abstractC1905q.itemView.setAlpha(alpha);
        m5616l(abstractC1905q2);
        abstractC1905q2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        abstractC1905q2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        abstractC1905q2.itemView.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ArrayList arrayList = this.f11541k;
        C0895NO c0895no = new C0895NO();
        c0895no.f10103a = abstractC1905q;
        c0895no.f10104b = abstractC1905q2;
        c0895no.f10105c = i3;
        c0895no.f10106d = i4;
        c0895no.f10107e = i;
        c0895no.f10108f = i2;
        arrayList.add(c0895no);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1899k
    /* renamed from: d */
    public final void mo5609d(AbstractC1905q abstractC1905q) {
        ArrayList arrayList = this.f11542l;
        ArrayList arrayList2 = this.f11543m;
        ArrayList arrayList3 = this.f11544n;
        View view = abstractC1905q.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.f11540j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0960OO) arrayList4.get(size)).f10866a == abstractC1905q) {
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                m10399c(abstractC1905q);
                arrayList4.remove(size);
            }
        }
        m5614j(this.f11541k, abstractC1905q);
        if (this.f11538h.remove(abstractC1905q)) {
            view.setAlpha(1.0f);
            m10399c(abstractC1905q);
        }
        if (this.f11539i.remove(abstractC1905q)) {
            view.setAlpha(1.0f);
            m10399c(abstractC1905q);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            m5614j(arrayList5, abstractC1905q);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C0960OO) arrayList6.get(size4)).f10866a == abstractC1905q) {
                    view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    m10399c(abstractC1905q);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(abstractC1905q)) {
                view.setAlpha(1.0f);
                m10399c(abstractC1905q);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f11547q.remove(abstractC1905q);
        this.f11545o.remove(abstractC1905q);
        this.f11548r.remove(abstractC1905q);
        this.f11546p.remove(abstractC1905q);
        m5613i();
    }

    @Override // androidx.recyclerview.widget.AbstractC1899k
    /* renamed from: e */
    public final void mo5610e() {
        ArrayList arrayList = this.f11544n;
        ArrayList arrayList2 = this.f11542l;
        ArrayList arrayList3 = this.f11543m;
        ArrayList arrayList4 = this.f11541k;
        ArrayList arrayList5 = this.f11539i;
        ArrayList arrayList6 = this.f11538h;
        ArrayList arrayList7 = this.f11540j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0960OO c0960oo = (C0960OO) arrayList7.get(size);
            View view = c0960oo.f10866a.itemView;
            view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            m10399c(c0960oo.f10866a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            m10399c((AbstractC1905q) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList5.get(size3);
            abstractC1905q.itemView.setAlpha(1.0f);
            m10399c(abstractC1905q);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0895NO c0895no = (C0895NO) arrayList4.get(size4);
            AbstractC1905q abstractC1905q2 = c0895no.f10103a;
            if (abstractC1905q2 != null) {
                m5615k(c0895no, abstractC1905q2);
            }
            AbstractC1905q abstractC1905q3 = c0895no.f10104b;
            if (abstractC1905q3 != null) {
                m5615k(c0895no, abstractC1905q3);
            }
        }
        arrayList4.clear();
        if (mo5611f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    C0960OO c0960oo2 = (C0960OO) arrayList8.get(size6);
                    View view2 = c0960oo2.f10866a.itemView;
                    view2.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    view2.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    m10399c(c0960oo2.f10866a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    AbstractC1905q abstractC1905q4 = (AbstractC1905q) arrayList9.get(size8);
                    abstractC1905q4.itemView.setAlpha(1.0f);
                    m10399c(abstractC1905q4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0895NO c0895no2 = (C0895NO) arrayList10.get(size10);
                    AbstractC1905q abstractC1905q5 = c0895no2.f10103a;
                    if (abstractC1905q5 != null) {
                        m5615k(c0895no2, abstractC1905q5);
                    }
                    AbstractC1905q abstractC1905q6 = c0895no2.f10104b;
                    if (abstractC1905q6 != null) {
                        m5615k(c0895no2, abstractC1905q6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            m5607h(this.f11547q);
            m5607h(this.f11546p);
            m5607h(this.f11545o);
            m5607h(this.f11548r);
            ArrayList arrayList11 = this.f21439b;
            if (arrayList11.size() > 0) {
                throw AbstractC13186t92.m34590h(0, arrayList11);
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1899k
    /* renamed from: f */
    public final boolean mo5611f() {
        return (this.f11539i.isEmpty() && this.f11541k.isEmpty() && this.f11540j.isEmpty() && this.f11538h.isEmpty() && this.f11546p.isEmpty() && this.f11547q.isEmpty() && this.f11545o.isEmpty() && this.f11548r.isEmpty() && this.f11543m.isEmpty() && this.f11542l.isEmpty() && this.f11544n.isEmpty()) ? false : true;
    }

    /* renamed from: g */
    public final boolean m5612g(AbstractC1905q abstractC1905q, int i, int i2, int i3, int i4) {
        View view = abstractC1905q.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC1905q.itemView.getTranslationY());
        m5616l(abstractC1905q);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m10399c(abstractC1905q);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.f11540j;
        C0960OO c0960oo = new C0960OO();
        c0960oo.f10866a = abstractC1905q;
        c0960oo.f10867b = translationX;
        c0960oo.f10868c = translationY;
        c0960oo.f10869d = i3;
        c0960oo.f10870e = i4;
        arrayList.add(c0960oo);
        return true;
    }

    /* renamed from: i */
    public final void m5613i() {
        if (mo5611f()) {
            return;
        }
        ArrayList arrayList = this.f21439b;
        if (arrayList.size() > 0) {
            throw AbstractC13186t92.m34590h(0, arrayList);
        }
        arrayList.clear();
    }

    /* renamed from: j */
    public final void m5614j(ArrayList arrayList, AbstractC1905q abstractC1905q) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0895NO c0895no = (C0895NO) arrayList.get(size);
            if (m5615k(c0895no, abstractC1905q) && c0895no.f10103a == null && c0895no.f10104b == null) {
                arrayList.remove(c0895no);
            }
        }
    }

    /* renamed from: k */
    public final boolean m5615k(C0895NO c0895no, AbstractC1905q abstractC1905q) {
        if (c0895no.f10104b == abstractC1905q) {
            c0895no.f10104b = null;
        } else {
            if (c0895no.f10103a != abstractC1905q) {
                return false;
            }
            c0895no.f10103a = null;
        }
        abstractC1905q.itemView.setAlpha(1.0f);
        abstractC1905q.itemView.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        abstractC1905q.itemView.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m10399c(abstractC1905q);
        return true;
    }

    /* renamed from: l */
    public final void m5616l(AbstractC1905q abstractC1905q) {
        if (f11536s == null) {
            f11536s = new ValueAnimator().getInterpolator();
        }
        abstractC1905q.itemView.animate().setInterpolator(f11536s);
        mo5609d(abstractC1905q);
    }
}
