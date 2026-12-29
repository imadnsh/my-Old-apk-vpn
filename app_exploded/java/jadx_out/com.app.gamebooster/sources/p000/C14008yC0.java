package p000;

import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: yC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14008yC0 extends C12212nC0 {

    /* renamed from: i */
    public String f60966i;

    /* renamed from: j */
    public boolean f60967j;

    @Override // p000.C12212nC0
    /* renamed from: K */
    public final OB0 mo32644K() {
        return new C10908fC0((LinkedHashMap) this.f53018h);
    }

    @Override // p000.C12212nC0
    /* renamed from: N */
    public final void mo32647N(OB0 ob0, String str) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(ob0, "element");
        if (!this.f60967j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f53018h;
            String str2 = this.f60966i;
            if (str2 == null) {
                AbstractC10379bz0.m10851d0("tag");
                throw null;
            }
            linkedHashMap.put(str2, ob0);
            this.f60967j = true;
            return;
        }
        if (ob0 instanceof AbstractC11723kC0) {
            this.f60966i = ((AbstractC11723kC0) ob0).mo8471a();
            this.f60967j = false;
        } else {
            if (ob0 instanceof C10908fC0) {
                throw C10987fk0.m29559d(C11397iC0.f46983b);
            }
            if (!(ob0 instanceof C14005yB0)) {
                throw new NoWhenBranchMatchedException();
            }
            throw C10987fk0.m29559d(BB0.f900b);
        }
    }
}
