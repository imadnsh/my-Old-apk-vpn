.class public final LmK;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LAK;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LAK;

.field public j:I


# direct methods
.method public constructor <init>(LAK;LAF;)V
    .locals 0

    iput-object p1, p0, LmK;->i:LAK;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LmK;->h:Ljava/lang/Object;

    iget p1, p0, LmK;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LmK;->j:I

    iget-object p1, p0, LmK;->i:LAK;

    invoke-virtual {p1, p0}, LAK;->h(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
