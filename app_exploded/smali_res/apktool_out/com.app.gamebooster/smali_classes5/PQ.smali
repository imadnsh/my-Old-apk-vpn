.class public final LPQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuX1;


# instance fields
.field public final a:LO82;


# direct methods
.method public constructor <init>(LO82;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPQ;->a:LO82;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, LPQ;->a:LO82;

    iget-object v0, v0, LO82;->a:LUo1;

    invoke-interface {v0}, LUo1;->e()V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, LPQ;->a:LO82;

    iget-object v1, v0, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LR82;

    if-eqz v1, :cond_0

    iget-object v0, v0, LO82;->a:LUo1;

    invoke-interface {v0}, LUo1;->g()V

    :cond_0
    return-void
.end method
