.class final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;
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
.method public constructor <init>(Landroidx/media3/exoplayer/ExoPlayer;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VideoElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/ExoPlayer;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/VideoElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Z)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$manualLoop:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LPU;)LOU;
    .locals 7

    const-string v0, "$this$DisposableEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-boolean v5, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$manualLoop:Z

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VideoElement;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLandroidx/media3/exoplayer/ExoPlayer;)V

    .line 3
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    invoke-interface {p1, v1}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    .line 4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->$player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 5
    new-instance v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;

    invoke-direct {v0, p1, v1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;-><init>(Landroidx/media3/exoplayer/ExoPlayer;Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPU;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->invoke(LPU;)LOU;

    move-result-object p1

    return-object p1
.end method
