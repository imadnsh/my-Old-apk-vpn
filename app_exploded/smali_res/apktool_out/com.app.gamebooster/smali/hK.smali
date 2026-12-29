.class public final LhK;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LAK;

.field public g:Lj41;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LAK;

.field public j:I


# direct methods
.method public constructor <init>(LAK;LAF;)V
    .locals 0

    iput-object p1, p0, LhK;->i:LAK;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LhK;->h:Ljava/lang/Object;

    iget p1, p0, LhK;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LhK;->j:I

    iget-object p1, p0, LhK;->i:LAK;

    invoke-static {p1, p0}, LAK;->b(LAK;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
