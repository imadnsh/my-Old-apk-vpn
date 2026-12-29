.class public final Lo62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzF;


# instance fields
.field public final synthetic a:LzX1;

.field public final synthetic b:LzF;

.field public final synthetic c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(LzX1;LzF;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo62;->a:LzX1;

    iput-object p2, p0, Lo62;->b:LzF;

    iput-object p3, p0, Lo62;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Lt62;)V
    .locals 7

    iget-object v1, p0, Lo62;->a:LzX1;

    iget-object v2, p0, Lo62;->b:LzF;

    iget-object v6, p0, Lo62;->c:Ljava/util/concurrent/Executor;

    :try_start_0
    new-instance v0, Ly4;

    const/16 v5, 0x8

    const/4 v4, 0x0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Ly4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-interface {v6, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    new-instance v0, Lbolts/ExecutorException;

    invoke-direct {v0, p1}, Lbolts/ExecutorException;-><init>(Ljava/lang/Exception;)V

    invoke-virtual {v1, v0}, LzX1;->b(Ljava/lang/Exception;)V

    return-void
.end method
