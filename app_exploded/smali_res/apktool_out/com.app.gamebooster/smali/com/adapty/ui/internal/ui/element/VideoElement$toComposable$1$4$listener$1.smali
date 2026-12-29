.class public final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/Player$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->invoke(LPU;)LOU;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $manualLoop:Z

.field final synthetic $player:Landroidx/media3/exoplayer/ExoPlayer;

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VideoElement;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLandroidx/media3/exoplayer/ExoPlayer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/VideoElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Z",
            "Landroidx/media3/exoplayer/ExoPlayer;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-boolean p4, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$manualLoop:Z

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPlaybackStateChanged(I)V
    .locals 3

    const/4 v0, 0x4

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getActions$adapty_ui_video_release()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$manualLoop:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    const-wide/16 v0, 0x0

    invoke-interface {p1, v0, v1}, Landroidx/media3/common/Player;->seekTo(J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    invoke-interface {p1}, Landroidx/media3/common/Player;->play()V

    :cond_0
    return-void
.end method
