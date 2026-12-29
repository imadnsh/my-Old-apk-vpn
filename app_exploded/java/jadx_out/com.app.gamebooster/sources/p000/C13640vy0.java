package p000;

import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: vy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13640vy0 extends AbstractC13966xy0 implements InterfaceC1380Up {

    /* renamed from: d */
    public final Object f59424d;

    public C13640vy0(Object obj, Method method) {
        super(method, C12994s00.f56619a);
        this.f59424d = obj;
    }

    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        m35951d(objArr);
        return this.f60844a.invoke(this.f59424d, Arrays.copyOf(objArr, objArr.length));
    }
}
