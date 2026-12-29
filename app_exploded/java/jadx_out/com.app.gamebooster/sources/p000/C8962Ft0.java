package p000;

import java.util.Iterator;

/* renamed from: Ft0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8962Ft0 extends AbstractC0017AF {

    /* renamed from: f */
    public C9502Pt0 f4601f;

    /* renamed from: g */
    public Iterator f4602g;

    /* renamed from: h */
    public /* synthetic */ Object f4603h;

    /* renamed from: i */
    public final /* synthetic */ C9502Pt0 f4604i;

    /* renamed from: j */
    public int f4605j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8962Ft0(C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f4604i = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f4603h = obj;
        this.f4605j |= Integer.MIN_VALUE;
        return this.f4604i.m5733D(this);
    }
}
