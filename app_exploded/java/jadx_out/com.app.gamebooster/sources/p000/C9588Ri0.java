package p000;

import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* renamed from: Ri0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9588Ri0 extends AbstractC12607pf2 {

    /* renamed from: c */
    public static final C8821Dc1 f13298c = new C8821Dc1(new C9588Ri0(EnumC10965fc2.f45077b, 3), 0);

    /* renamed from: a */
    public final /* synthetic */ int f13299a;

    /* renamed from: b */
    public final Object f13300b;

    public /* synthetic */ C9588Ri0(Object obj, int i) {
        this.f13299a = i;
        this.f13300b = obj;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        switch (this.f13299a) {
            case 0:
                return new AtomicLong(((Number) ((AbstractC12607pf2) this.f13300b).read(c12541pC0)).longValue());
            case 1:
                ArrayList arrayList = new ArrayList();
                c12541pC0.beginArray();
                while (c12541pC0.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) ((AbstractC12607pf2) this.f13300b).read(c12541pC0)).longValue()));
                }
                c12541pC0.endArray();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            case 2:
                if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
                    return ((AbstractC12607pf2) this.f13300b).read(c12541pC0);
                }
                c12541pC0.nextNull();
                return null;
            default:
                EnumC13193tC0 peek = c12541pC0.peek();
                int ordinal = peek.ordinal();
                if (ordinal == 5 || ordinal == 6) {
                    return ((EnumC10965fc2) this.f13300b).mo10675a(c12541pC0);
                }
                if (ordinal == 8) {
                    c12541pC0.nextNull();
                    return null;
                }
                throw new JsonSyntaxException("Expecting number, got: " + peek + "; at path " + c12541pC0.getPath());
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        switch (this.f13299a) {
            case 0:
                ((AbstractC12607pf2) this.f13300b).write(hc0, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                hc0.beginArray();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    ((AbstractC12607pf2) this.f13300b).write(hc0, Long.valueOf(atomicLongArray.get(i)));
                }
                hc0.endArray();
                break;
            case 2:
                if (obj == null) {
                    hc0.mo1836i();
                    break;
                } else {
                    ((AbstractC12607pf2) this.f13300b).write(hc0, obj);
                    break;
                }
            default:
                hc0.mo1832M((Number) obj);
                break;
        }
    }
}
