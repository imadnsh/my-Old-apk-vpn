package com.adapty.internal.utils;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC13019s81;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J5\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0016R!\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/internal/utils/CrossplatformMetaRetriever;", "", "()V", "crossplatformClass", "Ljava/lang/Class;", "getCrossplatformClass", "()Ljava/lang/Class;", "crossplatformClass$delegate", "Lkotlin/Lazy;", "crossplatformNameAndVersion", "Lkotlin/Pair;", "", "getCrossplatformNameAndVersion", "()Lkotlin/Pair;", "metaClass", "getMetaClass", "metaClass$delegate", "getDeclaredFieldOrNull", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "sourceClass", "name", "obj", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CrossplatformMetaRetriever {

    /* renamed from: crossplatformClass$delegate, reason: from kotlin metadata */
    private final Lazy crossplatformClass = AbstractC13019s81.m34078U(CrossplatformMetaRetriever$crossplatformClass$2.INSTANCE);

    /* renamed from: metaClass$delegate, reason: from kotlin metadata */
    private final Lazy metaClass = AbstractC13019s81.m34078U(CrossplatformMetaRetriever$metaClass$2.INSTANCE);

    private final Class<?> getCrossplatformClass() {
        return (Class) this.crossplatformClass.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T getDeclaredFieldOrNull(java.lang.Class<?> r2, java.lang.String r3, java.lang.Object r4) {
        /*
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L13
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Exception -> L12
            if (r2 == 0) goto L13
            r3 = 1
            r2.setAccessible(r3)     // Catch: java.lang.Exception -> L12
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Exception -> L12
            goto L14
        L12:
            return r0
        L13:
            r2 = r0
        L14:
            if (r2 != 0) goto L17
            return r0
        L17:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.CrossplatformMetaRetriever.getDeclaredFieldOrNull(java.lang.Class, java.lang.String, java.lang.Object):java.lang.Object");
    }

    private final Class<?> getMetaClass() {
        return (Class) this.metaClass.getValue();
    }

    public final Pair<String, String> getCrossplatformNameAndVersion() {
        String str;
        String str2;
        Object declaredFieldOrNull = getDeclaredFieldOrNull(getCrossplatformClass(), "meta", getCrossplatformClass());
        if (declaredFieldOrNull == null || (str = (String) getDeclaredFieldOrNull(getMetaClass(), "name", declaredFieldOrNull)) == null || (str2 = (String) getDeclaredFieldOrNull(getMetaClass(), "version", declaredFieldOrNull)) == null) {
            return null;
        }
        return new Pair<>(str, str2);
    }
}
