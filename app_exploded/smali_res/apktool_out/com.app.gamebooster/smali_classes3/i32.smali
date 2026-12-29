.class public final Li32;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lj32;

.field public g:Lda1;

.field public h:LZ91$a;

.field public i:Lorg/json/JSONObject;

.field public j:LMx0;

.field public k:Ljava/lang/String;

.field public l:Ljava/security/SecureRandom;

.field public m:Landroid/app/PendingIntent;

.field public n:Ljava/lang/Integer;

.field public o:I

.field public p:Z

.field public synthetic q:Ljava/lang/Object;

.field public final synthetic r:Lj32;

.field public s:I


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

    iput-object p1, p0, Li32;->r:Lj32;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Li32;->q:Ljava/lang/Object;

    iget p1, p0, Li32;->s:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Li32;->s:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Li32;->r:Lj32;

    invoke-virtual {v1, p1, p1, v0, p0}, Lj32;->b(Lda1;LZ91$a;ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
