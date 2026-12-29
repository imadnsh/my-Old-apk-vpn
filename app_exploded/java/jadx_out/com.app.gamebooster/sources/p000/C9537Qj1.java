package p000;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* renamed from: Qj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9537Qj1 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C9537Qj1 f12634i = new C9537Qj1();

    public C9537Qj1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
    }
}
