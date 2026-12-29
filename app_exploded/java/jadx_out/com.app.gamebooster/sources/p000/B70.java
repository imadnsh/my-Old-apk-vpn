package p000;

import com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B70 implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final /* synthetic */ int f867a;

    /* renamed from: b */
    public final Object f868b;

    /* renamed from: c */
    public final Object f869c;

    public /* synthetic */ B70(int i, Object obj, Object obj2) {
        this.f867a = i;
        this.f868b = obj;
        this.f869c = obj2;
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        switch (this.f867a) {
            case 0:
                return new C14155z70(this);
            case 1:
                return new C9852Wf0(this);
            default:
                C7826oi c7826oi = (C7826oi) this.f868b;
                ArrayList arrayList = new ArrayList();
                Iterator it = c7826oi.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                AbstractC8471xz.m35964w0(arrayList, (CleanupDirectory$invoke$$inlined$sortedBy$1) this.f869c);
                return arrayList.iterator();
        }
    }

    public B70(InterfaceC13254te0 interfaceC13254te0, Function1 function1) {
        this.f867a = 1;
        AbstractC10379bz0.m10865q(function1, "getNextValue");
        this.f868b = interfaceC13254te0;
        this.f869c = function1;
    }
}
