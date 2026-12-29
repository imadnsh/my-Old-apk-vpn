.class public final LZN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuX;


# instance fields
.field public final a:LrX;

.field public b:LoX;

.field public c:Z

.field public final synthetic d:LaO;


# direct methods
.method public constructor <init>(LaO;LrX;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZN;->d:LaO;

    iput-object p2, p0, LZN;->a:LrX;

    return-void
.end method


# virtual methods
.method public final release()V
    .locals 3

    iget-object v0, p0, LZN;->d:LaO;

    iget-object v0, v0, LaO;->u:Landroid/os/Handler;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    new-instance v1, Lk5;

    const/16 v2, 0x1a

    invoke-direct {v1, p0, v2}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->postOrRun(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    return-void
.end method
