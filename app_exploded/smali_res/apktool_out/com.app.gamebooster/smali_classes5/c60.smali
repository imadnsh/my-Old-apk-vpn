.class public final Lc60;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:La60;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:La60;

.field public k:I


# direct methods
.method public constructor <init>(La60;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La60;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lc60;->j:La60;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lc60;->i:Ljava/lang/Object;

    iget p1, p0, Lc60;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lc60;->k:I

    iget-object p1, p0, Lc60;->j:La60;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, La60;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
