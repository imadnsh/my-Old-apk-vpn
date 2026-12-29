.class public final Lcom/vungle/ads/internal/embeddedbrowser/n;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/FutureTask;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/FutureTask;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/n;->a:Ljava/util/concurrent/FutureTask;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/n;->a:Ljava/util/concurrent/FutureTask;

    invoke-virtual {v0}, Ljava/util/concurrent/FutureTask;->run()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
