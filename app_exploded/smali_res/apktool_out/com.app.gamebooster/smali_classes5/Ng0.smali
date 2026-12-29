.class public final LNg0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LLg0;

.field public g:Landroid/content/Context;

.field public h:Ljava/util/Iterator;

.field public synthetic i:Ljava/lang/Object;

.field public j:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LNg0;->i:Ljava/lang/Object;

    iget p1, p0, LNg0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LNg0;->j:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LK8;->D0(LLg0;Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
