package com.adapty.p007ui.internal.text;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC14007yB2;
import p000.AbstractC9087Ib0;
import p000.C11289hc0;
import p000.C11452ic0;
import p000.C11879l92;
import p000.C12432oc0;
import p000.C13064sS1;
import p000.C13506v72;
import p000.C1377Um;
import p000.C8184td;
import p000.C8248ud;
import p000.C8604zz;
import p000.E82;
import p000.JO0;
import p000.JQ0;
import p000.LO0;
import p000.M92;
import p000.MO0;
import p000.PX1;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a?\u0010\r\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper;", "", "toPlainString", "(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;", "Lud;", "Lcom/adapty/ui/internal/text/StringWrapper$Single;", "processedItem", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "screen", "append", "(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "attrs", "LPX1;", "createSpanStyle", "(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)LPX1;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class StringWrapperKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void append(C8248ud c8248ud, StringWrapper.Single single, final Function1 function1, final NavigationEntry navigationEntry) {
        ComposeTextAttrs attrs = single.getAttrs();
        PX1 createSpanStyle = attrs != null ? createSpanStyle(attrs) : null;
        if (!single.getActions().isEmpty() && function1 != null && navigationEntry != null) {
            final List<Action> actions = single.getActions();
            int m34933d = c8248ud.m34933d(new JO0("action", new C11879l92(createSpanStyle, null, null, null), new MO0() { // from class: com.adapty.ui.internal.text.StringWrapperKt$append$1
                @Override // p000.MO0
                public final void onClick(LO0 lo0) {
                    AbstractC10379bz0.m10865q(lo0, "it");
                    Function1.this.invoke(new Message.ActionsRequested(actions, navigationEntry));
                }
            }));
            try {
                c8248ud.f58565a.append(single.getValue());
                return;
            } finally {
                c8248ud.m34932c(m34933d);
            }
        }
        if (createSpanStyle == null) {
            c8248ud.f58565a.append(single.getValue());
            return;
        }
        C8184td c8184td = new C8184td(createSpanStyle, c8248ud.f58565a.length(), 0, 12);
        ArrayList arrayList = c8248ud.f58566b;
        arrayList.add(c8184td);
        c8248ud.f58567c.add(c8184td);
        int size = arrayList.size() - 1;
        try {
            c8248ud.f58565a.append(single.getValue());
        } finally {
            c8248ud.m34932c(size);
        }
    }

    public static /* synthetic */ void append$default(C8248ud c8248ud, StringWrapper.Single single, Function1 function1, NavigationEntry navigationEntry, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            navigationEntry = null;
        }
        append(c8248ud, single, function1, navigationEntry);
    }

    private static final PX1 createSpanStyle(ComposeTextAttrs composeTextAttrs) {
        C8604zz textColor = composeTextAttrs.getTextColor();
        long j = textColor != null ? textColor.f62156a : C8604zz.f62154g;
        Float fontSize = composeTextAttrs.getFontSize();
        long m36013Q = fontSize != null ? AbstractC14007yB2.m36013Q(fontSize.floatValue(), 4294967296L) : M92.f9203c;
        AbstractC9087Ib0 fontFamily = composeTextAttrs.getFontFamily();
        C8604zz backgroundColor = composeTextAttrs.getBackgroundColor();
        long j2 = backgroundColor != null ? backgroundColor.f62156a : C8604zz.f62154g;
        C13506v72 textDecoration = composeTextAttrs.getTextDecoration();
        Float letterSpacing = composeTextAttrs.getLetterSpacing();
        return new PX1(j, m36013Q, (C12432oc0) null, (C11289hc0) null, (C11452ic0) null, fontFamily, (String) null, letterSpacing != null ? AbstractC14007yB2.m36013Q(letterSpacing.floatValue(), 4294967296L) : M92.f9203c, (C1377Um) null, (E82) null, (JQ0) null, j2, textDecoration, (C13064sS1) null, 59228);
    }

    public static final String toPlainString(StringWrapper stringWrapper) {
        AbstractC10379bz0.m10865q(stringWrapper, "<this>");
        if (stringWrapper instanceof StringWrapper.Single) {
            return ((StringWrapper.Single) stringWrapper).getValue();
        }
        if (stringWrapper instanceof StringWrapper.ComplexStr) {
            return StringWrapper.ComplexStr.resolve$default((StringWrapper.ComplexStr) stringWrapper, null, null, 3, null).getValue().f59823b;
        }
        throw new NoWhenBranchMatchedException();
    }
}
