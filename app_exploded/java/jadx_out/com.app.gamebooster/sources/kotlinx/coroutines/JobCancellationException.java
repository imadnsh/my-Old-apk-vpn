package kotlinx.coroutines;

import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12209nB0;
import p000.C12859r91;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, m32050d2 = {"Lkotlinx/coroutines/JobCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "kotlinx-coroutines-core"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JobCancellationException extends CancellationException {

    /* renamed from: a */
    public final transient C12209nB0 f51161a;

    public JobCancellationException(String str, Throwable th, C12209nB0 c12209nB0) {
        super(str);
        this.f51161a = c12209nB0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        if (!AbstractC10379bz0.m10859k(jobCancellationException.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = jobCancellationException.f51161a;
        if (obj2 == null) {
            obj2 = C12859r91.f55981a;
        }
        Object obj3 = this.f51161a;
        if (obj3 == null) {
            obj3 = C12859r91.f55981a;
        }
        return AbstractC10379bz0.m10859k(obj2, obj3) && AbstractC10379bz0.m10859k(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC10379bz0.m10862n(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.f51161a;
        if (obj == null) {
            obj = C12859r91.f55981a;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f51161a;
        if (obj == null) {
            obj = C12859r91.f55981a;
        }
        sb.append(obj);
        return sb.toString();
    }
}
