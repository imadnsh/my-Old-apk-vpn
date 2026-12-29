.class public final LsS0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LoS0;

.field public g:Lkotlinx/coroutines/sync/Mutex;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LoS0;

.field public j:I


# direct methods
.method public constructor <init>(LoS0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LoS0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LsS0;->i:LoS0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LsS0;->h:Ljava/lang/Object;

    iget p1, p0, LsS0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LsS0;->j:I

    sget p1, LoS0;->m:I

    iget-object p1, p0, LsS0;->i:LoS0;

    invoke-virtual {p1, p0}, LoS0;->d(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
