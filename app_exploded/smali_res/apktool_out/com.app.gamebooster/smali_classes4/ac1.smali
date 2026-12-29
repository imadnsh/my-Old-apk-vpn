.class public final Lac1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ldc1;

.field public g:Ljava/lang/String;

.field public h:Ljava/util/List;

.field public i:Z

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ldc1;

.field public m:I


# direct methods
.method public constructor <init>(Ldc1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldc1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lac1;->l:Ldc1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lac1;->k:Ljava/lang/Object;

    iget p1, p0, Lac1;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lac1;->m:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lac1;->l:Ldc1;

    invoke-virtual {v1, p1, v0, p0}, Ldc1;->b(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
