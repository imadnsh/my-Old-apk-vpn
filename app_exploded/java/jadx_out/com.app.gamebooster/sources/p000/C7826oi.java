package p000;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: oi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7826oi implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final /* synthetic */ int f54212a;

    /* renamed from: b */
    public final Object f54213b;

    public /* synthetic */ C7826oi(Object obj, int i) {
        this.f54212a = i;
        this.f54213b = obj;
    }

    /* renamed from: c */
    public void m33063c(Object obj, String str) {
        ((ArrayList) this.f54213b).add(new Dl2(str, obj));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [hI1, kotlin.jvm.functions.Function2] */
    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        switch (this.f54212a) {
            case 0:
                return AbstractC12586pY0.m33297y((Object[]) this.f54213b);
            case 1:
                return ((Iterable) this.f54213b).iterator();
            case 2:
                return new IO0(this);
            case 3:
                return AbstractC10379bz0.m10831N((AbstractC11248hI1) this.f54213b);
            case 4:
                return (Iterator) this.f54213b;
            case 5:
                return new C13712wQ1(this.f54213b, 0);
            case 6:
                return new HO0((CharSequence) this.f54213b);
            case 7:
                return ((ArrayList) this.f54213b).iterator();
            default:
                return new C6732i1((ViewGroup) this.f54213b, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7826oi(Function2 function2) {
        this.f54212a = 3;
        this.f54213b = (AbstractC11248hI1) function2;
    }

    public C7826oi() {
        this.f54212a = 7;
        this.f54213b = new ArrayList();
    }
}
