package com.marsounjan.icmp4a;

import android.system.ErrnoException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m32050d2 = {"com/marsounjan/icmp4a/Icmp$Error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "ProtocolException", "SocketException", "UnknownHost", "Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;", "Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;", "Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;", "icmp4a_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Icmp$Error extends Exception {

    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;", "Lcom/marsounjan/icmp4a/Icmp$Error;", "icmp4a_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ProtocolException extends Icmp$Error {

        /* renamed from: a */
        public final String f38423a;

        /* renamed from: b */
        public final Throwable f38424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProtocolException(String str, IcmpMessageSerializer$InvalidMessageContentException icmpMessageSerializer$InvalidMessageContentException) {
            super(0);
            AbstractC10379bz0.m10865q(str, "message");
            this.f38423a = str;
            this.f38424b = icmpMessageSerializer$InvalidMessageContentException;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f38424b;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            return this.f38423a;
        }
    }

    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;", "Lcom/marsounjan/icmp4a/Icmp$Error;", "icmp4a_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class UnknownHost extends Icmp$Error {

        /* renamed from: a */
        public final String f38427a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownHost(String str) {
            super(0);
            AbstractC10379bz0.m10865q(str, "message");
            this.f38427a = str;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            return this.f38427a;
        }
    }

    public /* synthetic */ Icmp$Error(int i) {
        this();
    }

    private Icmp$Error() {
    }

    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;", "Lcom/marsounjan/icmp4a/Icmp$Error;", "icmp4a_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SocketException extends Icmp$Error {

        /* renamed from: a */
        public final String f38425a;

        /* renamed from: b */
        public final Throwable f38426b;

        public SocketException(String str) {
            super(0);
            this.f38425a = str;
            this.f38426b = null;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f38426b;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            return this.f38425a;
        }

        public SocketException(String str, ErrnoException errnoException) {
            super(0);
            this.f38425a = str;
            this.f38426b = errnoException;
        }
    }
}
