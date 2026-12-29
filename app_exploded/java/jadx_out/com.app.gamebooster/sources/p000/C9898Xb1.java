package p000;

import java.util.Iterator;

/* renamed from: Xb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9898Xb1 extends AbstractC0017AF {

    /* renamed from: f */
    public C9844Wb1 f17784f;

    /* renamed from: g */
    public Iterator f17785g;

    /* renamed from: h */
    public /* synthetic */ Object f17786h;

    /* renamed from: i */
    public final /* synthetic */ C9844Wb1 f17787i;

    /* renamed from: j */
    public int f17788j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9898Xb1(C9844Wb1 c9844Wb1, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f17787i = c9844Wb1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f17786h = obj;
        this.f17788j |= Integer.MIN_VALUE;
        return this.f17787i.m7971a(this);
    }
}
