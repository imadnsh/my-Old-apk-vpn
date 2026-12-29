.class public LtM1;
.super Lq0;
.source "SourceFile"

# interfaces
.implements LUG;


# instance fields
.field public final d:LyF;


# direct methods
.method public constructor <init>(LyF;LHG;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p2, v0}, Lq0;-><init>(LHG;Z)V

    iput-object p1, p0, LtM1;->d:LyF;

    return-void
.end method


# virtual methods
.method public final S()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getCallerFrame()LUG;
    .locals 2

    iget-object v0, p0, LtM1;->d:LyF;

    instance-of v1, v0, LUG;

    if-eqz v1, :cond_0

    check-cast v0, LUG;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public j0()V
    .locals 0

    return-void
.end method

.method public p(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LtM1;->d:LyF;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    invoke-static {p1}, Lje0;->M(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Lpe0;->R(LyF;Ljava/lang/Object;)V

    return-void
.end method

.method public r(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LtM1;->d:LyF;

    invoke-static {p1}, Lje0;->M(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
