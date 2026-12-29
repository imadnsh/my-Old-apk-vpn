package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/BackendError;", "", "responseCode", "", "responseBody", "", "internalErrors", "", "Lcom/adapty/internal/data/models/BackendError$InternalError;", "(ILjava/lang/String;Ljava/util/Set;)V", "getResponseBody", "()Ljava/lang/String;", "getResponseCode", "()I", "containsErrorCode", "", BackendInternalErrorDeserializer.CODE, "Companion", "InternalError", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BackendError {
    public static final String INCORRECT_SEGMENT_HASH_ERROR = "INCORRECT_SEGMENT_HASH_ERROR";
    private final Set<InternalError> internalErrors;
    private final String responseBody;
    private final int responseCode;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/BackendError$InternalError;", "", BackendInternalErrorDeserializer.CODE, "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class InternalError {
        private final String code;

        public InternalError(String str) {
            AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
            this.code = str;
        }

        public final String getCode() {
            return this.code;
        }
    }

    public BackendError(int i, String str, Set<InternalError> set) {
        AbstractC10379bz0.m10865q(str, "responseBody");
        AbstractC10379bz0.m10865q(set, "internalErrors");
        this.responseCode = i;
        this.responseBody = str;
        this.internalErrors = set;
    }

    public final boolean containsErrorCode(String code) {
        AbstractC10379bz0.m10865q(code, BackendInternalErrorDeserializer.CODE);
        Set<InternalError> set = this.internalErrors;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (AbstractC10379bz0.m10859k(((InternalError) it.next()).getCode(), code)) {
                return true;
            }
        }
        return false;
    }

    public final String getResponseBody() {
        return this.responseBody;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }
}
