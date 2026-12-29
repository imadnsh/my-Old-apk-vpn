package p000;

import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: Ob1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9412Ob1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f10983f;

    /* renamed from: g */
    public final /* synthetic */ List f10984g;

    /* renamed from: h */
    public final /* synthetic */ List f10985h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9412Ob1(C12920rb1 c12920rb1, List<Integer> list, List<C9436On0> list2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10983f = c12920rb1;
        this.f10984g = list;
        this.f10985h = list2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9412Ob1(this.f10983f, this.f10984g, this.f10985h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9412Ob1 c9412Ob1 = (C9412Ob1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9412Ob1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C12920rb1 c12920rb1 = this.f10983f;
        StringBuilder m33316a = ((C12594pb1) c12920rb1.f56227b).m33316a();
        List list = this.f10984g;
        if (list != null) {
            m33316a.append(" AND android_notification_id NOT IN (");
            m33316a.append(TextUtils.join(",", list));
            m33316a.append(")");
        }
        C8875Ec1 m4331a = ((C0760LK) c12920rb1.f56228c).m4331a();
        C12920rb1.f56224f.getClass();
        String[] strArr = C12920rb1.f56225g;
        String sb = m33316a.toString();
        C9004Gn0.f5239a.getClass();
        R81.m6217O(m4331a, "notification", strArr, sb, null, "_id DESC", String.valueOf(C9004Gn0.f5240b), new C9358Nb1(this.f10985h), 56);
        return Ti2.f14964a;
    }
}
