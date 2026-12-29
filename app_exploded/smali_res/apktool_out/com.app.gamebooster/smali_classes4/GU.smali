.class public final LGU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final a:LKG;


# direct methods
.method public constructor <init>(LKG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGU;->a:LKG;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 3

    iget-object v0, p0, LGU;->a:LKG;

    sget-object v1, Lp00;->a:Lp00;

    invoke-static {v0, v1}, Lpe0;->V(LKG;LHG;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V

    return-void

    :cond_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LGU;->a:LKG;

    invoke-virtual {v0}, LKG;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
