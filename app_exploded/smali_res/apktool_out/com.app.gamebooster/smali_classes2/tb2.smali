.class public final Ltb2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LF7;

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, Ltb2;->h:Ljava/lang/Object;

    iget p1, p0, Ltb2;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ltb2;->i:I

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v7, p0

    invoke-static/range {v0 .. v7}, Lvb2;->p(LF7;FFFZJLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
