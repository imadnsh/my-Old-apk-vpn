.class public final LJW1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:F

.field public g:F

.field public h:Ljd;

.field public i:LVE1;

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, LJW1;->j:Ljava/lang/Object;

    iget p1, p0, LJW1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LJW1;->k:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v6, p0

    invoke-static/range {v0 .. v6}, LKW1;->b(LFN1;FFLjd;LMY1;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
