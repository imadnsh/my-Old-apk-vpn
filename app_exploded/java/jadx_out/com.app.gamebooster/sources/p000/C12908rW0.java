package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* renamed from: rW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12908rW0 extends AbstractC7580l0 {

    /* renamed from: a */
    public final /* synthetic */ int f56186a;

    /* renamed from: b */
    public final Object f56187b;

    public /* synthetic */ C12908rW0(Object obj, int i) {
        this.f56186a = i;
        this.f56187b = obj;
    }

    /* renamed from: a */
    public C12418oW0 m33829a(int i) {
        Matcher matcher = ((C13071sW0) this.f56187b).f57039a;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(matcher.start(i), matcher.end(i));
        if (m29598w0.f62137a < 0) {
            return null;
        }
        String group = matcher.group(i);
        AbstractC10379bz0.m10864p(group, "group(...)");
        return new C12418oW0(group, m29598w0);
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f56186a) {
            case 0:
                if (obj == null ? true : obj instanceof C12418oW0) {
                    return super.contains((C12418oW0) obj);
                }
                return false;
            default:
                return ((C13282tn1) this.f56187b).containsValue(obj);
        }
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        switch (this.f56186a) {
            case 0:
                return ((C13071sW0) this.f56187b).f57039a.groupCount() + 1;
            default:
                C13282tn1 c13282tn1 = (C13282tn1) this.f56187b;
                c13282tn1.getClass();
                return c13282tn1.f58002b;
        }
    }

    @Override // p000.AbstractC7580l0, java.util.Collection
    public boolean isEmpty() {
        switch (this.f56186a) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f56186a) {
            case 0:
                return new Od2(AbstractC13386uQ1.m34898o0(AbstractC8207tz.m34787I0(new C8754Bx0(0, size() - 1, 1)), new C11599jV0(this, 1)));
            default:
                He2 he2 = ((C13282tn1) this.f56187b).f58001a;
                Ie2[] ie2Arr = new Ie2[8];
                for (int i = 0; i < 8; i++) {
                    ie2Arr[i] = new Je2(2);
                }
                return new C8681An1(he2, ie2Arr);
        }
    }
}
