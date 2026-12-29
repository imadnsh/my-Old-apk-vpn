package expo.modules.kotlin.exception;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\b\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lexpo/modules/kotlin/exception/CodedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "", "getCode", "()Ljava/lang/String;", BackendInternalErrorDeserializer.CODE, "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class CodedException extends Exception {

    /* renamed from: a */
    public final String f44511a;

    public CodedException() {
        super(null, null);
    }

    public final String getCode() {
        String str = this.f44511a;
        if (str != null) {
            return str;
        }
        String simpleName = getClass().getSimpleName();
        Pattern compile = Pattern.compile("(Exception)$");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        String replaceAll = compile.matcher(simpleName).replaceAll("");
        AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("(.)([A-Z])");
        AbstractC10379bz0.m10864p(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("$1_$2");
        AbstractC10379bz0.m10864p(replaceAll2, "replaceAll(...)");
        Locale locale = Locale.ROOT;
        AbstractC10379bz0.m10864p(locale, "ROOT");
        String upperCase = replaceAll2.toUpperCase(locale);
        AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
        return "ERR_".concat(upperCase);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CodedException(String str, String str2, Throwable th) {
        super(str2, th);
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        this.f44511a = str;
    }
}
