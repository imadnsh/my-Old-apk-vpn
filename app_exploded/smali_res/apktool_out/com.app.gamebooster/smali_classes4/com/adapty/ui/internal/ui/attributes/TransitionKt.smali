.class public final Lcom/adapty/ui/internal/ui/attributes/TransitionKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Transition;",
        "LNY;",
        "getEasing",
        "(Lcom/adapty/ui/internal/ui/attributes/Transition;)LNY;",
        "easing",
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
.method public static final getEasing(Lcom/adapty/ui/internal/ui/attributes/Transition;)LNY;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->toEasing(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;

    move-result-object p0

    return-object p0
.end method
