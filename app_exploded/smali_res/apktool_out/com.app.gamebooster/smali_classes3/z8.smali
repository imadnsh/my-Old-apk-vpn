.class public final Lz8;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lq31;

.field public g:Ler;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LC8;

.field public j:I


# direct methods
.method public constructor <init>(LC8;LAF;)V
    .locals 0

    iput-object p1, p0, Lz8;->i:LC8;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lz8;->h:Ljava/lang/Object;

    iget p1, p0, Lz8;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lz8;->j:I

    iget-object p1, p0, Lz8;->i:LC8;

    invoke-virtual {p1, p0}, LC8;->l(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
