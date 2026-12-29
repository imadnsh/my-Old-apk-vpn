package p000;

import android.view.textclassifier.TextClassifier;
import kotlin.jvm.functions.Function2;

/* renamed from: Ho1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9061Ho1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f5994f;

    /* renamed from: g */
    public /* synthetic */ Object f5995g;

    /* renamed from: h */
    public final /* synthetic */ C9385No1 f5996h;

    /* renamed from: i */
    public final /* synthetic */ CharSequence f5997i;

    /* renamed from: j */
    public final /* synthetic */ long f5998j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9061Ho1(long j, InterfaceC8489yF interfaceC8489yF, C9385No1 c9385No1, CharSequence charSequence) {
        super(2, interfaceC8489yF);
        this.f5996h = c9385No1;
        this.f5997i = charSequence;
        this.f5998j = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9061Ho1 c9061Ho1 = new C9061Ho1(this.f5998j, interfaceC8489yF, this.f5996h, this.f5997i);
        c9061Ho1.f5995g = obj;
        return c9061Ho1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9061Ho1) create((TextClassifier) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f5994f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            TextClassifier textClassifier = (TextClassifier) this.f5995g;
            this.f5994f = 1;
            if (C9385No1.m5036a(this.f5996h, this.f5997i, this.f5998j, textClassifier, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
