.class public final Lev2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv62;


# instance fields
.field public final a:LDQ1;

.field public final b:LKG;

.field public final c:Landroid/os/Handler;

.field public final d:Lkp;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ExecutorService;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lev2;->c:Landroid/os/Handler;

    new-instance v0, Lkp;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lkp;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lev2;->d:Lkp;

    new-instance v0, LDQ1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LDQ1;-><init>(Ljava/util/concurrent/Executor;I)V

    iput-object v0, p0, Lev2;->a:LDQ1;

    invoke-static {v0}, Lje0;->z(Ljava/util/concurrent/Executor;)LKG;

    move-result-object p1

    iput-object p1, p0, Lev2;->b:LKG;

    return-void
.end method
