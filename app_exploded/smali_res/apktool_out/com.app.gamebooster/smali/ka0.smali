.class public final Lka0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LYE1;

.field public synthetic g:Ljava/lang/Object;

.field public h:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lka0;->g:Ljava/lang/Object;

    iget p1, p0, Lka0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lka0;->h:I

    const/4 p1, 0x0

    invoke-static {p1, p0}, LC90;->c0(Ly90;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
