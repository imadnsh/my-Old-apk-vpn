.class public final Lyv1;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lvv1;

.field public h:I


# direct methods
.method public constructor <init>(Lvv1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvv1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyv1;->g:Lvv1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lyv1;->f:Ljava/lang/Object;

    iget p1, p0, Lyv1;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lyv1;->h:I

    iget-object p1, p0, Lyv1;->g:Lvv1;

    invoke-virtual {p1, p0}, Lvv1;->b(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
