.class public final LPm1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lkotlin/jvm/functions/Function1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lmb;

.field public i:I


# direct methods
.method public constructor <init>(Lmb;LyF;)V
    .locals 0

    iput-object p1, p0, LPm1;->h:Lmb;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LPm1;->g:Ljava/lang/Object;

    iget p1, p0, LPm1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LPm1;->i:I

    iget-object p1, p0, LPm1;->h:Lmb;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lmb;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
