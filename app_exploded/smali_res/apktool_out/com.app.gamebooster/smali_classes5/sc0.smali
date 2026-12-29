.class public final Lsc0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lql;

.field public g:LNp1;

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lsc0;->h:Ljava/lang/Object;

    iget p1, p0, Lsc0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lsc0;->i:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LU51;->m(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
