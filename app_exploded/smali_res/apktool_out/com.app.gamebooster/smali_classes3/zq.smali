.class public final Lzq;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LiE1;

.field public g:[Ljava/lang/Object;

.field public h:I

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LAq;

.field public l:I


# direct methods
.method public constructor <init>(LAq;LAF;)V
    .locals 0

    iput-object p1, p0, Lzq;->k:LAq;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lzq;->j:Ljava/lang/Object;

    iget p1, p0, Lzq;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lzq;->l:I

    iget-object p1, p0, Lzq;->k:LAq;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LAq;->a(LiE1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
