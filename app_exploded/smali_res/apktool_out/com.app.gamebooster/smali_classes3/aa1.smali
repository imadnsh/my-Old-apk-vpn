.class public final Laa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lba1;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/String;

.field public j:LMx0;

.field public k:Ljava/util/ArrayList;

.field public l:LZ91$a;

.field public m:LV91;

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Lba1;

.field public q:I


# direct methods
.method public constructor <init>(Lba1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Laa1;->p:Lba1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Laa1;->o:Ljava/lang/Object;

    iget p1, p0, Laa1;->q:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Laa1;->q:I

    iget-object p1, p0, Laa1;->p:Lba1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lba1;->g(Lda1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
