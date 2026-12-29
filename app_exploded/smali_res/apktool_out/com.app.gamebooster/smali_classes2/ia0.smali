.class public final Lia0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LYE1;

.field public g:LQ90;

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lia0;->h:Ljava/lang/Object;

    iget p1, p0, Lia0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lia0;->i:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
