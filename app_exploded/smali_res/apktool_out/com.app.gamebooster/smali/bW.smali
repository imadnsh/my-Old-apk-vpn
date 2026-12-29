.class public final LbW;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LUp1;

.field public g:LYE1;

.field public h:LTE1;

.field public synthetic i:Ljava/lang/Object;

.field public j:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LbW;->i:Ljava/lang/Object;

    iget p1, p0, LbW;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LbW;->j:I

    const/4 p1, 0x0

    const-wide/16 v0, 0x0

    invoke-static {p1, v0, v1, p0}, LgW;->b(Lql;JLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
