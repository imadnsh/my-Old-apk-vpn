package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.C13157t00;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0080\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000fHÖ\u0001J\t\u0010-\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006."}, m32050d2 = {"Lcom/adapty/ui/internal/store/UiState;", "", "isLoading", "", "flowShown", "scrollCommand", "Lcom/adapty/ui/internal/store/ScrollCommand;", "timerCommands", "", "", "Lcom/adapty/ui/internal/store/TimerSetCommand;", "focusCommand", "Lcom/adapty/ui/internal/store/FocusCommand;", "currentFocusId", "focusGeneration", "", "alertDialog", "Lcom/adapty/ui/internal/store/AlertDialogState;", "(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)V", "getAlertDialog", "()Lcom/adapty/ui/internal/store/AlertDialogState;", "getCurrentFocusId", "()Ljava/lang/String;", "getFlowShown", "()Z", "getFocusCommand", "()Lcom/adapty/ui/internal/store/FocusCommand;", "getFocusGeneration", "()I", "getScrollCommand", "()Lcom/adapty/ui/internal/store/ScrollCommand;", "getTimerCommands", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", C5266r2.f37146d, "hashCode", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class UiState {
    private final AlertDialogState alertDialog;
    private final String currentFocusId;
    private final boolean flowShown;
    private final FocusCommand focusCommand;
    private final int focusGeneration;
    private final boolean isLoading;
    private final ScrollCommand scrollCommand;
    private final Map<String, TimerSetCommand> timerCommands;

    public UiState(boolean z, boolean z2, ScrollCommand scrollCommand, Map<String, TimerSetCommand> map, FocusCommand focusCommand, String str, int i, AlertDialogState alertDialogState) {
        AbstractC10379bz0.m10865q(map, "timerCommands");
        this.isLoading = z;
        this.flowShown = z2;
        this.scrollCommand = scrollCommand;
        this.timerCommands = map;
        this.focusCommand = focusCommand;
        this.currentFocusId = str;
        this.focusGeneration = i;
        this.alertDialog = alertDialogState;
    }

    public static /* synthetic */ UiState copy$default(UiState uiState, boolean z, boolean z2, ScrollCommand scrollCommand, Map map, FocusCommand focusCommand, String str, int i, AlertDialogState alertDialogState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = uiState.isLoading;
        }
        if ((i2 & 2) != 0) {
            z2 = uiState.flowShown;
        }
        if ((i2 & 4) != 0) {
            scrollCommand = uiState.scrollCommand;
        }
        if ((i2 & 8) != 0) {
            map = uiState.timerCommands;
        }
        if ((i2 & 16) != 0) {
            focusCommand = uiState.focusCommand;
        }
        if ((i2 & 32) != 0) {
            str = uiState.currentFocusId;
        }
        if ((i2 & 64) != 0) {
            i = uiState.focusGeneration;
        }
        if ((i2 & 128) != 0) {
            alertDialogState = uiState.alertDialog;
        }
        int i3 = i;
        AlertDialogState alertDialogState2 = alertDialogState;
        FocusCommand focusCommand2 = focusCommand;
        String str2 = str;
        return uiState.copy(z, z2, scrollCommand, map, focusCommand2, str2, i3, alertDialogState2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFlowShown() {
        return this.flowShown;
    }

    /* renamed from: component3, reason: from getter */
    public final ScrollCommand getScrollCommand() {
        return this.scrollCommand;
    }

    public final Map<String, TimerSetCommand> component4() {
        return this.timerCommands;
    }

    /* renamed from: component5, reason: from getter */
    public final FocusCommand getFocusCommand() {
        return this.focusCommand;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrentFocusId() {
        return this.currentFocusId;
    }

    /* renamed from: component7, reason: from getter */
    public final int getFocusGeneration() {
        return this.focusGeneration;
    }

    /* renamed from: component8, reason: from getter */
    public final AlertDialogState getAlertDialog() {
        return this.alertDialog;
    }

    public final UiState copy(boolean isLoading, boolean flowShown, ScrollCommand scrollCommand, Map<String, TimerSetCommand> timerCommands, FocusCommand focusCommand, String currentFocusId, int focusGeneration, AlertDialogState alertDialog) {
        AbstractC10379bz0.m10865q(timerCommands, "timerCommands");
        return new UiState(isLoading, flowShown, scrollCommand, timerCommands, focusCommand, currentFocusId, focusGeneration, alertDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiState)) {
            return false;
        }
        UiState uiState = (UiState) other;
        return this.isLoading == uiState.isLoading && this.flowShown == uiState.flowShown && AbstractC10379bz0.m10859k(this.scrollCommand, uiState.scrollCommand) && AbstractC10379bz0.m10859k(this.timerCommands, uiState.timerCommands) && AbstractC10379bz0.m10859k(this.focusCommand, uiState.focusCommand) && AbstractC10379bz0.m10859k(this.currentFocusId, uiState.currentFocusId) && this.focusGeneration == uiState.focusGeneration && AbstractC10379bz0.m10859k(this.alertDialog, uiState.alertDialog);
    }

    public final AlertDialogState getAlertDialog() {
        return this.alertDialog;
    }

    public final String getCurrentFocusId() {
        return this.currentFocusId;
    }

    public final boolean getFlowShown() {
        return this.flowShown;
    }

    public final FocusCommand getFocusCommand() {
        return this.focusCommand;
    }

    public final int getFocusGeneration() {
        return this.focusGeneration;
    }

    public final ScrollCommand getScrollCommand() {
        return this.scrollCommand;
    }

    public final Map<String, TimerSetCommand> getTimerCommands() {
        return this.timerCommands;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z = this.isLoading;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.flowShown;
        int i2 = (i + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        ScrollCommand scrollCommand = this.scrollCommand;
        int m4588e = AbstractC0804Lz.m4588e((i2 + (scrollCommand == null ? 0 : scrollCommand.hashCode())) * 31, 31, this.timerCommands);
        FocusCommand focusCommand = this.focusCommand;
        int hashCode = (m4588e + (focusCommand == null ? 0 : focusCommand.hashCode())) * 31;
        String str = this.currentFocusId;
        int m2519a = GD0.m2519a(this.focusGeneration, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        AlertDialogState alertDialogState = this.alertDialog;
        return m2519a + (alertDialogState != null ? alertDialogState.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "UiState(isLoading=" + this.isLoading + ", flowShown=" + this.flowShown + ", scrollCommand=" + this.scrollCommand + ", timerCommands=" + this.timerCommands + ", focusCommand=" + this.focusCommand + ", currentFocusId=" + this.currentFocusId + ", focusGeneration=" + this.focusGeneration + ", alertDialog=" + this.alertDialog + ")";
    }

    public /* synthetic */ UiState(boolean z, boolean z2, ScrollCommand scrollCommand, Map map, FocusCommand focusCommand, String str, int i, AlertDialogState alertDialogState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i2 & 4) != 0 ? null : scrollCommand, (i2 & 8) != 0 ? C13157t00.f57499a : map, (i2 & 16) != 0 ? null : focusCommand, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? null : alertDialogState);
    }
}
