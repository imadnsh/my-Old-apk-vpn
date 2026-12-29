package io.sentry.android.replay;

import io.sentry.rrweb.AbstractC7341b;
import java.util.Comparator;
import p000.AbstractC0492HP;

/* renamed from: io.sentry.android.replay.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7066g implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f48413a;

    public /* synthetic */ C7066g(int i) {
        this.f48413a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f48413a) {
            case 0:
                return AbstractC0492HP.m3133q(Long.valueOf(((C7071j) obj).f48436b), Long.valueOf(((C7071j) obj2).f48436b));
            default:
                return AbstractC0492HP.m3133q(Long.valueOf(((AbstractC7341b) obj).f49275b), Long.valueOf(((AbstractC7341b) obj2).f49275b));
        }
    }
}
