package io.sentry;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import io.sentry.clientreport.C7147b;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7292k;
import java.io.IOException;

/* renamed from: io.sentry.s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC7356s2 implements InterfaceC6831M0 {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile("profile"),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log(CreativeInfo.f40177f),
    TraceMetric("trace_metric"),
    Span("span"),
    Unknown("__unknown__");

    private final String itemType;

    EnumC7356s2(String str) {
        this.itemType = str;
    }

    public static EnumC7356s2 resolve(Object obj) {
        return obj instanceof C7230k2 ? ((C7292k) ((C7230k2) obj).f47584b.m31217y(C7292k.class, "feedback")) == null ? Event : Feedback : obj instanceof C7276F ? Transaction : obj instanceof C7171f3 ? Session : obj instanceof C7147b ? ClientReport : Attachment;
    }

    public static EnumC7356s2 valueOfLabel(String str) {
        for (EnumC7356s2 enumC7356s2 : values()) {
            if (enumC7356s2.itemType.equals(str)) {
                return enumC7356s2;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30640n(this.itemType);
    }
}
