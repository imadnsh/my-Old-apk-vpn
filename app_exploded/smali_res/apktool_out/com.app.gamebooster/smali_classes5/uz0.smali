.class public final synthetic Luz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/BiConsumer;


# instance fields
.field public final synthetic a:LFr;


# direct methods
.method public synthetic constructor <init>(LFr;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Luz0;->a:LFr;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    check-cast p1, LBE;

    check-cast p2, Ljava/util/concurrent/Executor;

    new-instance v0, LYN;

    const/16 v1, 0x13

    iget-object v2, p0, Luz0;->a:LFr;

    invoke-direct {v0, v1, p1, v2}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
