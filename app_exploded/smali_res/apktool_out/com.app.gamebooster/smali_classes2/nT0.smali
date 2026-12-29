.class public final LnT0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LlT0;

.field public g:LkT0;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LlT0;

.field public j:I


# direct methods
.method public constructor <init>(LlT0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LlT0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LnT0;->i:LlT0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LnT0;->h:Ljava/lang/Object;

    iget p1, p0, LnT0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LnT0;->j:I

    sget p1, LlT0;->e:I

    iget-object p1, p0, LnT0;->i:LlT0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LlT0;->c(LkT0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
