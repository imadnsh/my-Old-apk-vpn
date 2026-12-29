package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import okio.ByteString;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8264us;
import p000.AbstractC8272uz;
import p000.C1399V7;
import p000.InterfaceC11844ky0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetIsAdActivity;", "", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "activities", "", "Lokio/ByteString;", "kotlin.jvm.PlatformType", "getActivities", "()Ljava/util/List;", "activities$delegate", "Lkotlin/Lazy;", "invoke", "", "activityName", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidGetIsAdActivity {

    /* renamed from: activities$delegate, reason: from kotlin metadata */
    private final Lazy activities;
    private final SessionRepository sessionRepository;

    public AndroidGetIsAdActivity(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
        this.activities = AbstractC13019s81.m34078U(new C1399V7(this, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List activities_delegate$lambda$1(AndroidGetIsAdActivity androidGetIsAdActivity) {
        InterfaceC11844ky0 m29711E = androidGetIsAdActivity.sessionRepository.getNativeConfiguration().m29711E();
        AbstractC10379bz0.m10864p(m29711E, "getObservableAndroidActivitiesList(...)");
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29711E, 10));
        Iterator<E> it = m29711E.iterator();
        while (it.hasNext()) {
            byte[] m35001r = ((AbstractC8264us) it.next()).m35001r();
            arrayList.add(ByteString.m33072of(Arrays.copyOf(m35001r, m35001r.length)));
        }
        return arrayList;
    }

    private final List<ByteString> getActivities() {
        return (List) this.activities.getValue();
    }

    public final boolean invoke(String activityName) {
        AbstractC10379bz0.m10865q(activityName, "activityName");
        return getActivities().contains(ByteString.decodeHex(StringExtensionsKt.getSHA256Hash(activityName)));
    }
}
