.class public final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;->invoke(LPU;)LOU;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1",
        "LOU;",
        "LTi2;",
        "dispose",
        "()V",
        "runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $listener$inlined:Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;

.field final synthetic $player$inlined:Landroidx/media3/exoplayer/ExoPlayer;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/ExoPlayer;Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;->$player$inlined:Landroidx/media3/exoplayer/ExoPlayer;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;->$listener$inlined:Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;->$player$inlined:Landroidx/media3/exoplayer/ExoPlayer;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1;->$listener$inlined:Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4$listener$1;

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->removeListener(Landroidx/media3/common/Player$Listener;)V

    return-void
.end method
