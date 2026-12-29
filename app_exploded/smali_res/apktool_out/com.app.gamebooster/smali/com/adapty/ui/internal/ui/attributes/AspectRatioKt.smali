.class public final Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;",
        "LcF;",
        "toComposeContentScale",
        "(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;)LcF;",
        "Lp7;",
        "parentContentAlignment",
        "evaluateComposeImageAlignment",
        "(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lp7;)Lp7;",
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
.method public static final evaluateComposeImageAlignment(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lp7;)Lp7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentContentAlignment"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    sget-object p0, LyV0;->f:LDn;

    return-object p0

    :cond_0
    return-object p1

    :cond_1
    sget-object p0, LyV0;->c:LDn;

    return-object p0
.end method

.method public static final toComposeContentScale(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;)LcF;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    sget-object p0, LaF;->b:LwN;

    return-object p0

    :cond_0
    sget-object p0, LaF;->a:LTA1;

    return-object p0

    :cond_1
    sget-object p0, LaF;->c:Lbz2;

    return-object p0
.end method
