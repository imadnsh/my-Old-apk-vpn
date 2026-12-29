package com.adapty.p007ui.internal.p008ui.event;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"", "Lcom/adapty/ui/internal/ui/event/EventHandler;", "Lkotlin/Function1;", "", "", "predictedFireCount", "currentTransitionId", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "appearAnimations", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)Ljava/util/List;", "APPEAR_EVENTS", "Ljava/util/List;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EventHandlerKt {
    private static final List<String> APPEAR_EVENTS = Uv2.m7484S("on_will_appear", "on_did_appear");

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TriggerFilter.values().length];
            try {
                iArr[TriggerFilter.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerFilter.NOT_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
    
        if (((java.lang.Number) r13.invoke(r9)).intValue() > 1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
    
        if (((java.lang.Number) r13.invoke(r9)).intValue() <= 1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
    
        r4 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
    
        if (r4.hasNext() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c7, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f4, code lost:
    
        r2 = (java.lang.String) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        if (r2 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f9, code lost:
    
        r7 = new kotlin.Pair(java.lang.Integer.valueOf(com.adapty.p007ui.internal.p008ui.event.EventHandlerKt.APPEAR_EVENTS.indexOf(r2)), r1.getAnimations$adapty_ui_release());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010c, code lost:
    
        if (r7 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
    
        r0.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
    
        r2 = r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d1, code lost:
    
        if (r4.hasNext() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d4, code lost:
    
        r3 = com.adapty.p007ui.internal.p008ui.event.EventHandlerKt.APPEAR_EVENTS.indexOf((java.lang.String) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dd, code lost:
    
        r5 = r4.next();
        r6 = com.adapty.p007ui.internal.p008ui.event.EventHandlerKt.APPEAR_EVENTS.indexOf((java.lang.String) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ea, code lost:
    
        if (r3 <= r6) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ec, code lost:
    
        r2 = r5;
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f2, code lost:
    
        if (r4.hasNext() != false) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.adapty.p007ui.internal.p008ui.attributes.Animation<?>> appearAnimations(java.util.List<com.adapty.p007ui.internal.p008ui.event.EventHandler> r12, kotlin.jvm.functions.Function1 r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.event.EventHandlerKt.appearAnimations(java.util.List, kotlin.jvm.functions.Function1, java.lang.String):java.util.List");
    }

    public static /* synthetic */ List appearAnimations$default(List list, Function1 function1, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = EventHandlerKt$appearAnimations$1.INSTANCE;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return appearAnimations(list, function1, str);
    }
}
