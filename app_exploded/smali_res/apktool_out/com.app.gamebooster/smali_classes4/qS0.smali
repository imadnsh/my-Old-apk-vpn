.class public final LqS0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LoS0;

.field public g:Ljava/util/List;

.field public h:LNg1;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LoS0;

.field public k:I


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

    iput-object p1, p0, LqS0;->j:LoS0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LqS0;->i:Ljava/lang/Object;

    iget p1, p0, LqS0;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LqS0;->k:I

    iget-object p1, p0, LqS0;->j:LoS0;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LoS0;->c(LoS0;Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
