package p000;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: tO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13219tO1 extends EnumC13382uO1 {
    public C13219tO1() {
        super("TEXT", 0);
    }

    @Override // p000.EnumC13382uO1
    /* renamed from: a */
    public final int mo33530a(EnumC12567pO1 enumC12567pO1) {
        AbstractC10379bz0.m10865q(enumC12567pO1, "capitalize");
        int ordinal = enumC12567pO1.ordinal();
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal == 1) {
            return 8192;
        }
        if (ordinal == 2) {
            return 16384;
        }
        if (ordinal == 3) {
            return 4096;
        }
        throw new NoWhenBranchMatchedException();
    }
}
