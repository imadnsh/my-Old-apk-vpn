package com.adapty.internal.crossplatform;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C9696Ti0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\n \u000b*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0006\u0018\u0001*\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\n \u000b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SerializationHelper;", "", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "transformFileLocation", "<init>", "(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "json", "Ljava/lang/Class;", "type", "kotlin.jvm.PlatformType", "fromJson", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "argument", "parseJsonArgument", "(Ljava/lang/Object;)Ljava/lang/Object;", "src", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "LTi0;", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()LTi0;", "gson", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SerializationHelper {

    /* renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson;
    private final FileLocationTransformer transformFileLocation;

    public SerializationHelper(FileLocationTransformer fileLocationTransformer) {
        AbstractC10379bz0.m10865q(fileLocationTransformer, "transformFileLocation");
        this.transformFileLocation = fileLocationTransformer;
        this.gson = AbstractC13019s81.m34078U(new SerializationHelper$gson$2(this));
    }

    private final C9696Ti0 getGson() {
        Object value = this.gson.getValue();
        AbstractC10379bz0.m10864p(value, "<get-gson>(...)");
        return (C9696Ti0) value;
    }

    public final <T> T fromJson(String json, Class<T> type) {
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(type, "type");
        return (T) getGson().m7074d(json, type);
    }

    public final <T> T parseJsonArgument(Object argument) {
        try {
            String str = argument instanceof String ? (String) argument : null;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final String toJson(Object src) {
        AbstractC10379bz0.m10865q(src, "src");
        return getGson().m7080j(src);
    }
}
