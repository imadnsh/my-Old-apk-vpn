.class public final Lcom/adapty/ui/internal/ui/element/ScreenHolderElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u00a8\u0006\u0007"
    }
    d2 = {
        "shouldPlayTransition",
        "",
        "previousEntry",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "newEntry",
        "navigatorConfig",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$shouldPlayTransition(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElementKt;->shouldPlayTransition(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Z

    move-result p0

    return p0
.end method

.method private static final shouldPlayTransition(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Z
    .locals 2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return v0

    :cond_0
    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getTransitions()Ljava/util/Map;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1

    return v0

    :cond_1
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_2

    return v0

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    return v0

    :cond_3
    const/4 p0, 0x1

    return p0
.end method
