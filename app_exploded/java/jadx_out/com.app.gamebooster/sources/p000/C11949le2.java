package p000;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.p027io.IOUtils;

/* renamed from: le2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C11949le2 extends AbstractC10481ce2 {

    /* renamed from: I */
    public int f51692I;

    /* renamed from: L */
    public AbstractC10481ce2[] f51695L;

    /* renamed from: G */
    public ArrayList f51690G = new ArrayList();

    /* renamed from: H */
    public boolean f51691H = true;

    /* renamed from: J */
    public boolean f51693J = false;

    /* renamed from: K */
    public int f51694K = 0;

    @Override // p000.AbstractC10481ce2
    /* renamed from: A */
    public final void mo11089A() {
        this.f22692z = 0L;
        int i = 0;
        C11786ke2 c11786ke2 = new C11786ke2(this, i);
        while (i < this.f51690G.size()) {
            AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) this.f51690G.get(i);
            abstractC10481ce2.m11103a(c11786ke2);
            abstractC10481ce2.mo11089A();
            long j = abstractC10481ce2.f22692z;
            if (this.f51691H) {
                this.f22692z = Math.max(this.f22692z, j);
            } else {
                long j2 = this.f22692z;
                abstractC10481ce2.f22666B = j2;
                this.f22692z = j2 + j;
            }
            i++;
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: B */
    public final AbstractC10481ce2 mo11090B(InterfaceC10155ae2 interfaceC10155ae2) {
        super.mo11090B(interfaceC10155ae2);
        return this;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: C */
    public final void mo11091C(View view) {
        for (int i = 0; i < this.f51690G.size(); i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11091C(view);
        }
        this.f22672f.remove(view);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: D */
    public final void mo11092D(View view) {
        super.mo11092D(view);
        AbstractC10481ce2[] abstractC10481ce2Arr = this.f51695L;
        this.f51695L = null;
        if (abstractC10481ce2Arr == null) {
            abstractC10481ce2Arr = new AbstractC10481ce2[this.f51690G.size()];
        }
        AbstractC10481ce2[] abstractC10481ce2Arr2 = (AbstractC10481ce2[]) this.f51690G.toArray(abstractC10481ce2Arr);
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            abstractC10481ce2Arr2[i].mo11092D(view);
        }
        Arrays.fill(abstractC10481ce2Arr2, (Object) null);
        this.f51695L = abstractC10481ce2Arr2;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: E */
    public final void mo11093E() {
        if (this.f51690G.isEmpty()) {
            m11101M();
            m11111m();
            return;
        }
        C11786ke2 c11786ke2 = new C11786ke2();
        c11786ke2.f51049b = this;
        Iterator it = this.f51690G.iterator();
        while (it.hasNext()) {
            ((AbstractC10481ce2) it.next()).m11103a(c11786ke2);
        }
        this.f51692I = this.f51690G.size();
        if (this.f51691H) {
            Iterator it2 = this.f51690G.iterator();
            while (it2.hasNext()) {
                ((AbstractC10481ce2) it2.next()).mo11093E();
            }
            return;
        }
        for (int i = 1; i < this.f51690G.size(); i++) {
            ((AbstractC10481ce2) this.f51690G.get(i - 1)).m11103a(new C11786ke2((AbstractC10481ce2) this.f51690G.get(i), 2));
        }
        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) this.f51690G.get(0);
        if (abstractC10481ce2 != null) {
            abstractC10481ce2.mo11093E();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // p000.AbstractC10481ce2
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo11094F(long r20, long r22) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11949le2.mo11094F(long, long):void");
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: H */
    public final void mo11096H(AbstractC10216az0 abstractC10216az0) {
        this.f22690x = abstractC10216az0;
        this.f51694K |= 8;
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11096H(abstractC10216az0);
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: J */
    public final void mo11098J(C13916xh1 c13916xh1) {
        super.mo11098J(c13916xh1);
        this.f51694K |= 4;
        if (this.f51690G != null) {
            for (int i = 0; i < this.f51690G.size(); i++) {
                ((AbstractC10481ce2) this.f51690G.get(i)).mo11098J(c13916xh1);
            }
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: K */
    public final void mo11099K(C13996y80 c13996y80) {
        this.f22689w = c13996y80;
        this.f51694K |= 2;
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11099K(c13996y80);
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: L */
    public final void mo11100L(long j) {
        this.f22668b = j;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: N */
    public final String mo11102N(String str) {
        String mo11102N = super.mo11102N(str);
        for (int i = 0; i < this.f51690G.size(); i++) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(mo11102N, IOUtils.LINE_SEPARATOR_UNIX);
            m4816w.append(((AbstractC10481ce2) this.f51690G.get(i)).mo11102N(str + "  "));
            mo11102N = m4816w.toString();
        }
        return mo11102N;
    }

    /* renamed from: O */
    public final void m32245O(AbstractC10481ce2 abstractC10481ce2) {
        this.f51690G.add(abstractC10481ce2);
        abstractC10481ce2.f22676j = this;
        long j = this.f22669c;
        if (j >= 0) {
            abstractC10481ce2.mo11095G(j);
        }
        if ((this.f51694K & 1) != 0) {
            abstractC10481ce2.mo11097I(this.f22670d);
        }
        if ((this.f51694K & 2) != 0) {
            abstractC10481ce2.mo11099K(this.f22689w);
        }
        if ((this.f51694K & 4) != 0) {
            abstractC10481ce2.mo11098J(this.f22691y);
        }
        if ((this.f51694K & 8) != 0) {
            abstractC10481ce2.mo11096H(this.f22690x);
        }
    }

    /* renamed from: P */
    public final AbstractC10481ce2 m32246P(int i) {
        if (i < 0 || i >= this.f51690G.size()) {
            return null;
        }
        return (AbstractC10481ce2) this.f51690G.get(i);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void mo11095G(long j) {
        ArrayList arrayList;
        this.f22669c = j;
        if (j < 0 || (arrayList = this.f51690G) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11095G(j);
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void mo11097I(TimeInterpolator timeInterpolator) {
        this.f51694K |= 1;
        ArrayList arrayList = this.f51690G;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC10481ce2) this.f51690G.get(i)).mo11097I(timeInterpolator);
            }
        }
        this.f22670d = timeInterpolator;
    }

    /* renamed from: S */
    public final void m32249S(int i) {
        if (i == 0) {
            this.f51691H = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(AbstractC9327Mm1.m4805l(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f51691H = false;
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: b */
    public final void mo11104b(View view) {
        for (int i = 0; i < this.f51690G.size(); i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11104b(view);
        }
        this.f22672f.add(view);
    }

    @Override // p000.AbstractC10481ce2
    public final void cancel() {
        super.cancel();
        AbstractC10481ce2[] abstractC10481ce2Arr = this.f51695L;
        this.f51695L = null;
        if (abstractC10481ce2Arr == null) {
            abstractC10481ce2Arr = new AbstractC10481ce2[this.f51690G.size()];
        }
        AbstractC10481ce2[] abstractC10481ce2Arr2 = (AbstractC10481ce2[]) this.f51690G.toArray(abstractC10481ce2Arr);
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            abstractC10481ce2Arr2[i].cancel();
        }
        Arrays.fill(abstractC10481ce2Arr2, (Object) null);
        this.f51695L = abstractC10481ce2Arr2;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: d */
    public final void mo4551d(C12275ne2 c12275ne2) {
        if (m11117w(c12275ne2.f53355b)) {
            Iterator it = this.f51690G.iterator();
            while (it.hasNext()) {
                AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) it.next();
                if (abstractC10481ce2.m11117w(c12275ne2.f53355b)) {
                    abstractC10481ce2.mo4551d(c12275ne2);
                    c12275ne2.f53356c.add(abstractC10481ce2);
                }
            }
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: f */
    public final void mo11106f(C12275ne2 c12275ne2) {
        super.mo11106f(c12275ne2);
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11106f(c12275ne2);
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: g */
    public final void mo3427g(C12275ne2 c12275ne2) {
        if (m11117w(c12275ne2.f53355b)) {
            Iterator it = this.f51690G.iterator();
            while (it.hasNext()) {
                AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) it.next();
                if (abstractC10481ce2.m11117w(c12275ne2.f53355b)) {
                    abstractC10481ce2.mo3427g(c12275ne2);
                    c12275ne2.f53356c.add(abstractC10481ce2);
                }
            }
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: j */
    public final AbstractC10481ce2 clone() {
        C11949le2 c11949le2 = (C11949le2) super.clone();
        c11949le2.f51690G = new ArrayList();
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            AbstractC10481ce2 clone = ((AbstractC10481ce2) this.f51690G.get(i)).clone();
            c11949le2.f51690G.add(clone);
            clone.f22676j = c11949le2;
        }
        return c11949le2;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: l */
    public final void mo11110l(ViewGroup viewGroup, RQ1 rq1, RQ1 rq12, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f22668b;
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) this.f51690G.get(i);
            if (j > 0 && (this.f51691H || i == 0)) {
                long j2 = abstractC10481ce2.f22668b;
                if (j2 > 0) {
                    abstractC10481ce2.mo11100L(j2 + j);
                } else {
                    abstractC10481ce2.mo11100L(j);
                }
            }
            abstractC10481ce2.mo11110l(viewGroup, rq1, rq12, arrayList, arrayList2);
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: n */
    public final void mo11112n() {
        for (int i = 0; i < this.f51690G.size(); i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11112n();
        }
        super.mo11112n();
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: t */
    public final boolean mo11116t() {
        for (int i = 0; i < this.f51690G.size(); i++) {
            if (((AbstractC10481ce2) this.f51690G.get(i)).mo11116t()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: u */
    public final boolean mo3428u() {
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            if (!((AbstractC10481ce2) this.f51690G.get(i)).mo3428u()) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: z */
    public final void mo11119z(View view) {
        super.mo11119z(view);
        int size = this.f51690G.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC10481ce2) this.f51690G.get(i)).mo11119z(view);
        }
    }
}
