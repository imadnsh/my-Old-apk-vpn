.class public final LXL0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LrM0;

.field public g:LTE1;

.field public h:LYE1;

.field public i:LWE1;

.field public j:I

.field public k:I

.field public l:I

.field public m:F

.field public n:F

.field public o:F

.field public synthetic p:Ljava/lang/Object;

.field public q:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LXL0;->p:Ljava/lang/Object;

    iget p1, p0, LXL0;->q:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LXL0;->q:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p1, p0}, LYL0;->a(LrM0;IILcR;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
