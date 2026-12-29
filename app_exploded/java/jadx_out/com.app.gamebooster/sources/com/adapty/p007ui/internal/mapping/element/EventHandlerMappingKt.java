package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003H\u0000\u001a\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001*\u0004\u0018\u00010\u0006H\u0002\u001a\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003H\u0002¨\u0006\t"}, m32050d2 = {"extractEventHandlers", "", "Lcom/adapty/ui/internal/ui/event/EventHandler;", "", "toActionListOrNull", "Lcom/adapty/ui/internal/ui/element/Action;", "", "toTrigger", "Lcom/adapty/ui/internal/ui/event/Trigger;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EventHandlerMappingKt {
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0043 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.adapty.p007ui.internal.p008ui.event.EventHandler> extractEventHandlers(java.util.Map<?, ?> r8) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.element.EventHandlerMappingKt.extractEventHandlers(java.util.Map):java.util.List");
    }

    private static final List<Action> toActionListOrNull(Object obj) {
        if (obj instanceof Map) {
            return Uv2.m7483R(InteractiveAttributeMappingKt.toAction((Map) obj));
        }
        if (obj instanceof Iterable) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                Action action = map != null ? InteractiveAttributeMappingKt.toAction(map) : null;
                if (action != null) {
                    arrayList.add(action);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.adapty.p007ui.internal.p008ui.event.Trigger toTrigger(java.util.Map<?, ?> r6) {
        /*
            java.lang.String r0 = "events"
            java.lang.Object r0 = r6.get(r0)
            boolean r1 = r0 instanceof java.util.List
            r2 = 0
            if (r1 == 0) goto Le
            java.util.List r0 = (java.util.List) r0
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto La5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L2d
            java.lang.String r3 = (java.lang.String) r3
            goto L2e
        L2d:
            r3 = r2
        L2e:
            if (r3 == 0) goto L1c
            r1.add(r3)
            goto L1c
        L34:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L3b
            goto L3c
        L3b:
            r1 = r2
        L3c:
            if (r1 == 0) goto La5
            java.lang.String r0 = "filter"
            java.lang.Object r0 = r6.get(r0)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L4b
            java.lang.String r0 = (java.lang.String) r0
            goto L4c
        L4b:
            r0 = r2
        L4c:
            if (r0 == 0) goto L64
            java.lang.String r3 = "first"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L59
            com.adapty.ui.internal.ui.event.TriggerFilter r0 = com.adapty.p007ui.internal.p008ui.event.TriggerFilter.FIRST
            goto L65
        L59:
            java.lang.String r3 = "not_first"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L64
            com.adapty.ui.internal.ui.event.TriggerFilter r0 = com.adapty.p007ui.internal.p008ui.event.TriggerFilter.NOT_FIRST
            goto L65
        L64:
            r0 = r2
        L65:
            java.lang.String r3 = "transitions"
            java.lang.Object r6 = r6.get(r3)
            boolean r3 = r6 instanceof java.util.List
            if (r3 == 0) goto L72
            java.util.List r6 = (java.util.List) r6
            goto L73
        L72:
            r6 = r2
        L73:
            if (r6 == 0) goto L9f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r6.iterator()
        L80:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L98
            java.lang.Object r4 = r6.next()
            boolean r5 = r4 instanceof java.lang.String
            if (r5 == 0) goto L91
            java.lang.String r4 = (java.lang.String) r4
            goto L92
        L91:
            r4 = r2
        L92:
            if (r4 == 0) goto L80
            r3.add(r4)
            goto L80
        L98:
            boolean r6 = r3.isEmpty()
            if (r6 != 0) goto L9f
            r2 = r3
        L9f:
            com.adapty.ui.internal.ui.event.Trigger r6 = new com.adapty.ui.internal.ui.event.Trigger
            r6.<init>(r1, r0, r2)
            return r6
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.element.EventHandlerMappingKt.toTrigger(java.util.Map):com.adapty.ui.internal.ui.event.Trigger");
    }
}
