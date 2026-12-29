package expo.modules.clipboard;

import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.records.Field;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.XD1;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lexpo/modules/clipboard/GetStringOptions;", "LXD1;", "<init>", "()V", "Lexpo/modules/clipboard/StringFormat;", "preferredFormat", "Lexpo/modules/clipboard/StringFormat;", "getPreferredFormat", "()Lexpo/modules/clipboard/StringFormat;", "setPreferredFormat", "(Lexpo/modules/clipboard/StringFormat;)V", "getPreferredFormat$annotations", "expo-clipboard_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class GetStringOptions implements XD1 {
    private StringFormat preferredFormat = StringFormat.PLAIN;

    @Field
    public static /* synthetic */ void getPreferredFormat$annotations() {
    }

    public final StringFormat getPreferredFormat() {
        return this.preferredFormat;
    }

    public final void setPreferredFormat(StringFormat stringFormat) {
        AbstractC10379bz0.m10865q(stringFormat, "<set-?>");
        this.preferredFormat = stringFormat;
    }
}
