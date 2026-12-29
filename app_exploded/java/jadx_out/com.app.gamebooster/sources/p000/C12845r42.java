package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function1;

/* renamed from: r42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12845r42 extends AbstractC6707he {

    /* renamed from: g */
    public final C13370uI1 f55932g;

    /* renamed from: h */
    public final Function1 f55933h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12845r42(String str, C7483je[] c7483jeArr, C13370uI1 c13370uI1, Function1 function1) {
        super(str, c7483jeArr);
        AbstractC10379bz0.m10865q(str, "name");
        this.f55932g = c13370uI1;
        this.f55933h = function1;
    }

    @Override // p000.AbstractC6707he
    /* renamed from: a */
    public final void mo3654a(C6709hg c6709hg, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        jSDecoratorsBridgingObject.registerSyncFunction(this.f46419a, m30081d(), this.f46423e, (ExpectedType[]) m30080c().toArray(new ExpectedType[0]), new C1531X5(this, str, c6709hg, 16));
    }
}
