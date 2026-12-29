.class public final Lgs2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LVr2;

.field public k:I


# direct methods
.method public constructor <init>(LVr2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVr2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lgs2;->j:LVr2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lgs2;->i:Ljava/lang/Object;

    iget p1, p0, Lgs2;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lgs2;->k:I

    sget p1, LVr2;->r:I

    iget-object p1, p0, Lgs2;->j:LVr2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LVr2;->j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
