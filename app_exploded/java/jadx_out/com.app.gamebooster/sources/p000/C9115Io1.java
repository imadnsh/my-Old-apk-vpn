package p000;

import android.view.textclassifier.TextClassifier;
import kotlin.jvm.functions.Function2;

/* renamed from: Io1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9115Io1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f6612f;

    /* renamed from: g */
    public final /* synthetic */ TextClassifier f6613g;

    /* renamed from: h */
    public final /* synthetic */ P32 f6614h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9115Io1(TextClassifier textClassifier, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6613g = textClassifier;
        this.f6614h = (P32) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9115Io1(this.f6613g, this.f6614h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9115Io1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f6612f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        TextClassifier textClassifier = this.f6613g;
        if (textClassifier == null) {
            return null;
        }
        this.f6612f = 1;
        Object invoke = this.f6614h.invoke(textClassifier, this);
        return invoke == enumC1281TG ? enumC1281TG : invoke;
    }
}
