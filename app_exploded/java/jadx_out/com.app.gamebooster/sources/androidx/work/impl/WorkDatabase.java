package androidx.work.impl;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import p000.AbstractC13372uJ1;
import p000.InterfaceC0195Cy;
import p000.InterfaceC11185gv2;
import p000.InterfaceC11511iv2;
import p000.InterfaceC12818qv2;
import p000.InterfaceC13470uv2;
import p000.InterfaceC6694hR;
import p000.InterfaceC9767Uq1;
import p000.J42;
import p000.Mu2;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m32050d2 = {"Landroidx/work/impl/WorkDatabase;", "LuJ1;", "<init>", "()V", "Companion", "Mu2", "work-runtime_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class WorkDatabase extends AbstractC13372uJ1 {
    public static final Mu2 Companion = new Mu2();

    public static final WorkDatabase create(Context context, Executor executor, InterfaceC0195Cy interfaceC0195Cy, boolean z) {
        Companion.getClass();
        return Mu2.m4839a(context, executor, interfaceC0195Cy, z);
    }

    public abstract InterfaceC6694hR dependencyDao();

    public abstract InterfaceC9767Uq1 preferenceDao();

    public abstract J42 systemIdInfoDao();

    public abstract InterfaceC11185gv2 workNameDao();

    public abstract InterfaceC11511iv2 workProgressDao();

    public abstract InterfaceC12818qv2 workSpecDao();

    public abstract InterfaceC13470uv2 workTagDao();
}
