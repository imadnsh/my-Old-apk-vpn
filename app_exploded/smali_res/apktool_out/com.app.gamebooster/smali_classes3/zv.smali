.class public final Lzv;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LAv;

.field public g:Ly90;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LAv;

.field public j:I


# direct methods
.method public constructor <init>(LAv;LyF;)V
    .locals 0

    iput-object p1, p0, Lzv;->i:LAv;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lzv;->h:Ljava/lang/Object;

    iget p1, p0, Lzv;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lzv;->j:I

    iget-object p1, p0, Lzv;->i:LAv;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LAv;->a(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
