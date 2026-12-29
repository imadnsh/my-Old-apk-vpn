.class public final LF52;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lql;

.field public synthetic g:Ljava/lang/Object;

.field public h:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LF52;->g:Ljava/lang/Object;

    iget p1, p0, LF52;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LF52;->h:I

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lc62;->a(Lql;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
