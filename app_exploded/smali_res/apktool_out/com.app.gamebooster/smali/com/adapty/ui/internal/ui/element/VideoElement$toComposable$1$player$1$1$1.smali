.class public final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/Player$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $firstFrameRendered$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1;->$firstFrameRendered$delegate:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPlaybackStateChanged(I)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/media3/common/Player$Listener;->onPlaybackStateChanged(I)V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1$onPlaybackStateChanged$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1$onPlaybackStateChanged$1;-><init>(I)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method public onPlayerError(Landroidx/media3/common/PlaybackException;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/media3/common/Player$Listener;->onPlayerError(Landroidx/media3/common/PlaybackException;)V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1$onPlayerError$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1$onPlayerError$1;-><init>(Landroidx/media3/common/PlaybackException;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method public onRenderedFirstFrame()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1;->$firstFrameRendered$delegate:LV31;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->access$invoke$lambda$2(LV31;Z)V

    invoke-super {p0}, Landroidx/media3/common/Player$Listener;->onRenderedFirstFrame()V

    return-void
.end method
