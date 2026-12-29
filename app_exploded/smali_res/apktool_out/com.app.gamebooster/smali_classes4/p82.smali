.class public final Lp82;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lq82;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lq82;

.field public i:I


# direct methods
.method public constructor <init>(Lq82;LAF;)V
    .locals 0

    iput-object p1, p0, Lp82;->h:Lq82;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lp82;->g:Ljava/lang/Object;

    iget p1, p0, Lp82;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lp82;->i:I

    iget-object p1, p0, Lp82;->h:Lq82;

    invoke-virtual {p1, p0}, Lq82;->s(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
