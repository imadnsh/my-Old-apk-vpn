.class public final LZg1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lbh1;

.field public g:Ljava/lang/String;

.field public h:Ljava/util/ArrayList;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lbh1;

.field public k:I


# direct methods
.method public constructor <init>(Lbh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LZg1;->j:Lbh1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LZg1;->i:Ljava/lang/Object;

    iget p1, p0, LZg1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LZg1;->k:I

    iget-object p1, p0, LZg1;->j:Lbh1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lbh1;->h(Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
