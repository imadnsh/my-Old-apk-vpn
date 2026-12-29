package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.store.Message;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/store/AlertDialogState;", "", C5126m4.i.f35925G0, "", "message", "actions", "", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;", "callbackId", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getActions", "()Ljava/util/List;", "getCallbackId", "()Ljava/lang/String;", "getMessage", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class AlertDialogState {
    private final List<Message.JSCallback.ShowAlertDialog.AlertAction> actions;
    private final String callbackId;
    private final String message;
    private final String title;

    public AlertDialogState(String str, String str2, List<Message.JSCallback.ShowAlertDialog.AlertAction> list, String str3) {
        AbstractC10379bz0.m10865q(list, "actions");
        this.title = str;
        this.message = str2;
        this.actions = list;
        this.callbackId = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlertDialogState copy$default(AlertDialogState alertDialogState, String str, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alertDialogState.title;
        }
        if ((i & 2) != 0) {
            str2 = alertDialogState.message;
        }
        if ((i & 4) != 0) {
            list = alertDialogState.actions;
        }
        if ((i & 8) != 0) {
            str3 = alertDialogState.callbackId;
        }
        return alertDialogState.copy(str, str2, list, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<Message.JSCallback.ShowAlertDialog.AlertAction> component3() {
        return this.actions;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCallbackId() {
        return this.callbackId;
    }

    public final AlertDialogState copy(String title, String message, List<Message.JSCallback.ShowAlertDialog.AlertAction> actions, String callbackId) {
        AbstractC10379bz0.m10865q(actions, "actions");
        return new AlertDialogState(title, message, actions, callbackId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertDialogState)) {
            return false;
        }
        AlertDialogState alertDialogState = (AlertDialogState) other;
        return AbstractC10379bz0.m10859k(this.title, alertDialogState.title) && AbstractC10379bz0.m10859k(this.message, alertDialogState.message) && AbstractC10379bz0.m10859k(this.actions, alertDialogState.actions) && AbstractC10379bz0.m10859k(this.callbackId, alertDialogState.callbackId);
    }

    public final List<Message.JSCallback.ShowAlertDialog.AlertAction> getActions() {
        return this.actions;
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int m34586d = AbstractC13186t92.m34586d((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.actions);
        String str3 = this.callbackId;
        return m34586d + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.message;
        List<Message.JSCallback.ShowAlertDialog.AlertAction> list = this.actions;
        String str3 = this.callbackId;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AlertDialogState(title=", str, ", message=", str2, ", actions=");
        m34593k.append(list);
        m34593k.append(", callbackId=");
        m34593k.append(str3);
        m34593k.append(")");
        return m34593k.toString();
    }
}
