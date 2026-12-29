package p000;

import java.util.ArrayList;

/* renamed from: Xb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9897Xb0 implements InterfaceC0082BE {

    /* renamed from: a */
    public final /* synthetic */ int f17782a;

    /* renamed from: b */
    public final /* synthetic */ Object f17783b;

    public /* synthetic */ C9897Xb0(Object obj, int i) {
        this.f17782a = i;
        this.f17783b = obj;
    }

    @Override // p000.InterfaceC0082BE
    public final void accept(Object obj) {
        switch (this.f17782a) {
            case 0:
                C9951Yb0 c9951Yb0 = (C9951Yb0) obj;
                if (c9951Yb0 == null) {
                    c9951Yb0 = new C9951Yb0(-3);
                }
                ((C9568Qz0) this.f17783b).m6131A(c9951Yb0);
                return;
            default:
                C9951Yb0 c9951Yb02 = (C9951Yb0) obj;
                synchronized (AbstractC10005Zb0.f19420c) {
                    try {
                        C10456cU1 c10456cU1 = AbstractC10005Zb0.f19421d;
                        ArrayList arrayList = (ArrayList) c10456cU1.get((String) this.f17783b);
                        if (arrayList == null) {
                            return;
                        }
                        c10456cU1.remove((String) this.f17783b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((InterfaceC0082BE) arrayList.get(i)).accept(c9951Yb02);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
