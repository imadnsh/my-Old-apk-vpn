.class public final Lnt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lot0;

.field public h:I


# direct methods
.method public constructor <init>(Lot0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lot0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lnt0;->g:Lot0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lnt0;->f:Ljava/lang/Object;

    iget p1, p0, Lnt0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lnt0;->h:I

    iget-object p1, p0, Lnt0;->g:Lot0;

    invoke-virtual {p1, p0}, Lot0;->b(LAF;)Ljava/lang/Enum;

    move-result-object p1

    return-object p1
.end method
