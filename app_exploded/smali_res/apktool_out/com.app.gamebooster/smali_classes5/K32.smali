.class public final LK32;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljd;

.field public g:LSc;

.field public h:Lkotlin/jvm/functions/Function1;

.field public i:LYE1;

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LK32;->j:Ljava/lang/Object;

    iget p1, p0, LK32;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LK32;->k:I

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LeM;->d(Ljd;LSc;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
