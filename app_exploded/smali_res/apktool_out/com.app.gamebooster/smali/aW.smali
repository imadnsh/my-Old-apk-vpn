.class public final LaW;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lql;

.field public g:LXE1;

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LaW;->h:Ljava/lang/Object;

    iget p1, p0, LaW;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LaW;->i:I

    const/4 p1, 0x0

    const-wide/16 v0, 0x0

    invoke-static {p1, v0, v1, p0}, LgW;->a(Lql;JLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
