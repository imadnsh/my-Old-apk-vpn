package com.ironsource;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.O4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3543O4 implements InterfaceC3510M7 {

    /* renamed from: com.ironsource.O4$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29074a;

        static {
            int[] iArr = new int[EnumC3471K4.values().length];
            try {
                iArr[EnumC3471K4.f28821c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3471K4.f28822d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3471K4.f28823e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3471K4.f28824f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f29074a = iArr;
        }
    }

    @Override // com.ironsource.InterfaceC3510M7
    /* renamed from: a */
    public InterfaceC3579Q4 mo19030a(Context context, EnumC3471K4 enumC3471K4) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(enumC3471K4, "source");
        int i = a.f29074a[enumC3471K4.ordinal()];
        if (i == 1) {
            return new C3525N4(context, "supersonic_shared_preferen");
        }
        if (i == 2) {
            return new C3525N4(context, "unityads-installinfo");
        }
        if (i == 3) {
            return new C3525N4(context, C3561P4.f29566c);
        }
        if (i == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
