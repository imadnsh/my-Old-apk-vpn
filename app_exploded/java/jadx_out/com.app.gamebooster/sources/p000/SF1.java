package p000;

import com.google.gson.JsonSyntaxException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class SF1 extends AbstractC12607pf2 {

    /* renamed from: a */
    public final UF1 f13764a;

    public SF1(UF1 uf1) {
        this.f13764a = uf1;
    }

    /* renamed from: a */
    public abstract Object mo6672a();

    /* renamed from: b */
    public abstract Object mo6673b(Object obj);

    /* renamed from: c */
    public abstract void mo6674c(Object obj, C12541pC0 c12541pC0, RF1 rf1);

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        Object mo6672a = mo6672a();
        Map map = this.f13764a.f15304a;
        try {
            c12541pC0.beginObject();
            while (c12541pC0.hasNext()) {
                RF1 rf1 = (RF1) map.get(c12541pC0.nextName());
                if (rf1 == null) {
                    c12541pC0.skipValue();
                } else {
                    mo6674c(mo6672a, c12541pC0, rf1);
                }
            }
            c12541pC0.endObject();
            return mo6673b(mo6672a);
        } catch (IllegalAccessException e) {
            AbstractC6490eM abstractC6490eM = NF1.f10043a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (obj == null) {
            hc0.mo1836i();
            return;
        }
        hc0.beginObject();
        try {
            Iterator it = this.f13764a.f15305b.iterator();
            while (it.hasNext()) {
                ((RF1) it.next()).m6311a(hc0, obj);
            }
            hc0.endObject();
        } catch (IllegalAccessException e) {
            AbstractC6490eM abstractC6490eM = NF1.f10043a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }
}
