package expo.modules.webbrowser;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.records.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.XD1;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b#\b\u0080\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015Jf\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010#\u0012\u0004\b'\u0010(\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010&R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010#\u0012\u0004\b+\u0010(\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010&R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010,\u0012\u0004\b0\u0010(\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010/R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u00101\u0012\u0004\b5\u0010(\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u00104R(\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u00101\u0012\u0004\b8\u0010(\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u00104R(\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u00101\u0012\u0004\b;\u0010(\u001a\u0004\b9\u0010\u0015\"\u0004\b:\u00104R(\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u00101\u0012\u0004\b>\u0010(\u001a\u0004\b<\u0010\u0015\"\u0004\b=\u00104R(\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u00101\u0012\u0004\bA\u0010(\u001a\u0004\b?\u0010\u0015\"\u0004\b@\u00104¨\u0006B"}, m32050d2 = {"Lexpo/modules/webbrowser/OpenBrowserOptions;", "LXD1;", "", "toolbarColor", "secondaryToolbarColor", "", "browserPackage", "", "showTitle", "enableDefaultShareMenuItem", "enableBarCollapsing", "showInRecents", "shouldCreateTask", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZZZZZ)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZZZZZ)Lexpo/modules/webbrowser/OpenBrowserOptions;", "toString", "hashCode", "()I", "", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getToolbarColor", "setToolbarColor", "(Ljava/lang/Integer;)V", "getToolbarColor$annotations", "()V", "getSecondaryToolbarColor", "setSecondaryToolbarColor", "getSecondaryToolbarColor$annotations", "Ljava/lang/String;", "getBrowserPackage", "setBrowserPackage", "(Ljava/lang/String;)V", "getBrowserPackage$annotations", "Z", "getShowTitle", "setShowTitle", "(Z)V", "getShowTitle$annotations", "getEnableDefaultShareMenuItem", "setEnableDefaultShareMenuItem", "getEnableDefaultShareMenuItem$annotations", "getEnableBarCollapsing", "setEnableBarCollapsing", "getEnableBarCollapsing$annotations", "getShowInRecents", "setShowInRecents", "getShowInRecents$annotations", "getShouldCreateTask", "setShouldCreateTask", "getShouldCreateTask$annotations", "expo-web-browser_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class OpenBrowserOptions implements XD1 {
    private String browserPackage;
    private boolean enableBarCollapsing;
    private boolean enableDefaultShareMenuItem;
    private Integer secondaryToolbarColor;
    private boolean shouldCreateTask;
    private boolean showInRecents;
    private boolean showTitle;
    private Integer toolbarColor;

    public OpenBrowserOptions() {
        this(null, null, null, false, false, false, false, false, 255, null);
    }

    public static /* synthetic */ OpenBrowserOptions copy$default(OpenBrowserOptions openBrowserOptions, Integer num, Integer num2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            num = openBrowserOptions.toolbarColor;
        }
        if ((i & 2) != 0) {
            num2 = openBrowserOptions.secondaryToolbarColor;
        }
        if ((i & 4) != 0) {
            str = openBrowserOptions.browserPackage;
        }
        if ((i & 8) != 0) {
            z = openBrowserOptions.showTitle;
        }
        if ((i & 16) != 0) {
            z2 = openBrowserOptions.enableDefaultShareMenuItem;
        }
        if ((i & 32) != 0) {
            z3 = openBrowserOptions.enableBarCollapsing;
        }
        if ((i & 64) != 0) {
            z4 = openBrowserOptions.showInRecents;
        }
        if ((i & 128) != 0) {
            z5 = openBrowserOptions.shouldCreateTask;
        }
        boolean z6 = z4;
        boolean z7 = z5;
        boolean z8 = z2;
        boolean z9 = z3;
        return openBrowserOptions.copy(num, num2, str, z, z8, z9, z6, z7);
    }

    @Field
    public static /* synthetic */ void getBrowserPackage$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnableBarCollapsing$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnableDefaultShareMenuItem$annotations() {
    }

    @Field
    public static /* synthetic */ void getSecondaryToolbarColor$annotations() {
    }

    @Field(key = "createTask")
    public static /* synthetic */ void getShouldCreateTask$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowInRecents$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowTitle$annotations() {
    }

    @Field
    public static /* synthetic */ void getToolbarColor$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getToolbarColor() {
        return this.toolbarColor;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getSecondaryToolbarColor() {
        return this.secondaryToolbarColor;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBrowserPackage() {
        return this.browserPackage;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getShowTitle() {
        return this.showTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEnableDefaultShareMenuItem() {
        return this.enableDefaultShareMenuItem;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getEnableBarCollapsing() {
        return this.enableBarCollapsing;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getShowInRecents() {
        return this.showInRecents;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShouldCreateTask() {
        return this.shouldCreateTask;
    }

    public final OpenBrowserOptions copy(Integer toolbarColor, Integer secondaryToolbarColor, String browserPackage, boolean showTitle, boolean enableDefaultShareMenuItem, boolean enableBarCollapsing, boolean showInRecents, boolean shouldCreateTask) {
        return new OpenBrowserOptions(toolbarColor, secondaryToolbarColor, browserPackage, showTitle, enableDefaultShareMenuItem, enableBarCollapsing, showInRecents, shouldCreateTask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenBrowserOptions)) {
            return false;
        }
        OpenBrowserOptions openBrowserOptions = (OpenBrowserOptions) other;
        return AbstractC10379bz0.m10859k(this.toolbarColor, openBrowserOptions.toolbarColor) && AbstractC10379bz0.m10859k(this.secondaryToolbarColor, openBrowserOptions.secondaryToolbarColor) && AbstractC10379bz0.m10859k(this.browserPackage, openBrowserOptions.browserPackage) && this.showTitle == openBrowserOptions.showTitle && this.enableDefaultShareMenuItem == openBrowserOptions.enableDefaultShareMenuItem && this.enableBarCollapsing == openBrowserOptions.enableBarCollapsing && this.showInRecents == openBrowserOptions.showInRecents && this.shouldCreateTask == openBrowserOptions.shouldCreateTask;
    }

    public final String getBrowserPackage() {
        return this.browserPackage;
    }

    public final boolean getEnableBarCollapsing() {
        return this.enableBarCollapsing;
    }

    public final boolean getEnableDefaultShareMenuItem() {
        return this.enableDefaultShareMenuItem;
    }

    public final Integer getSecondaryToolbarColor() {
        return this.secondaryToolbarColor;
    }

    public final boolean getShouldCreateTask() {
        return this.shouldCreateTask;
    }

    public final boolean getShowInRecents() {
        return this.showInRecents;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final Integer getToolbarColor() {
        return this.toolbarColor;
    }

    public int hashCode() {
        Integer num = this.toolbarColor;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.secondaryToolbarColor;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.browserPackage;
        return Boolean.hashCode(this.shouldCreateTask) + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.showTitle), 31, this.enableDefaultShareMenuItem), 31, this.enableBarCollapsing), 31, this.showInRecents);
    }

    public final void setBrowserPackage(String str) {
        this.browserPackage = str;
    }

    public final void setEnableBarCollapsing(boolean z) {
        this.enableBarCollapsing = z;
    }

    public final void setEnableDefaultShareMenuItem(boolean z) {
        this.enableDefaultShareMenuItem = z;
    }

    public final void setSecondaryToolbarColor(Integer num) {
        this.secondaryToolbarColor = num;
    }

    public final void setShouldCreateTask(boolean z) {
        this.shouldCreateTask = z;
    }

    public final void setShowInRecents(boolean z) {
        this.showInRecents = z;
    }

    public final void setShowTitle(boolean z) {
        this.showTitle = z;
    }

    public final void setToolbarColor(Integer num) {
        this.toolbarColor = num;
    }

    public String toString() {
        return "OpenBrowserOptions(toolbarColor=" + this.toolbarColor + ", secondaryToolbarColor=" + this.secondaryToolbarColor + ", browserPackage=" + this.browserPackage + ", showTitle=" + this.showTitle + ", enableDefaultShareMenuItem=" + this.enableDefaultShareMenuItem + ", enableBarCollapsing=" + this.enableBarCollapsing + ", showInRecents=" + this.showInRecents + ", shouldCreateTask=" + this.shouldCreateTask + ")";
    }

    public OpenBrowserOptions(Integer num, Integer num2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.toolbarColor = num;
        this.secondaryToolbarColor = num2;
        this.browserPackage = str;
        this.showTitle = z;
        this.enableDefaultShareMenuItem = z2;
        this.enableBarCollapsing = z3;
        this.showInRecents = z4;
        this.shouldCreateTask = z5;
    }

    public /* synthetic */ OpenBrowserOptions(Integer num, Integer num2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? true : z5);
    }
}
