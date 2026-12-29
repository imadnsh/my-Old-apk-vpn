.class public final Lhr;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljr;

.field public h:I


# direct methods
.method public constructor <init>(Ljr;LAF;)V
    .locals 0

    iput-object p1, p0, Lhr;->g:Ljr;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lhr;->f:Ljava/lang/Object;

    iget p1, p0, Lhr;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lhr;->h:I

    iget-object p1, p0, Lhr;->g:Ljr;

    invoke-static {p1, p0}, Ljr;->D(Ljr;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, LNv;

    invoke-direct {v0, p1}, LNv;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method
