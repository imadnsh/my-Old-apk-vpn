.class public final LI22;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LD22;

.field public h:I


# direct methods
.method public constructor <init>(LD22;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD22;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LI22;->g:LD22;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LI22;->f:Ljava/lang/Object;

    iget p1, p0, LI22;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LI22;->h:I

    sget p1, LD22;->k:I

    iget-object p1, p0, LI22;->g:LD22;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LD22;->f(Lwd2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
