.class public final LG22;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LD22;

.field public g:LTQ;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LD22;

.field public j:I


# direct methods
.method public constructor <init>(LD22;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD22;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LG22;->i:LD22;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LG22;->h:Ljava/lang/Object;

    iget p1, p0, LG22;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LG22;->j:I

    sget p1, LD22;->k:I

    iget-object p1, p0, LG22;->i:LD22;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LD22;->e(LTQ;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
