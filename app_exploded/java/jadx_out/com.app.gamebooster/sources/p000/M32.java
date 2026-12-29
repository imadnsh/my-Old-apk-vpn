package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M32 extends AbstractC6518em {

    /* renamed from: h */
    public final P32 f9150h;

    /* JADX WARN: Multi-variable type inference failed */
    public M32(String str, C7483je[] c7483jeArr, InterfaceC9040He0 interfaceC9040He0) {
        super(str, c7483jeArr);
        this.f44386g = EnumC9399Nv1.f10539b;
        this.f9150h = (P32) interfaceC9040He0;
    }

    @Override // p000.AbstractC6707he
    /* renamed from: a */
    public final void mo3654a(C6709hg c6709hg, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        WeakReference weakReference = new WeakReference(c6709hg);
        boolean m30081d = m30081d();
        boolean z = this.f46423e;
        C7483je[] c7483jeArr = this.f46420b;
        ArrayList arrayList = new ArrayList(c7483jeArr.length);
        for (C7483je c7483je : c7483jeArr) {
            arrayList.add(((InterfaceC11955lg2) c7483je.f50164c.getValue()).mo58c());
        }
        jSDecoratorsBridgingObject.registerAsyncFunction(this.f46419a, m30081d, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new C1531X5(weakReference, str, this, c6709hg, 15));
    }
}
