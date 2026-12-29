.class public final Lf60;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lg60;

.field public h:I


# direct methods
.method public constructor <init>(Lg60;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg60;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lf60;->g:Lg60;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lf60;->f:Ljava/lang/Object;

    iget p1, p0, Lf60;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lf60;->h:I

    iget-object p1, p0, Lf60;->g:Lg60;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lg60;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
