.class public final LUy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;
.implements LSG;


# instance fields
.field public final a:LHG;


# direct methods
.method public constructor <init>(LHG;)V
    .locals 1

    const-string v0, "coroutineContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUy;->a:LHG;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, LUy;->a:LHG;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Luh0;->j(LHG;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, LUy;->a:LHG;

    return-object v0
.end method
