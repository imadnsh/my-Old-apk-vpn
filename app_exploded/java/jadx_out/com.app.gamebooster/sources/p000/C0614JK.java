package p000;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: JK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0614JK {

    /* renamed from: a */
    public final Context f7034a;

    /* renamed from: b */
    public final String f7035b;

    /* renamed from: c */
    public final InterfaceC13657w32 f7036c;

    /* renamed from: d */
    public final K71 f7037d;

    /* renamed from: e */
    public final List f7038e;

    /* renamed from: f */
    public final boolean f7039f;

    /* renamed from: g */
    public final int f7040g;

    /* renamed from: h */
    public final Executor f7041h;

    /* renamed from: i */
    public final Executor f7042i;

    /* renamed from: j */
    public final Intent f7043j;

    /* renamed from: k */
    public final boolean f7044k;

    /* renamed from: l */
    public final boolean f7045l;

    /* renamed from: m */
    public final Set f7046m;

    /* renamed from: n */
    public final List f7047n;

    /* renamed from: o */
    public final List f7048o;

    public C0614JK(Context context, String str, InterfaceC13657w32 interfaceC13657w32, K71 k71, ArrayList arrayList, boolean z, int i, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(k71, "migrationContainer");
        AbstractC8432xM.m35732r(i, "journalMode");
        AbstractC10379bz0.m10865q(executor, "queryExecutor");
        AbstractC10379bz0.m10865q(executor2, "transactionExecutor");
        AbstractC10379bz0.m10865q(arrayList2, "typeConverters");
        AbstractC10379bz0.m10865q(arrayList3, "autoMigrationSpecs");
        this.f7034a = context;
        this.f7035b = str;
        this.f7036c = interfaceC13657w32;
        this.f7037d = k71;
        this.f7038e = arrayList;
        this.f7039f = z;
        this.f7040g = i;
        this.f7041h = executor;
        this.f7042i = executor2;
        this.f7043j = intent;
        this.f7044k = z2;
        this.f7045l = z3;
        this.f7046m = linkedHashSet;
        this.f7047n = arrayList2;
        this.f7048o = arrayList3;
    }
}
