package p000;

import android.content.Context;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: Jo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9169Jo1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9385No1 f7430f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9169Jo1(C9385No1 c9385No1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7430f = c9385No1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9169Jo1(this.f7430f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9169Jo1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        String str;
        TextClassificationContext build;
        TextClassifier createTextClassificationSession;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9385No1 c9385No1 = this.f7430f;
        Context context = c9385No1.f10441b;
        EnumC12240nP1 enumC12240nP1 = c9385No1.f10442c;
        TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
        int ordinal = enumC12240nP1.ordinal();
        if (ordinal == 0) {
            str = "edittext";
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            str = "textview";
        }
        AbstractC8953Fo1.m2391D();
        build = AbstractC8953Fo1.m2405n(context.getPackageName(), str).build();
        createTextClassificationSession = textClassificationManager.createTextClassificationSession(build);
        c9385No1.f10445f = createTextClassificationSession;
        return createTextClassificationSession;
    }
}
