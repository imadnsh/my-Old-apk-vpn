package p000;

import android.os.Build;
import android.widget.RemoteViews;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: zh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8586zh {

    /* renamed from: a */
    public static final C8586zh f61930a = new C8586zh();

    /* renamed from: a */
    public final void m36341a(RemoteViews remoteViews, int i, AbstractC0900NT abstractC0900NT) {
        AbstractC10379bz0.m10865q(remoteViews, "<this>");
        if (Build.VERSION.SDK_INT < 31) {
            throw new IllegalArgumentException(("setClipToOutline is only available on SDK 31 and higher").toString());
        }
        remoteViews.setBoolean(i, "setClipToOutline", true);
        if (abstractC0900NT instanceof C0623JT) {
            remoteViews.setViewOutlinePreferredRadius(i, ((C0623JT) abstractC0900NT).f7171a, 1);
        } else {
            throw new IllegalStateException(("Rounded corners should not be " + abstractC0900NT.getClass().getCanonicalName()).toString());
        }
    }

    /* renamed from: b */
    public final void m36342b(RemoteViews remoteViews, int i, AbstractC0900NT abstractC0900NT) {
        if (abstractC0900NT instanceof C0836MT) {
            remoteViews.setViewLayoutHeight(i, -2.0f, 0);
            return;
        }
        if (abstractC0900NT instanceof C0705KT) {
            remoteViews.setViewLayoutHeight(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        } else if (abstractC0900NT instanceof C0623JT) {
            remoteViews.setViewLayoutHeight(i, ((C0623JT) abstractC0900NT).f7171a, 1);
        } else {
            if (!AbstractC10379bz0.m10859k(abstractC0900NT, C0769LT.f8696a)) {
                throw new NoWhenBranchMatchedException();
            }
            remoteViews.setViewLayoutHeight(i, -1.0f, 0);
        }
    }

    /* renamed from: c */
    public final void m36343c(RemoteViews remoteViews, int i, AbstractC0900NT abstractC0900NT) {
        if (abstractC0900NT instanceof C0836MT) {
            remoteViews.setViewLayoutWidth(i, -2.0f, 0);
            return;
        }
        if (abstractC0900NT instanceof C0705KT) {
            remoteViews.setViewLayoutWidth(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        } else if (abstractC0900NT instanceof C0623JT) {
            remoteViews.setViewLayoutWidth(i, ((C0623JT) abstractC0900NT).f7171a, 1);
        } else {
            if (!AbstractC10379bz0.m10859k(abstractC0900NT, C0769LT.f8696a)) {
                throw new NoWhenBranchMatchedException();
            }
            remoteViews.setViewLayoutWidth(i, -1.0f, 0);
        }
    }
}
