.class public final Lg22;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lh22;

.field public h:I


# direct methods
.method public constructor <init>(Lh22;LyF;)V
    .locals 0

    iput-object p1, p0, Lg22;->g:Lh22;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lg22;->f:Ljava/lang/Object;

    iget p1, p0, Lg22;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lg22;->h:I

    iget-object p1, p0, Lg22;->g:Lh22;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lh22;->collect(LA90;LyF;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
