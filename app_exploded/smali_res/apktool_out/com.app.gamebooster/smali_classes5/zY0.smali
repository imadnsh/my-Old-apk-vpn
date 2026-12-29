.class public final synthetic LzY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsY0;


# instance fields
.field public final synthetic a:LGY0;


# direct methods
.method public synthetic constructor <init>(LGY0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzY0;->a:LGY0;

    return-void
.end method


# virtual methods
.method public final a(LAm;Landroidx/media3/common/Timeline;)V
    .locals 0

    iget-object p1, p0, LzY0;->a:LGY0;

    iget-object p1, p1, LGY0;->e:LFY0;

    invoke-interface {p1}, LFY0;->onPlaylistUpdateRequested()V

    return-void
.end method
