.class public final Lml0;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lpl0;

.field public h:I


# direct methods
.method public constructor <init>(Lpl0;LAF;)V
    .locals 0

    iput-object p1, p0, Lml0;->g:Lpl0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lml0;->f:Ljava/lang/Object;

    iget p1, p0, Lml0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lml0;->h:I

    iget-object p1, p0, Lml0;->g:Lpl0;

    invoke-static {p1, p0}, Lpl0;->s0(Lpl0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
