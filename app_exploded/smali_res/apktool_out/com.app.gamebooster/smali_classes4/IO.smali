.class public final LIO;
.super LT20;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final b:LIO;

.field public static final c:LKG;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LIO;

    invoke-direct {v0}, LKG;-><init>()V

    sput-object v0, LIO;->b:LIO;

    sget-object v0, Lsj2;->b:Lsj2;

    sget v1, LU42;->a:I

    const/16 v2, 0x40

    if-ge v2, v1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    const/16 v2, 0xc

    const-string v3, "kotlinx.coroutines.io.parallelism"

    invoke-static {v1, v2, v3}, LC90;->f0(IILjava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Lsj2;->j0(I)LKG;

    move-result-object v0

    sput-object v0, LIO;->c:LKG;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot be invoked on Dispatchers.IO"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, Lp00;->a:Lp00;

    invoke-virtual {p0, v0, p1}, LIO;->g0(LHG;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final g0(LHG;Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, LIO;->c:LKG;

    invoke-virtual {v0, p1, p2}, LKG;->g0(LHG;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final h0(LHG;Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, LIO;->c:LKG;

    invoke-virtual {v0, p1, p2}, LKG;->h0(LHG;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final j0(I)LKG;
    .locals 1

    sget-object v0, Lsj2;->b:Lsj2;

    invoke-virtual {v0, p1}, Lsj2;->j0(I)LKG;

    move-result-object p1

    return-object p1
.end method

.method public final k0()Ljava/util/concurrent/Executor;
    .locals 0

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.IO"

    return-object v0
.end method
