.class public final Lcom/adapty/ui/internal/ui/attributes/Transition;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u001f\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\t\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Transition;",
        "",
        "durationMillis",
        "",
        "startDelayMillis",
        "interpolator",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "(FFLcom/adapty/ui/internal/ui/attributes/Interpolator;)V",
        "getDurationMillis$adapty_ui_release",
        "()F",
        "getInterpolator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "getStartDelayMillis$adapty_ui_release",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final durationMillis:F

.field private final interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

.field private final startDelayMillis:F


# direct methods
.method public constructor <init>(FFLcom/adapty/ui/internal/ui/attributes/Interpolator;)V
    .locals 1

    const-string v0, "interpolator"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->durationMillis:F

    iput p2, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->startDelayMillis:F

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-void
.end method


# virtual methods
.method public final getDurationMillis$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->durationMillis:F

    return v0
.end method

.method public final getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-object v0
.end method

.method public final getStartDelayMillis$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Transition;->startDelayMillis:F

    return v0
.end method
