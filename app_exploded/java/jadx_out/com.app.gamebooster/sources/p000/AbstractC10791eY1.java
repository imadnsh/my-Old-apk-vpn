package p000;

import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: eY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10791eY1 {

    /* renamed from: a */
    public static final LinkedHashSet f44216a;

    /* renamed from: b */
    public static final C7576kx f44217b;

    static {
        List<C9576Rc0> m7484S = Uv2.m7484S(KC0.f7769a, KC0.f7776h, KC0.f7777i, KC0.f7771c, KC0.f7772d, KC0.f7774f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C9576Rc0 c9576Rc0 : m7484S) {
            AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
            linkedHashSet.add(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()));
        }
        f44216a = linkedHashSet;
        C9576Rc0 c9576Rc02 = KC0.f7775g;
        AbstractC10379bz0.m10864p(c9576Rc02, "REPEATABLE_ANNOTATION");
        f44217b = new C7576kx(c9576Rc02.m6439b(), c9576Rc02.f13237a.m6762f());
    }
}
