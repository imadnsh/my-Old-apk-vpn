package p000;

import java.util.ArrayList;
import kotlin.enums.EnumEntries;

/* renamed from: p60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12523p60 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C13338u60 f54591i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12523p60(C13338u60 c13338u60) {
        super(0);
        this.f54591i = c13338u60;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        ?? r0 = this.f54591i.f58199b;
        EnumEntries<Z50> m8812b = Z50.m8812b();
        ArrayList arrayList = new ArrayList();
        for (Z50 z50 : m8812b) {
            String m8814c = AbstractC10379bz0.m10859k(r0.get(z50), Boolean.TRUE) ? z50.m8814c() : null;
            if (m8814c != null) {
                arrayList.add(m8814c);
            }
        }
        return arrayList;
    }
}
