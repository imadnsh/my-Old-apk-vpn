package p000;

import java.util.Locale;
import kotlin.jvm.functions.Function2;

/* renamed from: eh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10816eh1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f44304f;

    /* renamed from: g */
    public final /* synthetic */ String f44305g;

    /* renamed from: h */
    public final /* synthetic */ C12448oh1 f44306h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10816eh1(String str, String str2, C12448oh1 c12448oh1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44304f = str;
        this.f44305g = str2;
        this.f44306h = c12448oh1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10816eh1(this.f44304f, this.f44305g, this.f44306h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10816eh1 c10816eh1 = (C10816eh1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10816eh1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        StringBuilder sb = new StringBuilder("NOT EXISTS(SELECT NULL FROM ");
        sb.append(this.f44304f);
        sb.append(" n WHERE n.");
        sb.append(this.f44305g);
        sb.append(" = channel_influence_id AND channel_type = \"");
        String enumC11672jv0 = EnumC11672jv0.NOTIFICATION.toString();
        Locale locale = Locale.ROOT;
        ((C0760LK) this.f44306h.f54210a).m4331a().m1925c("cached_unique_outcome", null, AbstractC0804Lz.m4595l(AbstractC8432xM.m35723i(locale, "ROOT", enumC11672jv0, locale, "toLowerCase(...)"), "\")", sb));
        return Ti2.f14964a;
    }
}
