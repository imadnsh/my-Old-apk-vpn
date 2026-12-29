.class public final LDQ;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public g:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LDQ;->f:Ljava/lang/Object;

    iget p1, p0, LDQ;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LDQ;->g:I

    invoke-static {p0}, LFB1;->O(LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
