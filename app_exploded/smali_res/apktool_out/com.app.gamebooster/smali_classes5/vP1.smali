.class public final LvP1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lql;

.field public g:LiV1;

.field public h:LTE1;

.field public synthetic i:Ljava/lang/Object;

.field public j:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LvP1;->i:Ljava/lang/Object;

    iget p1, p0, LvP1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LvP1;->j:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p1, p0}, Lje0;->H(Lql;LiV1;LH9;LLp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
