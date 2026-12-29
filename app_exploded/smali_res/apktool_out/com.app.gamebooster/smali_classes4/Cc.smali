.class public final LCc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/animated/gif/GifImage;

.field public b:LAN;

.field public c:Ljava/util/ArrayList;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LCc;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, LCc;->a:Lcom/facebook/animated/gif/GifImage;

    .line 5
    iput-object v0, p0, LCc;->a:Lcom/facebook/animated/gif/GifImage;

    .line 6
    iget-object v0, p1, LCc;->b:LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0

    .line 7
    iput-object v0, p0, LCc;->b:LAN;

    .line 8
    iget-object v0, p1, LCc;->c:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_1

    .line 9
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LAN;

    .line 11
    invoke-static {v2}, LAN;->g(LAN;)LAN;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    move-object v0, v1

    .line 12
    :goto_1
    iput-object v0, p0, LCc;->c:Ljava/util/ArrayList;

    .line 13
    iget-object p1, p1, LCc;->d:Ljava/lang/String;

    .line 14
    iput-object p1, p0, LCc;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/animated/gif/GifImage;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LCc;->a:Lcom/facebook/animated/gif/GifImage;

    return-void
.end method
