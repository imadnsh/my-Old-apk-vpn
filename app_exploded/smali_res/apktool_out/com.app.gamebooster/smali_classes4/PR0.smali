.class public final LPR0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LSR0;

.field public g:Ljava/util/List;

.field public h:Ljava/util/Iterator;

.field public i:La12;

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LSR0;

.field public m:I


# direct methods
.method public constructor <init>(LSR0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSR0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LPR0;->l:LSR0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LPR0;->k:Ljava/lang/Object;

    iget p1, p0, LPR0;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LPR0;->m:I

    iget-object p1, p0, LPR0;->l:LSR0;

    invoke-virtual {p1, p0}, LSR0;->c(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
