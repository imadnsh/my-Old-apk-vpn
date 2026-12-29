package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC3744Z8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.cf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4941cf implements InterfaceC3744Z8, InterfaceC3744Z8.a {

    /* renamed from: a */
    private final InterfaceC4960df f34794a;

    /* renamed from: b */
    private final InterfaceC3642Te f34795b;

    /* renamed from: c */
    private final InterfaceC3363E4 f34796c;

    /* renamed from: d */
    private int f34797d;

    /* renamed from: e */
    private long f34798e;

    /* renamed from: com.ironsource.cf$a */
    public static final class a {

        /* renamed from: a */
        public static final a f34799a = new a();

        /* renamed from: b */
        public static final int f34800b = -1;

        /* renamed from: c */
        public static final int f34801c = 0;

        /* renamed from: d */
        public static final long f34802d = -1;

        private a() {
        }
    }

    public C4941cf(InterfaceC4960df interfaceC4960df, InterfaceC3642Te interfaceC3642Te, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(interfaceC4960df, C5126m4.a.f35770k);
        AbstractC10379bz0.m10865q(interfaceC3642Te, "initResponseStorage");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f34794a = interfaceC4960df;
        this.f34795b = interfaceC3642Te;
        this.f34796c = interfaceC3363E4;
        this.f34797d = -1;
        this.f34798e = -1L;
    }

    /* renamed from: b */
    private final int m21331b(Context context, InterfaceC4960df interfaceC4960df) {
        int mo21647b = interfaceC4960df.mo21647b(context, 0) + 1;
        interfaceC4960df.mo21646a(context, mo21647b);
        return mo21647b;
    }

    @Override // com.ironsource.InterfaceC3744Z8.a
    /* renamed from: a */
    public void mo20352a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f34797d = m21331b(context, this.f34794a);
        this.f34798e = m21330a(context, this.f34794a);
    }

    @Override // com.ironsource.InterfaceC3744Z8
    /* renamed from: c */
    public int mo20351c() {
        return this.f34797d;
    }

    /* renamed from: a */
    private final long m21330a(Context context, InterfaceC4960df interfaceC4960df) {
        long mo18893a = interfaceC4960df.mo18893a(context, -1L);
        if (this.f34795b.mo19810a(context) || mo18893a != -1) {
            return mo18893a;
        }
        long mo18200a = this.f34796c.mo18200a();
        IronLog.INTERNAL.verbose("set first session timestamp = " + mo18200a);
        interfaceC4960df.mo18894b(context, mo18200a);
        return mo18200a;
    }

    @Override // com.ironsource.InterfaceC3744Z8
    /* renamed from: b */
    public String mo20350b() {
        String m23056d = IronSourceUtils.m23056d();
        AbstractC10379bz0.m10864p(m23056d, "getSessionId(...)");
        return m23056d;
    }

    public /* synthetic */ C4941cf(InterfaceC4960df interfaceC4960df, InterfaceC3642Te interfaceC3642Te, InterfaceC3363E4 interfaceC3363E4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4960df, (i & 2) != 0 ? new C3660Ue() : interfaceC3642Te, (i & 4) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4);
    }

    @Override // com.ironsource.InterfaceC3744Z8
    /* renamed from: a */
    public long mo20349a() {
        return this.f34798e;
    }
}
