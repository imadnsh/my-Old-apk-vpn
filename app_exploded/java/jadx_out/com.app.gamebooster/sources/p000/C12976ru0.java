package p000;

import android.content.ContentValues;
import kotlin.jvm.functions.Function2;

/* renamed from: ru0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12976ru0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C11995lu0 f56521f;

    /* renamed from: g */
    public final /* synthetic */ ContentValues f56522g;

    /* renamed from: h */
    public final /* synthetic */ C9986Ys0 f56523h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12976ru0(C11995lu0 c11995lu0, ContentValues contentValues, C9986Ys0 c9986Ys0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f56521f = c11995lu0;
        this.f56522g = contentValues;
        this.f56523h = c9986Ys0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12976ru0(this.f56521f, this.f56522g, this.f56523h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12976ru0 c12976ru0 = (C12976ru0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c12976ru0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C11995lu0 c11995lu0 = this.f56521f;
        C8875Ec1 m4331a = ((C0760LK) c11995lu0.f51926a).m4331a();
        String[] strArr = {this.f56523h.f18865a};
        ContentValues contentValues = this.f56522g;
        if (m4331a.m1923C("in_app_message", contentValues, "message_id = ?", strArr) == 0) {
            ((C0760LK) c11995lu0.f51926a).m4331a().m1928h("in_app_message", contentValues);
        }
        return Ti2.f14964a;
    }
}
