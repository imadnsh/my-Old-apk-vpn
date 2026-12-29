package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Ii */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0574Ii extends AbstractC6518em {

    /* renamed from: h */
    public final /* synthetic */ int f6541h = 1;

    /* renamed from: i */
    public final InterfaceC8986Ge0 f6542i;

    public C0574Ii(String str, C7483je[] c7483jeArr, Function1 function1) {
        super(str, c7483jeArr);
        this.f44386g = EnumC9399Nv1.f10539b;
        this.f6542i = function1;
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
        jSDecoratorsBridgingObject.registerAsyncFunction(this.f46419a, m30081d, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new C1531X5(weakReference, str, this, c6709hg, 1));
    }

    /* renamed from: g */
    public void mo3655g(Object[] objArr, InterfaceC11830kt1 interfaceC11830kt1, C6709hg c6709hg) {
        switch (this.f6541h) {
            case 0:
                ((Function2) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg), interfaceC11830kt1);
                break;
            default:
                interfaceC11830kt1.resolve(((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg)));
                break;
        }
    }

    public C0574Ii(String str, C7483je[] c7483jeArr, Function2 function2) {
        super(str, c7483jeArr);
        this.f44386g = EnumC9399Nv1.f10539b;
        this.f6542i = function2;
    }
}
