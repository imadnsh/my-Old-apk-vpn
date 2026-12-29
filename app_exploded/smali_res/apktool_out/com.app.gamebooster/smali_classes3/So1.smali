.class public final LSo1;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public g:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LSo1;->f:Ljava/lang/Object;

    iget p1, p0, LSo1;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LSo1;->g:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LTo1;->b(LJj1;Lkotlin/jvm/functions/Function2;LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
