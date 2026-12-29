package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;
import p000.AbstractC8207tz;
import p000.GD0;

/* renamed from: com.ironsource.o1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5208o1 {

    /* renamed from: b */
    public static final a f36803b = new a(null);

    /* renamed from: c */
    private static final int f36804c = -1;

    /* renamed from: a */
    private final C5356u0 f36805a;

    /* renamed from: com.ironsource.o1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: com.ironsource.o1$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return AbstractC0492HP.m3133q(Integer.valueOf(((LevelPlayAdSize) t2).getWidth()), Integer.valueOf(((LevelPlayAdSize) t).getWidth()));
        }
    }

    /* renamed from: com.ironsource.o1$c */
    public static final class c<T> implements Comparator {

        /* renamed from: a */
        final /* synthetic */ Comparator f36806a;

        public c(Comparator comparator) {
            this.f36806a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f36806a.compare(t, t2);
            return compare != 0 ? compare : AbstractC0492HP.m3133q(Integer.valueOf(((LevelPlayAdSize) t2).getHeight()), Integer.valueOf(((LevelPlayAdSize) t).getHeight()));
        }
    }

    public C5208o1(C5356u0 c5356u0) {
        AbstractC10379bz0.m10865q(c5356u0, "adSizeTools");
        this.f36805a = c5356u0;
    }

    /* renamed from: a */
    public final LevelPlayAdSize m23196a(Context context, Integer num) {
        AbstractC10379bz0.m10865q(context, "context");
        if (!this.f36805a.m18878a()) {
            IronLog.API.error(C5356u0.m24330a(this.f36805a, "The SDK must be successfully initialized to create an Adaptive Ad Size", (String) null, 2, (Object) null));
            return null;
        }
        Integer m24336b = this.f36805a.m24336b(context);
        if (m24336b == null) {
            IronLog.API.error(C5356u0.m24330a(this.f36805a, "Error getting max current orientation banner height", (String) null, 2, (Object) null));
            return null;
        }
        int intValue = m24336b.intValue();
        int m23193a = m23193a(num, context);
        int m24333a = this.f36805a.m24333a(m23193a);
        List<LevelPlayAdSize> m23194a = m23194a();
        for (LevelPlayAdSize levelPlayAdSize : m23195a(m23194a, intValue, m23193a)) {
            if (levelPlayAdSize.getWidth() <= m23193a && (levelPlayAdSize.getHeight() <= m24333a || m24333a == -1)) {
                m24333a = Math.max(m24333a, levelPlayAdSize.getHeight());
                break;
            }
        }
        levelPlayAdSize = null;
        if (levelPlayAdSize == null) {
            m24333a = ((LevelPlayAdSize) AbstractC8207tz.m34804Z0(m23194a)).getHeight();
            levelPlayAdSize = AbstractC6490eM.m29094w(m23193a, m24333a);
        }
        int i = m24333a;
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize;
        IronLog ironLog = IronLog.INTERNAL;
        C5356u0 c5356u0 = this.f36805a;
        StringBuilder m2533o = GD0.m2533o(m23193a, "Adaptive: ", i, "x", " Fallback: ");
        m2533o.append(levelPlayAdSize2);
        ironLog.info(C5356u0.m24330a(c5356u0, m2533o.toString(), (String) null, 2, (Object) null));
        return new LevelPlayAdSize(m23193a, i, C5166j.f36417f, true, levelPlayAdSize2);
    }

    /* renamed from: a */
    private final int m23193a(Integer num, Context context) {
        if (num != null && num.intValue() < 0) {
            IronLog.API.info(C5356u0.m24330a(this.f36805a, "Width is invalid, screen width will be used", (String) null, 2, (Object) null));
            return C5231p5.f36989a.m23396b(context);
        }
        if (num == null) {
            return C5231p5.f36989a.m23396b(context);
        }
        return num.intValue();
    }

    /* renamed from: a */
    private final List<LevelPlayAdSize> m23194a() {
        return AbstractC8207tz.m34819o1(new c(new b()), this.f36805a.m24337c());
    }

    /* renamed from: a */
    private final List<LevelPlayAdSize> m23195a(List<LevelPlayAdSize> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
            if (levelPlayAdSize.getHeight() <= i && levelPlayAdSize.getWidth() <= i2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
