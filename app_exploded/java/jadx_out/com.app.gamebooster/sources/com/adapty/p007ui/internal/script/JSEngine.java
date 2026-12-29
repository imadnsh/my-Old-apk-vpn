package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u0013\u0010\u000b\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0004J#\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0001H¦@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\bJ\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSEngine;", "", "LTi2;", "initialize", "(LyF;)Ljava/lang/Object;", "", "jsExpr", "execute", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "script", "loadScript", "reset", "name", "value", "put", "(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;", "", "has", "get", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface JSEngine {
    Object execute(String str, InterfaceC8489yF interfaceC8489yF);

    Object get(String str, InterfaceC8489yF interfaceC8489yF);

    Object has(String str, InterfaceC8489yF interfaceC8489yF);

    Object initialize(InterfaceC8489yF interfaceC8489yF);

    Object loadScript(String str, InterfaceC8489yF interfaceC8489yF);

    Object put(String str, Object obj, InterfaceC8489yF interfaceC8489yF);

    Object reset(InterfaceC8489yF interfaceC8489yF);
}
