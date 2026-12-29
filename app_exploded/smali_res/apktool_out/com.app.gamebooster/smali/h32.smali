.class public final Lh32;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lj32;

.field public g:Lda1;

.field public h:LMx0;

.field public i:Lorg/json/JSONObject;

.field public j:Ljava/security/SecureRandom;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:I

.field public n:I

.field public o:I

.field public synthetic p:Ljava/lang/Object;

.field public final synthetic q:Lj32;

.field public r:I


# direct methods
.method public constructor <init>(Lj32;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj32;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lh32;->q:Lj32;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lh32;->p:Ljava/lang/Object;

    iget p1, p0, Lh32;->r:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh32;->r:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, Lh32;->q:Lj32;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lj32;->a(Lda1;LMx0;IILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
