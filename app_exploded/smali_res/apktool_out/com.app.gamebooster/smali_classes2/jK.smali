.class public final LjK;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:LAK;

.field public h:LQA;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LAK;

.field public k:I


# direct methods
.method public constructor <init>(LAK;LAF;)V
    .locals 0

    iput-object p1, p0, LjK;->j:LAK;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LjK;->i:Ljava/lang/Object;

    iget p1, p0, LjK;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LjK;->k:I

    iget-object p1, p0, LjK;->j:LAK;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LAK;->c(LAK;LUZ0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
