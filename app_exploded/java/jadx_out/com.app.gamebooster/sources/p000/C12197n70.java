package p000;

import java.io.FileInputStream;

/* renamed from: n70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12197n70 extends AbstractC0017AF {

    /* renamed from: f */
    public Object f52947f;

    /* renamed from: g */
    public FileInputStream f52948g;

    /* renamed from: h */
    public /* synthetic */ Object f52949h;

    /* renamed from: i */
    public final /* synthetic */ C12360o70 f52950i;

    /* renamed from: j */
    public int f52951j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12197n70(C12360o70 c12360o70, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f52950i = c12360o70;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f52949h = obj;
        this.f52951j |= Integer.MIN_VALUE;
        return C12360o70.m32944a(this.f52950i, this);
    }
}
