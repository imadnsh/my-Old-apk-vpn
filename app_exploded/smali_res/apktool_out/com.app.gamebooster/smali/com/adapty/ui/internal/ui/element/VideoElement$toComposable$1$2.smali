.class final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $player:Landroidx/media3/exoplayer/ExoPlayer;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/ExoPlayer;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LfO0;)LgO0;
    .locals 2

    const-string v0, "$this$LifecycleStartEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->setPlayWhenReady(Z)V

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 4
    new-instance v1, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2$invoke$$inlined$onStopOrDispose$1;

    invoke-direct {v1, p1, v0}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2$invoke$$inlined$onStopOrDispose$1;-><init>(LfO0;Landroidx/media3/exoplayer/ExoPlayer;)V

    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LfO0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;->invoke(LfO0;)LgO0;

    move-result-object p1

    return-object p1
.end method
