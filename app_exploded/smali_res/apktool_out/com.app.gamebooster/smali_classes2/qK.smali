.class public final LqK;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/io/Serializable;

.field public i:LYE1;

.field public j:Z

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LAK;

.field public n:I


# direct methods
.method public constructor <init>(LAK;LAF;)V
    .locals 0

    iput-object p1, p0, LqK;->m:LAK;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LqK;->l:Ljava/lang/Object;

    iget p1, p0, LqK;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LqK;->n:I

    iget-object p1, p0, LqK;->m:LAK;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LAK;->f(LAK;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
