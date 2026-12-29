.class public final LnK;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LAK;

.field public g:Lb02;

.field public h:Z

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LAK;

.field public k:I


# direct methods
.method public constructor <init>(LAK;LyF;)V
    .locals 0

    iput-object p1, p0, LnK;->j:LAK;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LnK;->i:Ljava/lang/Object;

    iget p1, p0, LnK;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LnK;->k:I

    iget-object p1, p0, LnK;->j:LAK;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LAK;->e(LAK;ZLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
