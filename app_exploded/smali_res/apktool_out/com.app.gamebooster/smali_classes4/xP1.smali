.class public final LxP1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lql;

.field public g:LB72;

.field public h:LXE1;

.field public i:J

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LxP1;->j:Ljava/lang/Object;

    iget p1, p0, LxP1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LxP1;->k:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    invoke-static {p1, p1, p1, v0, p0}, Lje0;->e(Lql;LB72;LLp1;ILkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
