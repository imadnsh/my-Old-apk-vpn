package com.adapty.internal.utils;

import android.util.Log;
import com.adapty.utils.AdaptyLogHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/utils/DefaultLogHandler;", "Lcom/adapty/utils/AdaptyLogHandler;", "<init>", "()V", "Lcom/adapty/utils/AdaptyLogLevel;", "level", "", "originalMessage", "Lkotlin/Function1;", "LTi2;", "logAction", CreativeInfo.f40177f, "(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "message", "onLogMessageReceived", "(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DefaultLogHandler implements AdaptyLogHandler {

    @Deprecated
    private static final int CHUNK_MAX_LENGTH = 4000;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final int MAX_CHUNKS = 5;

    @Deprecated
    private static final String TAG = "Adapty_v4.0.2";

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/utils/DefaultLogHandler$Companion;", "", "()V", "CHUNK_MAX_LENGTH", "", "MAX_CHUNKS", "TAG", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void log(AdaptyLogLevel level, String originalMessage, Function1 logAction) {
        String str;
        if (originalMessage.length() <= 4000) {
            logAction.invoke(level + ": " + originalMessage);
            return;
        }
        int length = originalMessage.length();
        if (length > 20000) {
            length = 20000;
        }
        for (int i = 0; i < length; i += 4000) {
            int i2 = (i / 4000) + 1;
            if (length == originalMessage.length()) {
                int i3 = i + 4000;
                if (i3 > length) {
                    i3 = length;
                }
                String substring = originalMessage.substring(i, i3);
                AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                StringBuilder sb = new StringBuilder();
                sb.append(level);
                sb.append(": (chunk ");
                sb.append(i2);
                str = AbstractC0804Lz.m4595l(") ", substring, sb);
            } else if (i2 == 5) {
                String m2526h = GD0.m2526h(originalMessage.length(), " (total length: ", ")");
                String substring2 = originalMessage.substring(i, (i + 4000) - m2526h.length());
                AbstractC10379bz0.m10864p(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                str = level + ": (chunk " + i2 + ") " + substring2 + m2526h;
            } else {
                String substring3 = originalMessage.substring(i, i + 4000);
                AbstractC10379bz0.m10864p(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                str = level + ": (chunk " + i2 + ") " + substring3;
            }
            logAction.invoke(str);
        }
    }

    @Override // com.adapty.utils.AdaptyLogHandler
    public void onLogMessageReceived(AdaptyLogLevel level, String message) {
        String str;
        String str2;
        String str3;
        String str4;
        AbstractC10379bz0.m10865q(level, "level");
        AbstractC10379bz0.m10865q(message, "message");
        boolean equals = level.equals(AdaptyLogLevel.ERROR);
        int i = BrandSafetyUtils.f38774h;
        int i2 = 0;
        if (equals) {
            if (message.length() <= 4000) {
                AbstractC6925S.m30751h(TAG, level + ": " + message);
                return;
            }
            int length = message.length();
            if (length <= 20000) {
                i = length;
            }
            while (i2 < i) {
                int i3 = (i2 / 4000) + 1;
                if (i == message.length()) {
                    int i4 = i2 + 4000;
                    if (i4 > i) {
                        i4 = i;
                    }
                    String substring = message.substring(i2, i4);
                    AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    StringBuilder sb = new StringBuilder();
                    sb.append(level);
                    sb.append(": (chunk ");
                    sb.append(i3);
                    str4 = AbstractC0804Lz.m4595l(") ", substring, sb);
                } else if (i3 == 5) {
                    String m2526h = GD0.m2526h(message.length(), " (total length: ", ")");
                    String substring2 = message.substring(i2, (i2 + 4000) - m2526h.length());
                    AbstractC10379bz0.m10864p(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    str4 = level + ": (chunk " + i3 + ") " + substring2 + m2526h;
                } else {
                    String substring3 = message.substring(i2, i2 + 4000);
                    AbstractC10379bz0.m10864p(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    str4 = level + ": (chunk " + i3 + ") " + substring3;
                }
                AbstractC6925S.m30751h(TAG, str4);
                i2 += 4000;
            }
            return;
        }
        if (level.equals(AdaptyLogLevel.WARN)) {
            if (message.length() <= 4000) {
                AbstractC6925S.m30769z(TAG, level + ": " + message);
                return;
            }
            int length2 = message.length();
            if (length2 <= 20000) {
                i = length2;
            }
            while (i2 < i) {
                int i5 = (i2 / 4000) + 1;
                if (i == message.length()) {
                    int i6 = i2 + 4000;
                    if (i6 > i) {
                        i6 = i;
                    }
                    String substring4 = message.substring(i2, i6);
                    AbstractC10379bz0.m10864p(substring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(level);
                    sb2.append(": (chunk ");
                    sb2.append(i5);
                    str3 = AbstractC0804Lz.m4595l(") ", substring4, sb2);
                } else if (i5 == 5) {
                    String m2526h2 = GD0.m2526h(message.length(), " (total length: ", ")");
                    String substring5 = message.substring(i2, (i2 + 4000) - m2526h2.length());
                    AbstractC10379bz0.m10864p(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                    str3 = level + ": (chunk " + i5 + ") " + substring5 + m2526h2;
                } else {
                    String substring6 = message.substring(i2, i2 + 4000);
                    AbstractC10379bz0.m10864p(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
                    str3 = level + ": (chunk " + i5 + ") " + substring6;
                }
                AbstractC6925S.m30769z(TAG, str3);
                i2 += 4000;
            }
            return;
        }
        if (level.equals(AdaptyLogLevel.INFO)) {
            if (message.length() <= 4000) {
                Log.i(TAG, level + ": " + message);
                return;
            }
            int length3 = message.length();
            if (length3 <= 20000) {
                i = length3;
            }
            while (i2 < i) {
                int i7 = (i2 / 4000) + 1;
                if (i == message.length()) {
                    int i8 = i2 + 4000;
                    if (i8 > i) {
                        i8 = i;
                    }
                    String substring7 = message.substring(i2, i8);
                    AbstractC10379bz0.m10864p(substring7, "this as java.lang.String…ing(startIndex, endIndex)");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(level);
                    sb3.append(": (chunk ");
                    sb3.append(i7);
                    str2 = AbstractC0804Lz.m4595l(") ", substring7, sb3);
                } else if (i7 == 5) {
                    String m2526h3 = GD0.m2526h(message.length(), " (total length: ", ")");
                    String substring8 = message.substring(i2, (i2 + 4000) - m2526h3.length());
                    AbstractC10379bz0.m10864p(substring8, "this as java.lang.String…ing(startIndex, endIndex)");
                    str2 = level + ": (chunk " + i7 + ") " + substring8 + m2526h3;
                } else {
                    String substring9 = message.substring(i2, i2 + 4000);
                    AbstractC10379bz0.m10864p(substring9, "this as java.lang.String…ing(startIndex, endIndex)");
                    str2 = level + ": (chunk " + i7 + ") " + substring9;
                }
                Log.i(TAG, str2);
                i2 += 4000;
            }
            return;
        }
        if (level.equals(AdaptyLogLevel.VERBOSE)) {
            if (message.length() <= 4000) {
                Log.v(TAG, level + ": " + message);
                return;
            }
            int length4 = message.length();
            if (length4 <= 20000) {
                i = length4;
            }
            while (i2 < i) {
                int i9 = (i2 / 4000) + 1;
                if (i == message.length()) {
                    int i10 = i2 + 4000;
                    if (i10 > i) {
                        i10 = i;
                    }
                    String substring10 = message.substring(i2, i10);
                    AbstractC10379bz0.m10864p(substring10, "this as java.lang.String…ing(startIndex, endIndex)");
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(level);
                    sb4.append(": (chunk ");
                    sb4.append(i9);
                    str = AbstractC0804Lz.m4595l(") ", substring10, sb4);
                } else if (i9 == 5) {
                    String m2526h4 = GD0.m2526h(message.length(), " (total length: ", ")");
                    String substring11 = message.substring(i2, (i2 + 4000) - m2526h4.length());
                    AbstractC10379bz0.m10864p(substring11, "this as java.lang.String…ing(startIndex, endIndex)");
                    str = level + ": (chunk " + i9 + ") " + substring11 + m2526h4;
                } else {
                    String substring12 = message.substring(i2, i2 + 4000);
                    AbstractC10379bz0.m10864p(substring12, "this as java.lang.String…ing(startIndex, endIndex)");
                    str = level + ": (chunk " + i9 + ") " + substring12;
                }
                Log.v(TAG, str);
                i2 += 4000;
            }
        }
    }
}
