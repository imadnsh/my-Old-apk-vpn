package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* renamed from: qF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12712qF1 extends AbstractC13527vF1 implements QA0 {

    /* renamed from: a */
    public final Constructor f55410a;

    public C12712qF1(Constructor constructor) {
        AbstractC10379bz0.m10865q(constructor, "member");
        this.f55410a = constructor;
    }

    @Override // p000.AbstractC13527vF1
    /* renamed from: b */
    public final Member mo33517b() {
        return this.f55410a;
    }

    @Override // p000.QA0
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f55410a.getTypeParameters();
        AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new BF1(typeVariable));
        }
        return arrayList;
    }
}
