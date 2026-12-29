package p000;

import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: rz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8072rz extends AbstractC12607pf2 {

    /* renamed from: a */
    public final /* synthetic */ int f56605a = 1;

    /* renamed from: b */
    public final Object f56606b;

    /* renamed from: c */
    public final Object f56607c;

    public C8072rz(C9696Ti0 c9696Ti0, Type type, AbstractC12607pf2 abstractC12607pf2, InterfaceC9469Pc1 interfaceC9469Pc1) {
        this.f56606b = new ZV0(c9696Ti0, abstractC12607pf2, type);
        this.f56607c = interfaceC9469Pc1;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        switch (this.f56605a) {
            case 0:
                if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
                    c12541pC0.nextNull();
                    return null;
                }
                Collection collection = (Collection) ((InterfaceC9469Pc1) this.f56607c).mo5470w();
                c12541pC0.beginArray();
                while (c12541pC0.hasNext()) {
                    collection.add(((AbstractC12607pf2) ((ZV0) this.f56606b).f19304c).read(c12541pC0));
                }
                c12541pC0.endArray();
                return collection;
            default:
                Class cls = (Class) this.f56606b;
                Object read = ((Nf2) this.f56607c).f10371c.read(c12541pC0);
                if (read == null || cls.isInstance(read)) {
                    return read;
                }
                throw new JsonSyntaxException("Expected a " + cls.getName() + " but was " + read.getClass().getName() + "; at path " + c12541pC0.getPreviousPath());
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        switch (this.f56605a) {
            case 0:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    hc0.beginArray();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((ZV0) this.f56606b).write(hc0, it.next());
                    }
                    hc0.endArray();
                    break;
                } else {
                    hc0.mo1836i();
                    break;
                }
            default:
                ((Nf2) this.f56607c).f10371c.write(hc0, obj);
                break;
        }
    }

    public C8072rz(Nf2 nf2, Class cls) {
        this.f56607c = nf2;
        this.f56606b = cls;
    }
}
